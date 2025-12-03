package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Taekwondo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaekwondoRepository extends JpaRepository<Taekwondo, Integer> {
    
}
