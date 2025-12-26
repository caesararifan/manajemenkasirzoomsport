package com.kasir_zoom_sport.manajemen_api_zoom_sport.model; // (Sesuaikan paket Anda)

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class RoleConverter implements AttributeConverter<Role, String> {

    /**
     * Dipanggil saat MENYIMPAN ke database.
     * Mengambil enum (misal: Role.ADMIN) dan menyimpannya sebagai string.
     * Kita simpan sebagai huruf besar standar (ADMIN).
     */
    @Override
    public String convertToDatabaseColumn(Role role) {
        if (role == null) {
            return null;
        }
        return role.name(); // Menyimpan sebagai "ADMIN", "KASIR", dll.
    }

    /**
     * Dipanggil saat MEMBACA dari database.
     * Ini adalah bagian terpenting untuk Anda.
     */
    @Override
    public Role convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) {
            return null;
        }

        // Ubah string dari DB menjadi HURUF BESAR SEMUA sebelum dicocokkan ke Enum
        String dbDataUpperCase = dbData.toUpperCase();

        try {
            // "Admin" -> "ADMIN" -> Role.ADMIN
            // "admin" -> "ADMIN" -> Role.ADMIN
            // "Kasir" -> "KASIR" -> Role.KASIR
            return Role.valueOf(dbDataUpperCase);
        } catch (IllegalArgumentException e) {
            // Tangani jika ada role di DB yang tidak dikenal di Java
            // Misalnya, Anda bisa melempar error atau return role default
            throw new IllegalArgumentException("Nilai role '" + dbData + "' tidak dikenal di enum Role.java");
        }
    }
}