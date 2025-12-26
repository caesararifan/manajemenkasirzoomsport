package com.kasir_zoom_sport.manajemen_api_zoom_sport.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalTime;

/**
 * Entitas Tarif merepresentasikan skema harga untuk meja billiard.
 * Ini mencakup harga reguler per jam, harga paket, dan jam berlakunya.
 * Disesuaikan dengan skema SQL.
 */
@Entity
@Table(name = "tarif")
public class Tarif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // id BIGINT AUTO_INCREMENT PRIMARY KEY

    @Column(name = "nama_tarif", length = 255, nullable = false)
    private String namaTarif; // nama_tarif VARCHAR(255) NOT NULL

    @Column(name = "harga_per_jam", precision = 10, scale = 2, nullable = false)
    private BigDecimal hargaPerJam; // harga_per_jam DECIMAL(10, 2) NOT NULL

    @Column(name = "harga_paket", precision = 10, scale = 2)
    private BigDecimal hargaPaket; // harga_paket DECIMAL(10, 2) DEFAULT NULL

    @Column(name = "minimum_waktu")
    private Integer minimumWaktuMenit; // minimum_waktu INT DEFAULT 0

    @Column(name = "berlaku_dari", nullable = false)
    private LocalTime berlakuDari; // berlaku_dari TIME NOT NULL

    @Column(name = "berlaku_sampai", nullable = false)
    private LocalTime berlakuSampai; // berlaku_sampai TIME NOT NULL

    // Constructors
    public Tarif() {}

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNamaTarif() {
        return namaTarif;
    }

    public void setNamaTarif(String namaTarif) {
        this.namaTarif = namaTarif;
    }

    public BigDecimal getHargaPerJam() {
        return hargaPerJam;
    }

    public void setHargaPerJam(BigDecimal hargaPerJam) {
        this.hargaPerJam = hargaPerJam;
    }

    public BigDecimal getHargaPaket() {
        return hargaPaket;
    }

    public void setHargaPaket(BigDecimal hargaPaket) {
        this.hargaPaket = hargaPaket;
    }

    public Integer getMinimumWaktuMenit() {
        return minimumWaktuMenit;
    }

    public void setMinimumWaktuMenit(Integer minimumWaktuMenit) {
        this.minimumWaktuMenit = minimumWaktuMenit;
    }

    public LocalTime getBerlakuDari() {
        return berlakuDari;
    }

    public void setBerlakuDari(LocalTime berlakuDari) {
        this.berlakuDari = berlakuDari;
    }

    public LocalTime getBerlakuSampai() {
        return berlakuSampai;
    }

    public void setBerlakuSampai(LocalTime berlakuSampai) {
        this.berlakuSampai = berlakuSampai;
    }
}