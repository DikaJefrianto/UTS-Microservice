package com.dika.nasabah.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.dika.nasabah.model.Nasabah;
import com.dika.nasabah.repository.NasabahRepository;

@Service
public class NasabahService {

    private final NasabahRepository nasabahRepository;

    public NasabahService(NasabahRepository nasabahRepository) {
        this.nasabahRepository = nasabahRepository;
    }

    public List<Nasabah> getAllNasabah() {
        return nasabahRepository.findAll();
    }

    public Optional<Nasabah> getNasabahById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return nasabahRepository.findById(id);
    }

    public void deleteNasabah(Long id) {
        if (id != null && nasabahRepository.existsById(id)) {
            nasabahRepository.deleteById(id);
        }
    }

    public Optional<Nasabah> updateNasabah(Long id, Nasabah nasabah) {
        if (id == null || nasabah == null) {
            return Optional.empty();
        }

        Optional<Nasabah> existingNasabah = nasabahRepository.findById(id);
        if (existingNasabah.isPresent()) {
            Nasabah updatedNasabah = existingNasabah.get();
            updatedNasabah.setNasabah(nasabah.getNasabah());
            updatedNasabah.setJumlahpinjaman(nasabah.getJumlahpinjaman());
            updatedNasabah.setLamapinjaman(nasabah.getLamapinjaman());

            // Calculate and set derived fields
            updatedNasabah.setBunga(updatedNasabah.getBunga());
            updatedNasabah.setAngsuranperbulan(updatedNasabah.getAngsuranperbulan());
            updatedNasabah.setTotalpinjaman(updatedNasabah.getTotalpinjaman());

            nasabahRepository.save(updatedNasabah);
            return Optional.of(updatedNasabah);
        }

        return Optional.empty();
    }

    public Nasabah createNasabah(Nasabah nasabah) {
        if (nasabah == null) {
            throw new IllegalArgumentException("Nasabah tidak boleh null");
        }

        // Calculate and set derived fields
        nasabah.setAngsuranperbulan(nasabah.getAngsuranperbulan());
        nasabah.setTotalpinjaman(nasabah.getTotalpinjaman());

        return nasabahRepository.save(nasabah);
    }
}
