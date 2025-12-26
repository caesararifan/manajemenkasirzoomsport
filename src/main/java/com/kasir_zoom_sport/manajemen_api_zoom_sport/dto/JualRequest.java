package com.kasir_zoom_sport.manajemen_api_zoom_sport.dto;

import java.util.List;

public record JualRequest(
        Long shiftId,
        String metodePembayaran, // "TUNAI" atau "QRIS"
        List<ItemJual> items
) {}

record ItemJual(Long produkId, Integer jumlah) {}