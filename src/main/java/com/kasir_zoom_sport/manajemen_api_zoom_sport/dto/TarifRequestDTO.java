package com.kasir_zoom_sport.manajemen_api_zoom_sport.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalTime;

public class TarifRequestDTO {

    @NotNull
    @Size(min = 3, max = 255)
    private String namaTarif;

    @NotNull
    private BigDecimal hargaPerJam;

    private BigDecimal hargaPaket;

    private Integer minimumWaktuMenit;

    @NotNull
    private LocalTime berlakuDari;

    @NotNull
    private LocalTime berlakuSampai;

    // --- Getters & Setters ---
    public String getNamaTarif() { return namaTarif; }
    public void setNamaTarif(String namaTarif) { this.namaTarif = namaTarif; }
    public BigDecimal getHargaPerJam() { return hargaPerJam; }
    public void setHargaPerJam(BigDecimal hargaPerJam) { this.hargaPerJam = hargaPerJam; }
    public BigDecimal getHargaPaket() { return hargaPaket; }
    public void setHargaPaket(BigDecimal hargaPaket) { this.hargaPaket = hargaPaket; }
    public Integer getMinimumWaktuMenit() { return minimumWaktuMenit; }
    public void setMinimumWaktuMenit(Integer minimumWaktuMenit) { this.minimumWaktuMenit = minimumWaktuMenit; }
    public LocalTime getBerlakuDari() { return berlakuDari; }
    public void setBerlakuDari(LocalTime berlakuDari) { this.berlakuDari = berlakuDari; }
    public LocalTime getBerlakuSampai() { return berlakuSampai; }
    public void setBerlakuSampai(LocalTime berlakuSampai) { this.berlakuSampai = berlakuSampai; }
}
