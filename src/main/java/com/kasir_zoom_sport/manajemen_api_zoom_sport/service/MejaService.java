package com.kasir_zoom_sport.manajemen_api_zoom_sport.service;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Meja;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Meja.StatusMeja;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Meja.TipeMeja;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.repository.MejaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MejaService {

    @Autowired
    private MejaRepository mejaRepository;

    // --- Ambil semua meja ---
    public List<Meja> getAllMeja() {
        return mejaRepository.findAll();
    }

    // --- Ambil meja berdasarkan ID ---
    public Optional<Meja> getMejaById(Long id) {
        return mejaRepository.findById(id);
    }

    // --- Buat meja baru ---
    public Meja createMeja(String nomorMeja, TipeMeja tipeMeja) {
        Meja meja = new Meja(nomorMeja, tipeMeja);
        meja.setStatus(StatusMeja.Kosong); // default
        return mejaRepository.save(meja);
    }

    // --- Update data meja ---
    public Meja updateMeja(Long id, String nomorMeja, TipeMeja tipeMeja) {
        Meja meja = mejaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Meja tidak ditemukan"));

        meja.setNomorMeja(nomorMeja);
        meja.setTipeMeja(tipeMeja);
        // Status tidak diubah di sini
        return mejaRepository.save(meja);
    }

    // --- Hapus meja ---
    public void deleteMeja(Long id) {
        Meja meja = mejaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Meja tidak ditemukan"));

        if (meja.getStatus() != StatusMeja.Kosong) {
            throw new RuntimeException("Meja sedang digunakan atau billing belum selesai, tidak bisa dihapus");
        }

        mejaRepository.delete(meja);
    }

    // --- Mulai meja (Start Timer) ---
    public Meja startMeja(Long id) {
        Meja meja = mejaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Meja tidak ditemukan"));

        if (meja.getStatus() != StatusMeja.Kosong) {
            throw new RuntimeException("Meja tidak kosong, tidak bisa dimulai");
        }

        meja.setStatus(StatusMeja.Sedang_Main);
        // TODO: Tambahkan logika membuat Transaksi baru
        return mejaRepository.save(meja);
    }

    // --- Stop meja (Stop Timer) ---
    public Meja stopMeja(Long id) {
        Meja meja = mejaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Meja tidak ditemukan"));

        if (meja.getStatus() != StatusMeja.Sedang_Main) {
            throw new RuntimeException("Meja tidak sedang main, tidak bisa di-stop");
        }

        meja.setStatus(StatusMeja.Billing_Siap);
        // TODO: Tambahkan logika update Transaksi (WaktuSelesai, total billing)
        return mejaRepository.save(meja);
    }

    // --- Pindah meja ---
    public Meja pindahMeja(Long idMejaAsal, Long idMejaTujuan) {
        Meja mejaAsal = mejaRepository.findById(idMejaAsal)
                .orElseThrow(() -> new RuntimeException("Meja asal tidak ditemukan"));

        Meja mejaTujuan = mejaRepository.findById(idMejaTujuan)
                .orElseThrow(() -> new RuntimeException("Meja tujuan tidak ditemukan"));

        if (mejaAsal.getStatus() != StatusMeja.Sedang_Main) {
            throw new RuntimeException("Meja asal tidak sedang dimainkan");
        }

        if (mejaTujuan.getStatus() != StatusMeja.Kosong) {
            throw new RuntimeException("Meja tujuan tidak kosong");
        }

        // TODO: Logika memindahkan transaksi dari mejaAsal ke mejaTujuan
        // Contoh: update transaksi aktif mejaAsal -> mejaTujuan

        mejaAsal.setStatus(StatusMeja.Kosong);
        mejaTujuan.setStatus(StatusMeja.Sedang_Main);

        mejaRepository.save(mejaAsal);
        return mejaRepository.save(mejaTujuan);
    }

    // --- Update status manual (misal Kosong / Billing Siap) ---
    public Meja updateStatus(Long id, StatusMeja status) {
        Meja meja = mejaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Meja tidak ditemukan"));

        meja.setStatus(status);
        return mejaRepository.save(meja);
    }
}
