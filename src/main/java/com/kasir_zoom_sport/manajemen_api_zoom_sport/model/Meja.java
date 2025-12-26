package com.kasir_zoom_sport.manajemen_api_zoom_sport.model;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "meja")
public class Meja {

    // --- ENUM UNTUK TIPE MEJA ---
    public enum TipeMeja {
        Pool,
        Caroom,
        VIP
    }

    // --- ENUM UNTUK STATUS MEJA ---
    // (Converter akan mengubah 'Sedang_Main' -> 'Sedang Main' saat ke DB)
    public enum StatusMeja {
        Kosong,
        Sedang_Main,  // Merepresentasikan 'Sedang Main' di SQL
        Billing_Siap  // Merepresentasikan 'Billing Siap' di SQL
    }

    // --- FIELD DATABASE ---

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nomor_meja", nullable = false, unique = true)
    private String nomorMeja;

    // Menggunakan EnumType.STRING karena TipeMeja (Pool, VIP) tidak pakai spasi
    @Enumerated(EnumType.STRING)
    @Column(name = "tipe_meja", nullable = false)
    private TipeMeja tipeMeja;

    // @Enumerated DIHAPUS dari sini agar StatusMejaConverter.java 
    // yang Anda buat bisa bekerja
    @Column(name = "status", nullable = false)
    private StatusMeja status;
    
    // --- RELASI KE TRANSAKSI ---
    // Satu Meja bisa memiliki BANYAK Transaksi (riwayat)
    @OneToMany(mappedBy = "meja")
    @JsonIgnore // Mencegah looping JSON
    private List<Transaksi> riwayatTransaksi;
    
    // --- CONSTRUCTORS ---

    // Constructor default (kosong) diperlukan oleh JPA
    public Meja() {
        this.status = StatusMeja.Kosong;
    }

    // Constructor untuk membuat meja baru (digunakan di service)
    public Meja(String nomorMeja, TipeMeja tipeMeja) {
        this.nomorMeja = nomorMeja;
        this.tipeMeja = tipeMeja;
        this.status = StatusMeja.Kosong; // Default status
    }

    // --- GETTER DAN SETTER LENGKAP ---
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomorMeja() {
        return nomorMeja;
    }

    public void setNomorMeja(String nomorMeja) {
        this.nomorMeja = nomorMeja;
    }

    public TipeMeja getTipeMeja() {
        return tipeMeja;
    }

    public void setTipeMeja(TipeMeja tipeMeja) {
        this.tipeMeja = tipeMeja;
    }

    public StatusMeja getStatus() {
        return status;
    }

    public void setStatus(StatusMeja status) {
        this.status = status;
    }
    
    public List<Transaksi> getRiwayatTransaksi() {
        return riwayatTransaksi;
    }

    public void setRiwayatTransaksi(List<Transaksi> riwayatTransaksi) {
        this.riwayatTransaksi = riwayatTransaksi;
    }
}