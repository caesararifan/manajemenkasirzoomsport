package com.kasir_zoom_sport.manajemen_api_zoom_sport.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Collection; // <-- Impor baru
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
// Impor untuk UserDetails
import org.springframework.security.core.GrantedAuthority; 
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Table(name = "users")
public class User implements UserDetails { // <-- IMPLEMENTASI UserDetails

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ===== MEMPERBAIKI BUG "Data truncated" =====
    @Enumerated(EnumType.STRING) // <-- WAJIB DITAMBAHKAN
    @Column(length = 255, nullable = false)
    private Role role;
    // ==========================================

    @Column(nullable = false, unique = true)
    private String username;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "full_name")
    private String fullName;

    // ===== MEMPERBAIKI createdAt YANG NULL =====
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    // ==========================================

    @OneToMany(mappedBy = "kasir")
    @JsonIgnore
    private List<Transaksi> transaksiYangDitangani;

    // ===== Method Otomatis untuk createdAt =====
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
    // ========================================

    // ... (Getter dan Setter Anda untuk id, role, username, dll...) ...
    // ... (Pastikan Anda punya getter/setter untuk semua field di atas) ...

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public String getUsername() { return username; } // <-- Sudah ada
    public void setUsername(String username) { this.username = username; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public List<Transaksi> getTransaksiYangDitangani() { return transaksiYangDitangani; }
    public void setTransaksiYangDitangani(List<Transaksi> transaksiYangDitangani) { this.transaksiYangDitangani = transaksiYangDitangani; }


    // ===== METHOD BARU DARI IMPLEMENTASI UserDetails =====
    // Spring Security sekarang akan memanggil ini
    
    @Override
    @JsonIgnore // Sembunyikan dari JSON
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Ini memberi tahu Spring Security apa role user ini
        // Awalan "ROLE_" sangat penting untuk @PreAuthorize
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    @JsonIgnore // Sembunyikan dari JSON
    public String getPassword() {
        // Ini memberi tahu Spring Security di mana menemukan password
        return this.passwordHash; // <-- Menggunakan field Anda
    }

    @Override
    @JsonIgnore // Sembunyikan dari JSON
    public boolean isAccountNonExpired() {
        return true; // Akun tidak pernah kedaluwarsa
    }

    @Override
    @JsonIgnore // Sembunyikan dari JSON
    public boolean isAccountNonLocked() {
        return true; // Akun tidak pernah dikunci
    }

    @Override
    @JsonIgnore // Sembunyikan dari JSON
    public boolean isCredentialsNonExpired() {
        return true; // Kredensial tidak pernah kedaluwarsa
    }

    @Override
    @JsonIgnore // Sembunyikan dari JSON
    public boolean isEnabled() {
        return true; // Akun selalu aktif
    }
    // ====================================================

    // Tambahkan di dalam class User.java
    @OneToMany(mappedBy = "kasir")
    private List<KasirShift> kasirShifts;
}

