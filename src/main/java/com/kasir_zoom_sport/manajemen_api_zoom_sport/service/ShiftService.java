// src/main/java/com/kasir_zoom_sport/manajemen_api_zoom_sport/service/ShiftService.java

package com.kasir_zoom_sport.manajemen_api_zoom_sport.service;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Shift;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.repository.ShiftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ShiftService {

    @Autowired
    private ShiftRepository shiftRepo;

    
    public List<Shift> getAllShifts() {
        return shiftRepo.findAll();
    }

    public Shift createShift(Shift shift) {
        validateShift(shift);
        shift.setStatus(Shift.Status.TIDAK_AKTIF);
        return shiftRepo.save(shift);
    }

    public Shift updateShift(Long id, Shift updated) {
        Shift existing = shiftRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Shift tidak ditemukan: " + id));
        validateShift(updated);
        existing.setNamaShift(updated.getNamaShift());
        existing.setJamMulai(updated.getJamMulai());
        existing.setJamSelesai(updated.getJamSelesai());
        return shiftRepo.save(existing);
    }

    public Shift getShiftAktif() {
        List<Shift> shifts = shiftRepo.findByStatus(Shift.Status.AKTIF);
        if (shifts.isEmpty()) {
            throw new IllegalStateException("Tidak ada shift aktif! Admin harus mengaktifkan shift terlebih dahulu.");
        }
        return shifts.get(0);
    }
    
    
    public Shift activateShift(Long id) {
        shiftRepo.findByStatus(Shift.Status.AKTIF).forEach(s -> {
            s.setStatus(Shift.Status.TIDAK_AKTIF);
            shiftRepo.save(s);
        });

        Shift shift = shiftRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Shift tidak ditemukan: " + id));
        shift.setStatus(Shift.Status.AKTIF);
        return shiftRepo.save(shift);
    }

    

    public Shift deactivateShift(Long id) {
        Shift shift = shiftRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Shift tidak ditemukan: " + id));
        if (shift.getStatus() != Shift.Status.AKTIF) {
            throw new RuntimeException("Shift sudah tidak aktif");
        }
        shift.setStatus(Shift.Status.TIDAK_AKTIF);
        return shiftRepo.save(shift);
    }

    public void deleteShift(Long id) {
        Shift shift = shiftRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Shift tidak ditemukan: " + id));
        if (shift.getStatus() == Shift.Status.AKTIF) {
            throw new RuntimeException("Tidak bisa hapus shift aktif");
        }
        shiftRepo.delete(shift);
    }

    private void validateShift(Shift shift) {
        if (shift.getJamMulai() == null || shift.getJamSelesai() == null) {
            throw new RuntimeException("Jam mulai dan selesai wajib diisi");
        }
        if (shift.getJamMulai().equals(shift.getJamSelesai())) {
            throw new RuntimeException("Jam mulai dan selesai tidak boleh sama");
        }
        if (shift.getJamMulai().toLocalTime().isAfter(shift.getJamSelesai().toLocalTime())) {
            throw new RuntimeException("Jam mulai harus sebelum jam selesai");
        }
    }
}