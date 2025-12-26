// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/model/DetailTransaksi.java

package com.kasir_zoom_sport.manajemen_api_zoom_sport.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "detail_transaksi")
public class DetailTransaksi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detail") // SESUAIKAN DENGAN NAMA KOLOM DI DB!
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_transaksi", nullable = false)
    @JsonBackReference
    private Transaksi transaksi;

    @ManyToOne
    @JoinColumn(name = "id_produk", nullable = false)
    private Produk produk;

    @Column(name = "jumlah")
    private Integer jumlah;

    @Column(name = "harga_saat_jual", precision = 10, scale = 2)
    private BigDecimal hargaSaatJual;

    @Column(name = "subtotal", precision = 10, scale = 2)
    private BigDecimal subtotal;

    // --- GETTER & SETTER ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Transaksi getTransaksi() { return transaksi; }
    public void setTransaksi(Transaksi transaksi) { this.transaksi = transaksi; }

    public Produk getProduk() { return produk; }
    public void setProduk(Produk produk) { this.produk = produk; }

    public Integer getJumlah() { return jumlah; }
    public void setJumlah(Integer jumlah) { this.jumlah = jumlah; }

    public BigDecimal getHargaSaatJual() { return hargaSaatJual; }
    public void setHargaSaatJual(BigDecimal hargaSaatJual) { this.hargaSaatJual = hargaSaatJual; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
}