package com.kasir_zoom_sport.manajemen_api_zoom_sport.controller.BussinessLogic;

// 1. IMPORT DTO DAN VALIDASI
import com.kasir_zoom_sport.manajemen_api_zoom_sport.dto.TarifRequestDTO;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Tarif;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.service.TarifService;
import jakarta.validation.Valid; // <-- PENTING untuk validasi
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

// 2. HAPUS IMPORT YANG TIDAK PERLU
// import org.springframework.format.annotation.DateTimeFormat; // <-- Tidak perlu lagi
// import java.math.BigDecimal; // <-- Tidak perlu lagi
// import java.time.LocalTime; // <-- Tidak perlu lagi
import java.util.List;

@RestController
@RequestMapping("/api/tarif")
@CrossOrigin(origins = "*")
public class TarifController {

    @Autowired
    private TarifService tarifService;

    /**
     * Endpoint untuk mendapatkan semua tarif.
     * (TIDAK BERUBAH)
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR', 'USER')")
    public List<Tarif> getAllTarif() {
        return tarifService.getAllTarif();
    }

    /**
     * Endpoint untuk mendapatkan satu tarif berdasarkan ID.
     * (TIDAK BERUBAH)
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR', 'USER')")
    public ResponseEntity<Tarif> getTarifById(@PathVariable Long id) {
        return tarifService.getTarifById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint untuk membuat tarif baru.
     * --- BERUBAH ---
     * Sekarang menggunakan @Valid dan @RequestBody DTO.
     * Klien harus mengirim data sebagai JSON, bukan form-data.
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Tarif createTarif(@Valid @RequestBody TarifRequestDTO dto) {
        // Logika dipindahkan ke service, controller hanya meneruskan DTO
        return tarifService.createTarif(dto);
    }

    /**
     * Endpoint untuk mengupdate tarif yang ada.
     * --- BERUBAH ---
     * Sekarang menggunakan @Valid dan @RequestBody DTO.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Tarif updateTarif(
            @PathVariable Long id,
            @Valid @RequestBody TarifRequestDTO dto) {
        
        // Logika dipindahkan ke service
        return tarifService.updateTarif(id, dto);
    }

    /**
     * Endpoint untuk menghapus tarif.
     * (TIDAK BERUBAH)
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteTarif(@PathVariable Long id) {
        tarifService.deleteTarif(id);
        return ResponseEntity.ok().body("Tarif dengan ID " + id + " berhasil dihapus.");
    }
}