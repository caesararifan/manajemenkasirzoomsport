package com.kasir_zoom_sport.manajemen_api_zoom_sport.controller.BussinessLogic;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.MetodePembayaran;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Transaksi;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.service.TransaksiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transaksi")
@CrossOrigin(origins = "*")
public class TransaksiController {

    @Autowired
    private TransaksiService transaksiService;

    /**
     * Start Meja (F-1.1)
     */
    @PostMapping("/start")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public ResponseEntity<Transaksi> startMeja(
            @RequestParam Long mejaId,
            @RequestParam Long tarifId) {

        String username = getCurrentUsername();
        Transaksi transaksi = transaksiService.startMeja(mejaId, tarifId, username);
        return ResponseEntity.ok(transaksi);
    }

    /**
     * Tambah F&B (F-2.1)
     */
    @PostMapping("/add-item")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public ResponseEntity<Transaksi> addItemToTransaksi(
            @RequestParam Long mejaId,
            @RequestParam Long produkId,
            @RequestParam int jumlah) {

        Transaksi transaksi = transaksiService.addItemToTransaksi(mejaId, produkId, jumlah);
        return ResponseEntity.ok(transaksi);
    }

    /**
     * Stop Meja (F-1.2)
     */
    @PostMapping("/stop")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public ResponseEntity<Transaksi> stopMeja(@RequestParam Long mejaId) {
        Transaksi transaksi = transaksiService.stopMeja(mejaId);
        return ResponseEntity.ok(transaksi);
    }

    /**
     * Pindah Meja (F-1.3)
     */
    @PostMapping("/pindah-meja")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public ResponseEntity<Transaksi> pindahMeja(
            @RequestParam Long idMejaAsal,
            @RequestParam Long idMejaTujuan) {

        Transaksi transaksi = transaksiService.pindahMeja(idMejaAsal, idMejaTujuan);
        return ResponseEntity.ok(transaksi);
    }

    /**
     * Proses Pembayaran (F-3.2)
     */
    @PostMapping("/bayar")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public ResponseEntity<Transaksi> prosesPembayaran(
            @RequestParam Long mejaId,
            @RequestParam MetodePembayaran metodeBayar,
            @RequestParam(defaultValue = "0.0") BigDecimal diskon,
            @RequestParam(defaultValue = "0.0") BigDecimal pajak) {

        Transaksi transaksi = transaksiService.prosesPembayaran(mejaId, metodeBayar, diskon, pajak);
        return ResponseEntity.ok(transaksi);
    }

    /**
     * Lihat Bill Aktif
     */
    @GetMapping("/aktif-by-meja")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public ResponseEntity<Transaksi> getTransaksiAktifByMeja(@RequestParam Long mejaId) {
        Transaksi transaksi = transaksiService.getTransaksiAktifByMeja(mejaId);
        return ResponseEntity.ok(transaksi);
    }

    /**
     * Lihat Bill Siap Bayar
     */
    @GetMapping("/billing-by-meja")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public ResponseEntity<Transaksi> getBillingSiapByMeja(@RequestParam Long mejaId) {
        Transaksi transaksi = transaksiService.getBillingSiapByMeja(mejaId);
        return ResponseEntity.ok(transaksi);
    }

    /**
     * Laporan Penjualan (F-6.1) — Hanya ADMIN
     */
    @GetMapping("/laporan")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Transaksi>> getLaporanPenjualan(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dari,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime sampai) {

        List<Transaksi> laporan = transaksiService.getLaporanPenjualan(dari, sampai);
        return ResponseEntity.ok(laporan);
    }

    // ================== HELPER METHOD ==================
    private String getCurrentUsername() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getName() == null || "anonymousUser".equals(auth.getName())) {
            throw new RuntimeException("User tidak terautentikasi. Token JWT tidak valid atau hilang.");
        }
        System.out.println("[DEBUG] User login: " + auth.getName() + " | Role: " + auth.getAuthorities());
        return auth.getName();
    }


    @PostMapping("/bayar/midtrans")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public ResponseEntity<?> bayarMidtrans(
            @RequestParam Long mejaId,
            @RequestParam(defaultValue = "0") BigDecimal diskon,
            @RequestParam(defaultValue = "0") BigDecimal pajak) {

        String snapToken = transaksiService.createMidtransSnapToken(mejaId, diskon, pajak);
        return ResponseEntity.ok(Map.of("snap_token", snapToken));
    }

    @PostMapping("/webhook/midtrans")
    public ResponseEntity<?> webhookMidtrans(@RequestBody Map<String, String> payload) {
        transaksiService.handleMidtransNotification(payload);
        return ResponseEntity.ok().build();
    }
    
}