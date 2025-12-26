package com.kasir_zoom_sport.manajemen_api_zoom_sport.service;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.*;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.repository.*;
import com.midtrans.service.MidtransSnapApi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class TransaksiService {

    @Autowired private TransaksiRepository transaksiRepo;
    @Autowired private MejaRepository mejaRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private TarifRepository tarifRepo;
    @Autowired private ProdukRepository produkRepo;
    @Autowired private ShiftService shiftService;
    @Autowired private MidtransSnapApi midtransSnapApi;

    // ================================
    // 1. START MEJA
    // ================================
    public Transaksi startMeja(Long mejaId, Long tarifId, String usernameKasir) {
        Meja meja = mejaRepo.findById(mejaId)
                .orElseThrow(() -> new RuntimeException("Meja tidak ditemukan"));

        if (meja.getStatus() != Meja.StatusMeja.Kosong) {
            throw new RuntimeException("Meja sedang digunakan");
        }

        User kasir = userRepo.findByUsername(usernameKasir)
                .orElseThrow(() -> new RuntimeException("Kasir tidak ditemukan"));

        Tarif tarif = tarifRepo.findById(tarifId)
                .orElseThrow(() -> new RuntimeException("Tarif tidak ditemukan"));

        Transaksi transaksi = new Transaksi();
        transaksi.setMeja(meja);
        transaksi.setKasir(kasir);
        transaksi.setTarif(tarif);
        transaksi.setWaktuMulai(LocalDateTime.now());
        transaksi.setStatus(Transaksi.StatusTransaksi.BERJALAN);
        transaksi.setIdShift(shiftService.getShiftAktif().getId());

        meja.setStatus(Meja.StatusMeja.Sedang_Main);
        mejaRepo.save(meja);

        return transaksiRepo.save(transaksi);
    }

    // ================================
    // 2. ADD ITEM (F&B) → STOK BERKURANG + CEK BATAS MINIM
    // ================================
    public Transaksi addItemToTransaksi(Long mejaId, Long produkId, int jumlah) {
        Transaksi transaksi = getTransaksiAktifByMeja(mejaId);

        Produk produk = produkRepo.findById(produkId)
                .orElseThrow(() -> new RuntimeException("Produk tidak ditemukan"));

        if (jumlah <= 0) {
            throw new RuntimeException("Jumlah harus lebih dari 0");
        }

        if (produk.getStok() == null || produk.getStok() < jumlah) {
            throw new RuntimeException("Stok " + produk.getNamaProduk() + " tidak cukup! Sisa stok: " + 
                (produk.getStok() != null ? produk.getStok() : 0));
        }

        BigDecimal subtotal = produk.getHarga().multiply(BigDecimal.valueOf(jumlah));

        DetailTransaksi detail = new DetailTransaksi();
        detail.setTransaksi(transaksi);
        detail.setProduk(produk);
        detail.setJumlah(jumlah);
        detail.setHargaSaatJual(produk.getHarga());
        detail.setSubtotal(subtotal);

        transaksi.getDetailItems().add(detail);
        transaksi.setTotalFnb(transaksi.getTotalFnb().add(subtotal));

        // KURANGI STOK
        produk.setStok(produk.getStok() - jumlah);
        produkRepo.save(produk);

        return transaksiRepo.save(transaksi);
    }

    // ================================
    // 3. STOP MEJA
    // ================================
    public Transaksi stopMeja(Long mejaId) {
        Transaksi transaksi = getTransaksiAktifByMeja(mejaId);

        transaksi.setWaktuSelesai(LocalDateTime.now());
        transaksi.setStatus(Transaksi.StatusTransaksi.BILLING_SIAP);

        Duration durasi = Duration.between(transaksi.getWaktuMulai(), transaksi.getWaktuSelesai());
        int menit = (int) durasi.toMinutes();
        transaksi.setDurasiMenit(menit);

        BigDecimal jam = BigDecimal.valueOf(menit / 60.0);
        BigDecimal totalSewa = transaksi.getTarif().getHargaPerJam().multiply(jam);
        transaksi.setTotalSewa(totalSewa);
        transaksi.setTotalAkhir(totalSewa.add(transaksi.getTotalFnb()));

        transaksi.getMeja().setStatus(Meja.StatusMeja.Billing_Siap);
        mejaRepo.save(transaksi.getMeja());

        return transaksiRepo.save(transaksi);
    }

    // ================================
    // 4. PINDAH MEJA
    // ================================
    public Transaksi pindahMeja(Long idMejaAsal, Long idMejaTujuan) {
        Transaksi transaksi = getTransaksiAktifByMeja(idMejaAsal);
        Meja mejaAsal = transaksi.getMeja();
        Meja mejaTujuan = mejaRepo.findById(idMejaTujuan)
                .orElseThrow(() -> new RuntimeException("Meja tujuan tidak ditemukan"));

        if (mejaTujuan.getStatus() != Meja.StatusMeja.Kosong) {
            throw new RuntimeException("Meja tujuan sedang digunakan");
        }

        mejaAsal.setStatus(Meja.StatusMeja.Kosong);
        mejaTujuan.setStatus(Meja.StatusMeja.Sedang_Main);
        transaksi.setMeja(mejaTujuan);

        mejaRepo.save(mejaAsal);
        mejaRepo.save(mejaTujuan);

        return transaksiRepo.save(transaksi);
    }

    // ================================
    // 5. PROSES PEMBAYARAN TUNAI / NON-MIDTRANS
    // ================================
    public Transaksi prosesPembayaran(Long mejaId, MetodePembayaran metodeBayar, BigDecimal diskon, BigDecimal pajak) {
        Transaksi transaksi = getBillingSiapByMeja(mejaId);

        if (diskon == null) diskon = BigDecimal.ZERO;
        if (pajak == null) pajak = BigDecimal.ZERO;

        transaksi.setMetodePembayaran(metodeBayar);
        transaksi.setPajak(pajak);
        transaksi.setDiskon(diskon);

        BigDecimal totalAkhir = transaksi.getTotalSewa()
                .add(transaksi.getTotalFnb())
                .add(pajak)
                .subtract(diskon);

        if (totalAkhir.compareTo(BigDecimal.ZERO) < 0) totalAkhir = BigDecimal.ZERO;

        transaksi.setTotalAkhir(totalAkhir);
        transaksi.setStatus(Transaksi.StatusTransaksi.LUNAS);

        transaksi.getMeja().setStatus(Meja.StatusMeja.Kosong);
        mejaRepo.save(transaksi.getMeja());

        return transaksiRepo.save(transaksi);
    }

    // ================================
    // 6-7. GETTER AKTIF & BILLING
    // ================================
    public Transaksi getTransaksiAktifByMeja(Long mejaId) {
        return transaksiRepo.findByMejaIdAndStatus(mejaId, Transaksi.StatusTransaksi.BERJALAN)
                .orElseThrow(() -> new RuntimeException("Tidak ada transaksi aktif di meja ini"));
    }

    public Transaksi getBillingSiapByMeja(Long mejaId) {
        return transaksiRepo.findByMejaIdAndStatus(mejaId, Transaksi.StatusTransaksi.BILLING_SIAP)
                .orElseThrow(() -> new RuntimeException("Tidak ada billing siap di meja ini"));
    }

    // ================================
    // 8. LAPORAN
    // ================================
    public List<Transaksi> getLaporanPenjualan(LocalDateTime dari, LocalDateTime sampai) {
        return transaksiRepo.findAllByStatusAndWaktuSelesaiBetween(
                Transaksi.StatusTransaksi.LUNAS, dari, sampai);
    }

    // ================================
    // 9. BUAT SNAP TOKEN MIDTRANS (SUDAH DIPERBAIKI)
    // ================================
    public String createMidtransSnapToken(Long mejaId, BigDecimal diskon, BigDecimal pajak) {
        Transaksi transaksi = getBillingSiapByMeja(mejaId);
        if (diskon == null) diskon = BigDecimal.ZERO;
        if (pajak == null) pajak = BigDecimal.ZERO;

        BigDecimal totalAkhir = transaksi.getTotalSewa()
                .add(transaksi.getTotalFnb())
                .add(pajak)
                .subtract(diskon);
        
        if (totalAkhir.compareTo(BigDecimal.ZERO) < 0) totalAkhir = BigDecimal.ZERO;

        transaksi.setDiskon(diskon);
        transaksi.setPajak(pajak);
        transaksi.setTotalAkhir(totalAkhir);
        transaksiRepo.save(transaksi);

        Map<String, Object> params = new HashMap<>();
        
        // FIX: Menggunakan longValue() agar tidak ada desimal (.00) yang ditolak Midtrans
        params.put("transaction_details", Map.of(
            "order_id", "TRX-" + transaksi.getId(),
            "gross_amount", String.valueOf(totalAkhir.longValue())
        ));

        List<Map<String, Object>> itemDetails = new ArrayList<>();

        // FIX: Harga Sewa Meja
        itemDetails.add(Map.of(
            "id", "SEWA-" + transaksi.getMeja().getId(),
            "price", String.valueOf(transaksi.getTotalSewa().longValue()),
            "quantity", 1,
            "name", "Sewa Meja " + transaksi.getMeja().getNomorMeja()
        ));

        // FIX: Harga F&B
        for (DetailTransaksi d : transaksi.getDetailItems()) {
            itemDetails.add(Map.of(
                "id", "FNB-" + d.getId(),
                "price", String.valueOf(d.getHargaSaatJual().longValue()),
                "quantity", d.getJumlah(),
                "name", d.getProduk().getNamaProduk()
            ));
        }

        // FIX: Pajak
        if (pajak.compareTo(BigDecimal.ZERO) > 0) {
            itemDetails.add(Map.of(
                "id", "PAJAK", 
                "price", String.valueOf(pajak.longValue()), 
                "quantity", 1, 
                "name", "Pajak"
            ));
        }
        
        // FIX: Diskon (Nilai negatif)
        if (diskon.compareTo(BigDecimal.ZERO) > 0) {
            itemDetails.add(Map.of(
                "id", "DISKON", 
                "price", "-" + String.valueOf(diskon.longValue()), 
                "quantity", 1, 
                "name", "Diskon"
            ));
        }

        params.put("item_details", itemDetails);
        params.put("customer_details", Map.of(
            "first_name", "Pelanggan Meja " + transaksi.getMeja().getNomorMeja(),
            "email", "no-reply@zoomsport.com"
        ));
        params.put("enabled_payments", List.of("credit_card", "qris", "gopay", "shopeepay", "bank_transfer"));

        try {
            return midtransSnapApi.createTransactionToken(params);
        } catch (Exception e) {
            throw new RuntimeException("Gagal membuat Snap Token: " + e.getMessage(), e);
        }
    }

    public void handleMidtransNotification(Map<String, String> notif) {
        String orderId = notif.get("order_id");
        String status = notif.get("transaction_status");
        String fraud = notif.get("fraud_status");
        String paymentType = notif.get("payment_type");

        System.out.println("MIDTRANS WEBHOOK: " + orderId + " | Status: " + status + " | Payment: " + paymentType);

        if (orderId == null || !orderId.startsWith("TRX-")) return;

        Long transaksiId = Long.parseLong(orderId.substring(4));
        Transaksi transaksi = transaksiRepo.findById(transaksiId)
                .orElseThrow(() -> new RuntimeException("Transaksi tidak ditemukan: " + transaksiId));

        if (transaksi.getStatus() == Transaksi.StatusTransaksi.LUNAS) {
            System.out.println("SUDAH LUNAS (double webhook): " + orderId);
            return;
        }

        if ("settlement".equals(status) || 
            ("capture".equals(status) && ("accept".equals(fraud) || fraud == null))) {

            transaksi.setStatus(Transaksi.StatusTransaksi.LUNAS);
            transaksi.setMetodePembayaran(mapPaymentType(paymentType));

            Meja meja = transaksi.getMeja();
            meja.setStatus(Meja.StatusMeja.Kosong);
            mejaRepo.save(meja);
            transaksiRepo.save(transaksi);

            System.out.println("PEMBAYARAN SUKSES: " + orderId + " via " + paymentType);
        }
    }

    private MetodePembayaran mapPaymentType(String type) {
        if (type == null) return MetodePembayaran.DEBIT;
        return switch (type) {
            case "credit_card" -> MetodePembayaran.DEBIT;
            case "qris" -> MetodePembayaran.QRIS;
            default -> MetodePembayaran.DEBIT;
        };
    }
}