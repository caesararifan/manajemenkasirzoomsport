package com.kasir_zoom_sport.manajemen_api_zoom_sport.repository;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.DetailTransaksi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailTransaksiRepository extends JpaRepository<DetailTransaksi, Long> {
}