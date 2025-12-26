package com.kasir_zoom_sport.manajemen_api_zoom_sport.controller.Auth;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.dto.LoginRequest;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.dto.RegisterRequest;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Role;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.User;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.repository.UserRepository;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.service.JwtService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    /**
     * 🔐 LOGIN
     */
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody LoginRequest loginData) {

        Optional<User> userOptional = userRepository.findByUsername(loginData.getUsername());
        if (userOptional.isEmpty()) {
            return ResponseEntity.status(401).body("❌ Username tidak ditemukan!");
        }

        User user = userOptional.get();

        if (!passwordEncoder.matches(loginData.getPassword(), user.getPasswordHash())) {
            return ResponseEntity.status(401).body("❌ Password salah!");
        }

        // Role sesuai USER/KASIR/ADMIN tanpa prefix ganda
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", "ROLE_"+ user.getRole().name()); // ADMIN, KASIR, atau USER

        // Generate token JWT
        String token = jwtService.generateToken(
            claims,
            new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPasswordHash(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
            )
        );

        return ResponseEntity.ok(Map.of(
            "message", "✅ Login berhasil!",
            "token", token,
            "username", user.getUsername(),
            "fullName", user.getFullName(),
            "role", user.getRole().name()
        ));
    }

    /**
     * REGISTER DENGAN ROLE DINAMIS
     */
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @Valid @RequestBody RegisterRequest requestData,
            @AuthenticationPrincipal org.springframework.security.core.userdetails.User principal) { // User yang login (jika ada)

        try {
            // Default role: USER
            Role requestedRole = Role.USER;

            // Jika ada input role, parse
            if (requestData.getRole() != null && !requestData.getRole().trim().isEmpty()) {
                try {
                    requestedRole = Role.valueOf(requestData.getRole().toUpperCase());
                } catch (IllegalArgumentException e) {
                    return ResponseEntity.badRequest()
                        .body("Error: Role tidak valid! Pilih: USER, KASIR, ADMIN");
                }
            }

            // Cek apakah user saat ini adalah ADMIN (untuk buat KASIR/ADMIN)
            boolean isAdmin = false;
            if (principal != null) {
                isAdmin = principal.getAuthorities().stream()
                    .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));
            }

            // Hanya ADMIN yang boleh buat KASIR atau ADMIN
            if ((requestedRole == Role.KASIR || requestedRole == Role.ADMIN) && !isAdmin) {
                return ResponseEntity.status(403)
                    .body("Error: Hanya ADMIN yang bisa membuat akun KASIR atau ADMIN!");
            }

            // Cek username sudah ada
            if (userRepository.findByUsername(requestData.getUsername()).isPresent()) {
                return ResponseEntity.badRequest()
                    .body("Error: Username '" + requestData.getUsername() + "' sudah terpakai!");
            }

            User user = new User();
            user.setUsername(requestData.getUsername());
            user.setFullName(requestData.getFullName());
            user.setPasswordHash(passwordEncoder.encode(requestData.getPassword()));
            user.setRole(requestedRole);

            User savedUser = userRepository.save(user);

            return ResponseEntity.ok(Map.of(
                "message", "Registrasi berhasil!",
                "username", savedUser.getUsername(),
                "fullName", savedUser.getFullName(),
                "role", savedUser.getRole().name()
            ));

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
    /**
     * 🛡️ REGISTER ADMIN
     */
    @PostMapping("/register-admin")
    public ResponseEntity<?> registerAdmin(@Valid @RequestBody RegisterRequest requestData) {
        try {
            User user = new User();
            user.setUsername(requestData.getUsername());
            user.setFullName(requestData.getFullName());
            user.setPasswordHash(passwordEncoder.encode(requestData.getPassword()));
            user.setRole(Role.ADMIN);

            User savedUser = userRepository.save(user);

            return ResponseEntity.ok(Map.of(
                "message", "✅ Admin berhasil dibuat!",
                "username", savedUser.getUsername(),
                "role", savedUser.getRole().name()
            ));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.badRequest().body("Error: Username sudah digunakan!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}
