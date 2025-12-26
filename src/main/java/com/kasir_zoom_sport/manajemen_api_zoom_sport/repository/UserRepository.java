package com.kasir_zoom_sport.manajemen_api_zoom_sport.repository;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional; // <-- PASTIKAN ANDA IMPORT INI

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // PERBAIKAN: Ubah return type method ini
    Optional<User> findByUsername(String username); 
}