// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/model/Transaksi.java

package com.kasir_zoom_sport.manajemen_api_zoom_sport.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;   // TAMBAHAN
import java.util.List;       // TAMBAHAN

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "transaksi")
public class Transaksi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_transaksi")
    private Long id;

    @Column(name = "id_shift", nullable = false)
    private Long idShift;

    @ManyToOne
    @JoinColumn(name = "id_meja", nullable = false)
    private Meja meja;

    @ManyToOne
    @JoinColumn(name = "id_kasir", nullable = false)
    private User kasir;

    @ManyToOne
    @JoinColumn(name = "id_tarif", nullable = false)
    private Tarif tarif;

    @Column(name = "waktu_mulai")
    private LocalDateTime waktuMulai;

    @Column(name = "waktu_selesai")
    private LocalDateTime waktuSelesai;

    @Column(name = "durasi_menit")
    private Integer durasiMenit;

    @Column(name = "total_sewa", precision = 10, scale = 2)
    private BigDecimal totalSewa = BigDecimal.ZERO;

    @Column(name = "total_fnb", precision = 10, scale = 2)
    private BigDecimal totalFnb = BigDecimal.ZERO;

    @Column(name = "pajak", precision = 10, scale = 2)
    private BigDecimal pajak = BigDecimal.ZERO;

    @Column(name = "diskon", precision = 10, scale = 2)
    private BigDecimal diskon = BigDecimal.ZERO;

    @Column(name = "total_akhir", precision = 10, scale = 2)
    private BigDecimal totalAkhir = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StatusTransaksi status;

    @Enumerated(EnumType.STRING)
    @Column(name = "metode_pembayaran")
    private MetodePembayaran metodePembayaran;

    // TAMBAHAN: RELASI KE DETAIL F&B
    @OneToMany(mappedBy = "transaksi", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("transaksi")
    private List<DetailTransaksi> detailItems = new ArrayList<>();

    public Long getIdShift() { return idShift; }
    public void setIdShift(Long idShift) { this.idShift = idShift; }

    // --- ENUM ---
    public enum StatusTransaksi {
        BERJALAN, BILLING_SIAP, LUNAS
    }

    // --- GETTER & SETTER ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Meja getMeja() { return meja; }
    public void setMeja(Meja meja) { this.meja = meja; }

    public User getKasir() { return kasir; }
    public void setKasir(User kasir) { this.kasir = kasir; }

    public Tarif getTarif() { return tarif; }
    public void setTarif(Tarif tarif) { this.tarif = tarif; }

    public LocalDateTime getWaktuMulai() { return waktuMulai; }
    public void setWaktuMulai(LocalDateTime waktuMulai) { this.waktuMulai = waktuMulai; }

    public LocalDateTime getWaktuSelesai() { return waktuSelesai; }
    public void setWaktuSelesai(LocalDateTime waktuSelesai) { this.waktuSelesai = waktuSelesai; }

    public Integer getDurasiMenit() { return durasiMenit; }
    public void setDurasiMenit(Integer durasiMenit) { this.durasiMenit = durasiMenit; }

    public BigDecimal getTotalSewa() { return totalSewa; }
    public void setTotalSewa(BigDecimal totalSewa) { this.totalSewa = totalSewa; }

    public BigDecimal getTotalFnb() { return totalFnb; }
    public void setTotalFnb(BigDecimal totalFnb) { this.totalFnb = totalFnb; }

    public BigDecimal getPajak() { return pajak; }
    public void setPajak(BigDecimal pajak) { this.pajak = pajak; }

    public BigDecimal getDiskon() { return diskon; }
    public void setDiskon(BigDecimal diskon) { this.diskon = diskon; }

    public BigDecimal getTotalAkhir() { return totalAkhir; }
    public void setTotalAkhir(BigDecimal totalAkhir) { this.totalAkhir = totalAkhir; }

    public StatusTransaksi getStatus() { return status; }
    public void setStatus(StatusTransaksi status) { this.status = status; }

    public MetodePembayaran getMetodePembayaran() { return metodePembayaran; }
    public void setMetodePembayaran(MetodePembayaran metodePembayaran) { this.metodePembayaran = metodePembayaran; }

    // TAMBAHAN: GETTER & SETTER DETAIL ITEMS
    public List<DetailTransaksi> getDetailItems() {
        return detailItems;
    }

    public void setDetailItems(List<DetailTransaksi> detailItems) {
        this.detailItems = detailItems;
    }
}