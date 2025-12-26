// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/repository/ShiftRepository.java

package com.kasir_zoom_sport.manajemen_api_zoom_sport.repository;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Shift;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ShiftRepository extends JpaRepository<Shift, Long> {
    List<Shift> findByStatus(Shift.Status status);
}
