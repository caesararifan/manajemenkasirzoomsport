// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/service/KasirShiftService.java

package com.kasir_zoom_sport.manajemen_api_zoom_sport.service;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.dto.ShiftResponse; // TAMBAH IMPORT INI
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.*;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class KasirShiftService {

    @Autowired private KasirShiftRepository kasirShiftRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private ShiftRepository shiftRepo;
    @Autowired private TransaksiRepository transaksiRepo;

    public ShiftResponse bukaShift(String username, BigDecimal saldoAwal) { // GANTI RETURN TYPE
        User kasir = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Kasir tidak ditemukan"));

        kasirShiftRepo.findByKasir_UsernameAndStatus(username, "AKTIF")
                .ifPresent(s -> { throw new RuntimeException("Shift sudah dibuka"); });

        Shift template = shiftRepo.findByStatus(Shift.Status.AKTIF)
                .stream().findFirst()
                .orElseThrow(() -> new RuntimeException("Tidak ada shift aktif"));

        KasirShift ks = new KasirShift();
        ks.setKasir(kasir);
        ks.setShiftTemplate(template);
        ks.setSaldoAwal(saldoAwal);
        ks.setWaktuBuka(LocalDateTime.now());
        ks.setStatus("AKTIF");

        KasirShift saved = kasirShiftRepo.save(ks); // simpan dulu

        // RETURN DTO, BUKAN ENTITY!
        return new ShiftResponse(
                saved.getId(),
                kasir.getFullName(),
                saved.getWaktuBuka(),
                null, // waktuTutup belum ada
                saldoAwal,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                "AKTIF"
        );
    }

    public ShiftResponse tutupShift(Long id, String username, BigDecimal saldoAkhir) { // GANTI RETURN TYPE
        KasirShift ks = kasirShiftRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Shift tidak ditemukan"));

        if (!ks.getKasir().getUsername().equals(username)) {
            throw new RuntimeException("Hanya kasir pemilik yang bisa menutup");
        }
        if (!"AKTIF".equals(ks.getStatus())) {
            throw new RuntimeException("Shift sudah ditutup");
        }

        ks.setWaktuTutup(LocalDateTime.now());
        ks.setStatus("SELESAI");
        ks.setSaldoAkhir(saldoAkhir);

        List<Transaksi> transaksiList = transaksiRepo.findAllByStatusAndWaktuSelesaiBetween(
                Transaksi.StatusTransaksi.LUNAS,
                ks.getWaktuBuka(),
                ks.getWaktuTutup()
        );

        BigDecimal tunai = BigDecimal.ZERO;
        BigDecimal qris = BigDecimal.ZERO;

        for (Transaksi t : transaksiList) {
            if ("TUNAI".equals(t.getMetodePembayaran().name())) {
                tunai = tunai.add(t.getTotalAkhir());
            } else if ("QRIS".equals(t.getMetodePembayaran().name())) {
                qris = qris.add(t.getTotalAkhir());
            }
        }

        ks.setTotalPenjualanTunai(tunai);
        ks.setTotalPenjualanQris(qris);

        BigDecimal totalPenjualan = tunai.add(qris);
        BigDecimal selisih = saldoAkhir.subtract(ks.getSaldoAwal()).subtract(totalPenjualan);
        ks.setSelisihKas(selisih);

        KasirShift saved = kasirShiftRepo.save(ks); // simpan dulu

        // RETURN DTO, BUKAN ENTITY!
        return new ShiftResponse(
                saved.getId(),
                ks.getKasir().getFullName(),
                saved.getWaktuBuka(),
                saved.getWaktuTutup(),
                saved.getSaldoAwal(),
                tunai,
                qris,
                selisih,
                saved.getStatus()
        );
    }

    public KasirShift getShiftAktif(String username) {
        return kasirShiftRepo.findByKasir_UsernameAndStatus(username, "AKTIF")
                .orElseThrow(() -> new RuntimeException("Tidak ada shift aktif"));
    }
}