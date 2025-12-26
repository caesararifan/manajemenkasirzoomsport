package com.kasir_zoom_sport.manajemen_api_zoom_sport.controller;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.User;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @RestController: Memberitahu Spring bahwa ini adalah API Controller (mengembalikan JSON).
 * @RequestMapping: Menetapkan rute dasar untuk semua metode di kelas ini.
 */
@RestController
@RequestMapping("/api/users") // Alamat dasarnya: http://localhost:8081/api/users
public class ActiveOrDeactive {

    // "Suntikkan" (Inject) Repository yang kita buat tadi
    // Agar Controller ini bisa berbicara ke database
    @Autowired
    private UserRepository userRepository;

    /**
     * @GetMapping: Ini adalah rute pertama Baginda Raja!
     * Metode ini akan menangani permintaan HTTP GET ke alamat /api/users
     */
    @GetMapping
    public List<User> getAllUsers() {
        // Kita panggil fungsi 'findAll()' yang otomatis dibuatkan oleh JpaRepository
        // Ini akan mengambil SEMUA data dari tabel 'users'
        return userRepository.findAll();
    }

    // --- Nanti Baginda Raja bisa tambahkan rute lain di sini ---
    // Misalnya @PostMapping untuk MEMBUAT user baru
    // Atau @GetMapping("/{id}") untuk MENDAPATKAN satu user
}