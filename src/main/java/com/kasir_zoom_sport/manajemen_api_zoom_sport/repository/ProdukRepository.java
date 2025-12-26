package com.kasir_zoom_sport.manajemen_api_zoom_sport.repository;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Produk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdukRepository extends JpaRepository<Produk, Long> {
    // Anda bisa tambahkan query custom di sini nanti
    //
    // List<Produk> findByKategori(KategoriProduk kategori);
    // List<Produk> findByStokLessThanEqual(Integer batasStokMinim);
}