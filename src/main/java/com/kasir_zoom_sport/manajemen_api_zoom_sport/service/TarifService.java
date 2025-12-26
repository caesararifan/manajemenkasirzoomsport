package com.kasir_zoom_sport.manajemen_api_zoom_sport.service;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.dto.TarifRequestDTO;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.model.Tarif;
import com.kasir_zoom_sport.manajemen_api_zoom_sport.repository.TarifRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarifService {

    @Autowired
    private TarifRepository tarifRepository;

    public List<Tarif> getAllTarif() {
        return tarifRepository.findAll();
    }

    public Optional<Tarif> getTarifById(Long id) {
        return tarifRepository.findById(id);
    }

    public Tarif createTarif(TarifRequestDTO dto) {
        Tarif tarif = new Tarif();
        tarif.setNamaTarif(dto.getNamaTarif());
        tarif.setHargaPerJam(dto.getHargaPerJam());
        tarif.setHargaPaket(dto.getHargaPaket());
        tarif.setMinimumWaktuMenit(dto.getMinimumWaktuMenit());
        tarif.setBerlakuDari(dto.getBerlakuDari());
        tarif.setBerlakuSampai(dto.getBerlakuSampai());
        return tarifRepository.save(tarif);
    }

    public Tarif updateTarif(Long id, TarifRequestDTO dto) {
        Tarif tarif = tarifRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarif tidak ditemukan"));
        tarif.setNamaTarif(dto.getNamaTarif());
        tarif.setHargaPerJam(dto.getHargaPerJam());
        tarif.setHargaPaket(dto.getHargaPaket());
        tarif.setMinimumWaktuMenit(dto.getMinimumWaktuMenit());
        tarif.setBerlakuDari(dto.getBerlakuDari());
        tarif.setBerlakuSampai(dto.getBerlakuSampai());
        return tarifRepository.save(tarif);
    }

    public void deleteTarif(Long id) {
        Tarif tarif = tarifRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarif tidak ditemukan"));
        tarifRepository.delete(tarif);
    }
}
