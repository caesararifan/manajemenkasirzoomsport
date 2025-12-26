// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/controller/BussinessLogic/ShiftController.java

package com.kasir_zoom_sport.manajemen_api_zoom_sport.controller.BussinessLogic;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.dto.ShiftResponse;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.KasirShift;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Shift;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.service.KasirShiftService;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.service.ShiftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/shift")
@CrossOrigin(origins = "*")
public class ShiftController {

    @Autowired private ShiftService shiftService;
    @Autowired private KasirShiftService kasirShiftService;

    // === TEMPLATE SHIFT (ADMIN) ===
    @GetMapping("/template")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Shift>> getAllTemplates() {
        return ResponseEntity.ok(shiftService.getAllShifts());
    }

    @PostMapping("/template")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Shift> createTemplate(@RequestBody Shift shift) {
        return ResponseEntity.ok(shiftService.createShift(shift));
    }

    @PutMapping("/template/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Shift> updateTemplate(@PathVariable Long id, @RequestBody Shift shift) {
        return ResponseEntity.ok(shiftService.updateShift(id, shift));
    }

    @PostMapping("/template/{id}/aktifkan")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Shift> activateTemplate(@PathVariable Long id) {
        return ResponseEntity.ok(shiftService.activateShift(id));
    }

    @PostMapping("/template/{id}/nonaktifkan")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Shift> deactivateTemplate(@PathVariable Long id) {
        return ResponseEntity.ok(shiftService.deactivateShift(id));
    }

    @DeleteMapping("/template/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTemplate(@PathVariable Long id) {
        shiftService.deleteShift(id);
        return ResponseEntity.ok().build();
    }

    // === KASIR SHIFT HARIAN ===
    @PostMapping("/kasir/buka")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public ResponseEntity<ShiftResponse> bukaShift(@RequestParam BigDecimal saldoAwal) { // GANTI
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        ShiftResponse shift = kasirShiftService.bukaShift(username, saldoAwal); // GANTI
        return ResponseEntity.ok(shift);
    }

    @PostMapping("/kasir/tutup/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public ResponseEntity<ShiftResponse> tutupShift(
            @PathVariable Long id,
            @RequestParam BigDecimal saldoAkhir) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        ShiftResponse response = kasirShiftService.tutupShift(id, username, saldoAkhir);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/kasir/aktif")
    @PreAuthorize("hasAnyRole('ADMIN', 'KASIR')")
    public ResponseEntity<ShiftResponse> getShiftAktif() { // GANTI
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        KasirShift ks = kasirShiftService.getShiftAktif(username); // ambil entity dulu

        // Konversi ke DTO
        ShiftResponse response = new ShiftResponse(
                ks.getId(),
                ks.getKasir().getFullName(),
                ks.getWaktuBuka(),
                ks.getWaktuTutup(),
                ks.getSaldoAwal(),
                ks.getTotalPenjualanTunai(),
                ks.getTotalPenjualanQris(),
                ks.getSelisihKas(),
                ks.getStatus()
        );
        return ResponseEntity.ok(response);
    }
}