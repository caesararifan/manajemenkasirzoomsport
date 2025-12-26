// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/model/Shift.java

package com.kasir_zoom_sport.manajemen_api_zoom_sport.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "shift")
public class Shift {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nama_shift", nullable = false, unique = true, length = 50)
    private String namaShift;

    @Column(name = "jam_mulai", nullable = false)
    private java.sql.Time jamMulai;

    @Column(name = "jam_selesai", nullable = false)
    private java.sql.Time jamSelesai;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status = Status.TIDAK_AKTIF;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum Status {
        AKTIF, TIDAK_AKTIF
    }

    // GETTER & SETTER
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNamaShift() { return namaShift; }
    public void setNamaShift(String namaShift) { this.namaShift = namaShift; }

    public java.sql.Time getJamMulai() { return jamMulai; }
    public void setJamMulai(java.sql.Time jamMulai) { this.jamMulai = jamMulai; }

    public java.sql.Time getJamSelesai() { return jamSelesai; }
    public void setJamSelesai(java.sql.Time jamSelesai) { this.jamSelesai = jamSelesai; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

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