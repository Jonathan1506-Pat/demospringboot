package com.example.demospringboot.service;

import com.example.demospringboot.entity.Renang;
import com.example.demospringboot.repository.RenangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RenangService {

    @Autowired
    private RenangRepository renangRepository;

    public List<Renang> getAllRenang() {
        return renangRepository.findAll();
    }

    public Renang getRenangById(Integer id) {
        return renangRepository.findById(id).orElse(null);
    }

    public void addRenang(Renang renang) {
        renangRepository.save(renang);
    }

    public void updateRenang(Integer id, Renang renang) {
        renang.setIdOlahraga(id); // PK dari superclass Olahraga
        renangRepository.save(renang);
    }

    public void deleteRenang(Integer id) {
        renangRepository.deleteById(id);
    }
}
