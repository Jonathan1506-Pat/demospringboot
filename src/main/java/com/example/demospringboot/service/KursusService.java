package com.example.demospringboot.service;

import com.example.demospringboot.entity.Kursus;
import com.example.demospringboot.repository.KursusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KursusService {

    @Autowired
    private KursusRepository kursusRepository;

    // Mendapatkan semua kursus
    public List<Kursus> getAllKursus() {
        return kursusRepository.findAll();
    }

    // Mendapatkan kursus by ID
    public Kursus getKursusById(String id) { // PK tipe String!
        return kursusRepository.findById(id).orElse(null);
    }

    // Menambah kursus baru
    public void addKursus(Kursus kursus) {
        kursusRepository.save(kursus);
    }

    // Mengupdate kursus: update field yang memang ADA pada entity Kursus
    public void updateKursus(String id, Kursus newData) {
        Kursus existing = kursusRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setBiaya(newData.getBiaya());
            existing.setLevel(newData.getLevel());
            existing.setDurasi(newData.getDurasi());
            // PK tidak pernah diupdate (idKursus)
            kursusRepository.save(existing);
        }
    }

    // Menghapus kursus
    public void deleteKursus(String id) {
        kursusRepository.deleteById(id);
    }
}
