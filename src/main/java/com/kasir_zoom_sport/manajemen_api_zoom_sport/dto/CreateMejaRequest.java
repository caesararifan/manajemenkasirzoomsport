package com.kasir_zoom_sport.manajemen_api_zoom_sport.dto;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Meja;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateMejaRequest {

    @NotBlank(message = "Nomor meja wajib diisi")
    private String nomorMeja;

    @NotNull(message = "Tipe meja wajib dipilih")
    private Meja.TipeMeja tipeMeja;

    // --- CONSTRUCTOR DEFAULT ---
    public CreateMejaRequest() { }

    // --- GETTER & SETTER ---
    public String getNomorMeja() { 
        return nomorMeja; 
    }

    public void setNomorMeja(String nomorMeja) { 
        this.nomorMeja = nomorMeja; 
    }

    public Meja.TipeMeja getTipeMeja() { 
        return tipeMeja; 
    }

    public void setTipeMeja(Meja.TipeMeja tipeMeja) { 
        this.tipeMeja = tipeMeja; 
    }
}
