// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/repository/KasirShiftRepository.java

package com.kasir_zoom_sport.manajemen_api_zoom_sport.repository;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.KasirShift;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface KasirShiftRepository extends JpaRepository<KasirShift, Long> {
    
    Optional<KasirShift> findByKasir_UsernameAndStatus(String username, String status);
    
}