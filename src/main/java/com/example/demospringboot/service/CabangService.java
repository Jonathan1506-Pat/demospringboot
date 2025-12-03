package com.example.demospringboot.service;

import com.example.demospringboot.entity.Cabang;
import com.example.demospringboot.repository.CabangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CabangService {

    @Autowired
    private CabangRepository cabangRepository;

    public List<Cabang> getAllCabang() {
        return cabangRepository.findAll();
    }

    public Cabang getCabangById(Integer id) {
        return cabangRepository.findById(id).orElse(null);
    }

    public void addCabang(Cabang cabang) {
        cabangRepository.save(cabang);
    }

    public void updateCabang(Integer id, Cabang newData) {
        Cabang existing = cabangRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setUjianKenaikan(newData.getUjianKenaikan());
            cabangRepository.save(existing);
        }
    }

    public void deleteCabang(Integer id) {
        cabangRepository.deleteById(id);
    }
}
