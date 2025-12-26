package com.kasir_zoom_sport.manajemen_api_zoom_sport.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "produk")
public class Produk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String namaProduk;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal harga;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private KategoriProduk kategori;

    @Column(nullable = false)
    private Integer stok;

    @Column(nullable = false)
    private Integer batasStokMinim;

    // Constructors
    public Produk() {}

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public BigDecimal getHarga() {
        return harga;
    }

    public void setHarga(BigDecimal harga) {
        this.harga = harga;
    }

    public KategoriProduk getKategori() {
        return kategori;
    }

    public void setKategori(KategoriProduk kategori) {
        this.kategori = kategori;
    }

    public Integer getStok() {
        return stok;
    }

    public void setStok(Integer stok) {
        this.stok = stok;
    }

    public Integer getBatasStokMinim() {
        return batasStokMinim;
    }

    public void setBatasStokMinim(Integer batasStokMinim) {
        this.batasStokMinim = batasStokMinim;
    }
}
