package com.example.demospringboot.service;

import com.example.demospringboot.entity.Olahraga;
import com.example.demospringboot.repository.OlahragaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OlahragaService {

    @Autowired
    private OlahragaRepository olahragaRepository;

    public List<Olahraga> getAllOlahraga() {
        return olahragaRepository.findAll();
    }

    public Olahraga getOlahragaById(Integer id) {
        return olahragaRepository.findById(id).orElse(null);
    }

    public void addOlahraga(Olahraga olahraga) {
        olahragaRepository.save(olahraga);
    }

    public void updateOlahraga(Integer id, Olahraga newData) {
        Olahraga existing = olahragaRepository.findById(id).orElse(null);
        if (existing != null) {
            // Update semua field yang memang ada di Olahraga sesuai entity
            existing.setLokasiLapangan(newData.getLokasiLapangan());
            existing.setFasilitas(newData.getFasilitas());
            existing.setKapasitasLapangan(newData.getKapasitasLapangan());
            olahragaRepository.save(existing);
        }
    }

    public void deleteOlahraga(Integer id) {
        olahragaRepository.deleteById(id);
    }
}
