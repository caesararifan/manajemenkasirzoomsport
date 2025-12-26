// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/dto/TutupShiftRequest.java
package com.kasir_zoom_sport.manajemen_api_zoom_sport.dto;

import java.math.BigDecimal;

public record TutupShiftRequest(
        Long shiftId,           // TAMBAHKAN INI
        BigDecimal tunai,
        BigDecimal qris,
        BigDecimal kasFisik
) {}