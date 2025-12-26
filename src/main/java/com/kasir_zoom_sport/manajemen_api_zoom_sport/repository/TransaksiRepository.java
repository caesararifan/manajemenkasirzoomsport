package com.kasir_zoom_sport.manajemen_api_zoom_sport.repository;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Transaksi;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransaksiRepository extends JpaRepository<Transaksi, Long> {
    Optional<Transaksi> findByMejaIdAndStatus(Long mejaId, Transaksi.StatusTransaksi status);
    List<Transaksi> findAllByStatusAndWaktuSelesaiBetween(
            Transaksi.StatusTransaksi status,
            LocalDateTime dari,
            LocalDateTime sampai
    );

    List<Transaksi> findAllByWaktuSelesaiBetween(
            LocalDateTime dari,
            LocalDateTime sampai
    );

}