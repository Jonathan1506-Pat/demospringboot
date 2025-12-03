package com.example.demospringboot.service;

import com.example.demospringboot.entity.Vokal;
import com.example.demospringboot.repository.VokalRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class VokalService {

    @Autowired
    private VokalRepository vokalRepository;

    public List<Vokal> findAll() {
        return vokalRepository.findAll();
    }

    public Vokal save(Vokal vokal) {
        return vokalRepository.save(vokal);
    }

    public Vokal findById(Integer id) {
        return vokalRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        vokalRepository.deleteById(id);
    }
}
