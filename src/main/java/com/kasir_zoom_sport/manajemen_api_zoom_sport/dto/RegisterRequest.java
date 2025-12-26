package com.kasir_zoom_sport.manajemen_api_zoom_sport.dto;

// Kita tambahkan validasi untuk memastikan data tidak kosong
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Ini adalah Data Transfer Object (DTO).
 * Tugasnya HANYA untuk membawa data registrasi dari request (Postman)
 * ke Controller kita.
 * Ini BUKAN entitas database.
 */
public class RegisterRequest {

    @NotBlank(message = "Username tidak boleh kosong")
    @Size(min = 4, message = "Username minimal 4 karakter")
    private String username;

    @NotBlank(message = "Password tidak boleh kosong")
    @Size(min = 6, message = "Password minimal 6 karakter")
    private String password; // <-- Menerima "password" (bukan passwordHash)

    @NotBlank(message = "Nama lengkap tidak boleh kosong")
    private String fullName;

    private String role;

    // --- Getter dan Setter ---
    // (Dibutuhkan oleh Java untuk membaca data JSON)

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}

