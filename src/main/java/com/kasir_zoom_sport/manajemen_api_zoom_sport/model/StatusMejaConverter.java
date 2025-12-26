package com.kasir_zoom_sport.manajemen_api_zoom_sport.model; // (atau paket Anda)

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Meja.StatusMeja;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true) // <-- Anotasi ini sangat penting
public class StatusMejaConverter implements AttributeConverter<StatusMeja, String> {

    @Override
    public String convertToDatabaseColumn(StatusMeja status) {
        if (status == null) {
            return null;
        }
        return status.name().replace('_', ' '); // Sedang_Main -> "Sedang Main"
    }

    @Override
    public StatusMeja convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        return StatusMeja.valueOf(dbData.replace(' ', '_')); // "Sedang Main" -> Sedang_Main
    }
}