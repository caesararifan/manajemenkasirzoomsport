package com.kasir_zoom_sport.manajemen_api_zoom_sport.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ShiftResponse(
        Long id,
        String namaKasir,
        LocalDateTime waktuBuka,
        LocalDateTime waktuTutup,
        BigDecimal saldoAwal,
        BigDecimal totalTunai,
        BigDecimal totalQris,
        BigDecimal selisihKas,
        String status
) {}