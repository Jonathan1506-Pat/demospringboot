package com.example.demospringboot.service;

import com.example.demospringboot.entity.Pengajar;
import com.example.demospringboot.repository.PengajarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PengajarService {

    @Autowired
    private PengajarRepository pengajarRepository;

    public List<Pengajar> getAllPengajar() {
        return pengajarRepository.findAll();
    }

    // Penting! PK harus String
    public Pengajar getPengajarById(Integer kode) {
        return pengajarRepository.findById(kode).orElse(null);
    }

    public void addPengajar(Pengajar pengajar) {
        pengajarRepository.save(pengajar);
    }

    public void updatePengajar(String kode, Pengajar pengajar) {
        pengajar.setKode(kode);
        pengajarRepository.save(pengajar);
    }

    public void deletePengajar(Integer kode) {
        pengajarRepository.deleteById(kode);
    }
}
