package com.example.demospringboot.service;

import com.example.demospringboot.entity.Kelas;
import com.example.demospringboot.repository.KelasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KelasService {

    @Autowired
    private KelasRepository kelasRepository;

    public List<Kelas> getAllKelas() {
        return kelasRepository.findAll();
    }

    public Kelas getKelasById(String idKursus) {
        return kelasRepository.findById(idKursus).orElse(null);
    }

    public void addKelas(Kelas kelas) {
        kelasRepository.save(kelas);
    }

    public void updateKelas(String idKursus, Kelas kelasBaru) {
        Kelas kelas = kelasRepository.findById(idKursus).orElse(null);
        if (kelas != null) {
            kelas.setKapasitas(kelasBaru.getKapasitas());
            kelas.setBiaya(kelasBaru.getBiaya());
            kelas.setLevel(kelasBaru.getLevel());
            kelas.setDurasi(kelasBaru.getDurasi());
            kelasRepository.save(kelas);
        }
    }

    public void deleteKelas(String idKursus) {
        kelasRepository.deleteById(idKursus);
    }
}
