package com.example.demospringboot.service;

import com.example.demospringboot.entity.Seni;
import com.example.demospringboot.repository.SeniRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SeniService {

    @Autowired
    private SeniRepository seniRepository;

    public List<Seni> getAllSeni() {
        return seniRepository.findAll();
    }

    public Seni getSeniById(Integer id) {
        return seniRepository.findById(id).orElse(null);
    }

    public void addSeni(Seni seni) {
        seniRepository.save(seni);
    }

    public void updateSeni(Integer id, Seni newData) {
        Seni existing = seniRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setNoRuangLatihan(newData.getNoRuangLatihan());
            seniRepository.save(existing);
        }
    }

    public void deleteSeni(Integer id) {
        seniRepository.deleteById(id);
    }
}
