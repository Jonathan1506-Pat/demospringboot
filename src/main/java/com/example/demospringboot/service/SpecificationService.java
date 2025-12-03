package com.example.demospringboot.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demospringboot.entity.Specification;
import com.example.demospringboot.repository.SpecificationRepository;

@Service
public class SpecificationService {

    @Autowired
    private SpecificationRepository specificationRepository;

    public List<Specification> getAllSpecification() {
        return specificationRepository.findAll();
    }

    public Specification getSpecificationById(Integer idPengajar) {
        return specificationRepository.findById(idPengajar).orElse(null);
    }
}
