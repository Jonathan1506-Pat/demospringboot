package com.example.demospringboot.service;

import com.example.demospringboot.entity.Taekwondo;
import com.example.demospringboot.repository.TaekwondoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaekwondoService {

    @Autowired
    private TaekwondoRepository taekwondoRepository;

    public List<Taekwondo> findAll() {
        return taekwondoRepository.findAll();
    }

    public Taekwondo findById(Integer id) {
        return taekwondoRepository.findById(id).orElse(null);
    }

    public void save(Taekwondo taekwondo) {
        taekwondoRepository.save(taekwondo);
    }

    public void update(Integer id, Taekwondo newData) {
        Taekwondo existing = taekwondoRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setSabuk(newData.getSabuk());
            existing.setKodeTaekwondo(newData.getKodeTaekwondo());
            // Tambahkan update field lain jika punya (dari Olahraga/parent)
            taekwondoRepository.save(existing);
        }
    }

    public void delete(Integer id) {
        taekwondoRepository.deleteById(id);
    }


public void deleteById(Integer id) {
    taekwondoRepository.deleteById(id);
}
}
