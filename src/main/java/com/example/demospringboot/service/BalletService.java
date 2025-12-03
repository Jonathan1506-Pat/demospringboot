package com.example.demospringboot.service;

import com.example.demospringboot.entity.Ballet;
import com.example.demospringboot.repository.BalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class BalletService {

    @Autowired
    private BalletRepository balletRepository;

    public List<Ballet> findAll() {
        return balletRepository.findAll();
    }

    public Ballet save(Ballet ballet) {
        return balletRepository.save(ballet);
    }

    public Ballet findById(Integer id) {
        return balletRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        balletRepository.deleteById(id);
    }
}
