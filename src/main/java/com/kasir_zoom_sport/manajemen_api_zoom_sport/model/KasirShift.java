// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/model/KasirShift.java

package com.kasir_zoom_sport.manajemen_api_zoom_sport.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "kasir_shift") // TABEL YANG BENAR!
public class KasirShift {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kasir_id", nullable = false)
    private User kasir;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shift_id")
    private Shift shiftTemplate; // PAGI / MALAM

    @Column(name = "saldo_awal", nullable = false)
    private BigDecimal saldoAwal;

    @Column(name = "saldo_akhir")
    private BigDecimal saldoAkhir;

    @Column(name = "selisih_kas")
    private BigDecimal selisihKas = BigDecimal.ZERO;

    @Column(name = "total_penjualan_tunai")
    private BigDecimal totalPenjualanTunai = BigDecimal.ZERO;

    @Column(name = "total_penjualan_qris")
    private BigDecimal totalPenjualanQris = BigDecimal.ZERO;

    @Column(name = "waktu_buka")
    private LocalDateTime waktuBuka;

    @Column(name = "waktu_tutup")
    private LocalDateTime waktuTutup;

    @Column(name = "status", length = 20)
    private String status = "AKTIF";

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // === GETTER & SETTER ===
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getKasir() { return kasir; }
    public void setKasir(User kasir) { this.kasir = kasir; }

    public Shift getShiftTemplate() { return shiftTemplate; }
    public void setShiftTemplate(Shift shiftTemplate) { this.shiftTemplate = shiftTemplate; }

    public BigDecimal getSaldoAwal() { return saldoAwal; }
    public void setSaldoAwal(BigDecimal saldoAwal) { this.saldoAwal = saldoAwal; }

    public BigDecimal getSaldoAkhir() { return saldoAkhir; }
    public void setSaldoAkhir(BigDecimal saldoAkhir) { this.saldoAkhir = saldoAkhir; }

    public BigDecimal getSelisihKas() { return selisihKas; }
    public void setSelisihKas(BigDecimal selisihKas) { this.selisihKas = selisihKas; }

    public BigDecimal getTotalPenjualanTunai() { return totalPenjualanTunai; }
    public void setTotalPenjualanTunai(BigDecimal totalPenjualanTunai) { this.totalPenjualanTunai = totalPenjualanTunai; }

    public BigDecimal getTotalPenjualanQris() { return totalPenjualanQris; }
    public void setTotalPenjualanQris(BigDecimal totalPenjualanQris) { this.totalPenjualanQris = totalPenjualanQris; }

    public LocalDateTime getWaktuBuka() { return waktuBuka; }
    public void setWaktuBuka(LocalDateTime waktuBuka) { this.waktuBuka = waktuBuka; }

    public LocalDateTime getWaktuTutup() { return waktuTutup; }
    public void setWaktuTutup(LocalDateTime waktuTutup) { this.waktuTutup = waktuTutup; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}