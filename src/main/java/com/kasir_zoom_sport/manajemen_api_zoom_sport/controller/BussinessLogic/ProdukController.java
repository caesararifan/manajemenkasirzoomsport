package com.kasir_zoom_sport.manajemen_api_zoom_sport.controller.BussinessLogic;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Produk;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.repository.ProdukRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produk")
@CrossOrigin(origins = "*")
public class ProdukController {

    @Autowired
    private ProdukRepository produkRepository;
    /**
     * [Kasir & Admin] - Mendapatkan semua daftar produk F&B.
     * Ini digunakan kasir untuk menampilkan menu saat menambah pesanan.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR', 'USER')")
    public List<Produk> getAllProduk() {
        return produkRepository.findAll();
    }
    /**
     * [Admin] - (Sesuai User Flow Manajer)
     * Manajer menambah item F&B baru.
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Produk createProduk(@RequestBody Produk produk) {
        // Di aplikasi nyata, Anda harus menambahkan validasi di sini
        return produkRepository.save(produk);
    }

    /**
     * [Admin] - (Sesuai User Flow Manajer)
     * Manajer mengedit harga, stok, atau batas stok minimum.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Produk> updateProduk(@PathVariable Long id, @RequestBody Produk produkBaru) {
        return produkRepository.findById(id)
                .map(produk -> {
                    produk.setNamaProduk(produkBaru.getNamaProduk());
                    produk.setHarga(produkBaru.getHarga());
                    produk.setKategori(produkBaru.getKategori());
                    produk.setStok(produkBaru.getStok());
                    produk.setBatasStokMinim(produkBaru.getBatasStokMinim());
                    Produk updatedProduk = produkRepository.save(produk);
                    return ResponseEntity.ok(updatedProduk);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * [Admin] - Manajer menghapus produk dari menu.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteProduk(@PathVariable Long id) {
        return produkRepository.findById(id)
                .map(produk -> {
                    produkRepository.delete(produk);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/restock/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<Produk> restockProduk(@PathVariable Long id, @RequestParam int jumlah) {
        return produkRepository.findById(id)
                .map(produk -> {
                    produk.setStok(produk.getStok() + jumlah);
                    if (produk.getStok() < produk.getBatasStokMinim()) {
                        // Optional: Kirim notif stok low (implement di service jika perlu)
                    }
                    Produk updated = produkRepository.save(produk);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * [Admin] - Kurangi stok manual (misal barang rusak/hilang).
     */
    @PostMapping("/kurangi-stok/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Produk> kurangiStok(@PathVariable Long id, @RequestParam int jumlah) {
        return produkRepository.findById(id)
                .map(produk -> {
                    if (produk.getStok() < jumlah) {
                        throw new RuntimeException("Stok tidak cukup!");
                    }
                    produk.setStok(produk.getStok() - jumlah);
                    Produk updated = produkRepository.save(produk);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
