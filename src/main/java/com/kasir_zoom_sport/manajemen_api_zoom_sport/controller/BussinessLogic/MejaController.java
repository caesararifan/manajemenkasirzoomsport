package com.kasir_zoom_sport.manajemen_api_zoom_sport.controller.BussinessLogic;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.dto.CreateMejaRequest;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Meja;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Meja.StatusMeja;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.service.MejaService;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meja")
@CrossOrigin(origins = "*")
public class MejaController {

    @Autowired
    private MejaService mejaService;

    @GetMapping
    public List<Meja> getAllMeja() {
        return mejaService.getAllMeja();
    }

    @GetMapping("/{id}")
    public Meja getMejaById(@PathVariable Long id) {
        return mejaService.getMejaById(id)
                .orElseThrow(() -> new RuntimeException("Meja tidak ditemukan"));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Meja createMeja(@Valid @RequestBody CreateMejaRequest dto) {
        return mejaService.createMeja(dto.getNomorMeja(), dto.getTipeMeja());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Meja updateMeja(@PathVariable Long id, @Valid @RequestBody CreateMejaRequest dto) {
        return mejaService.updateMeja(id, dto.getNomorMeja(), dto.getTipeMeja());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteMeja(@PathVariable Long id) {
        mejaService.deleteMeja(id);
        return ResponseEntity.ok("Meja dengan ID " + id + " berhasil dihapus.");
    }

    @PostMapping("/start/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public Meja startMeja(@PathVariable Long id) {
        return mejaService.startMeja(id);
    }

    @PostMapping("/stop/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public Meja stopMeja(@PathVariable Long id) {
        return mejaService.stopMeja(id);
    }

    @PostMapping("/pindah")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public Meja pindahMeja(@RequestParam Long idMejaAsal, @RequestParam Long idMejaTujuan) {
        return mejaService.pindahMeja(idMejaAsal, idMejaTujuan);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public Meja updateStatus(@PathVariable Long id, @RequestParam StatusMeja status) {
        return mejaService.updateStatus(id, status);
    }
}
