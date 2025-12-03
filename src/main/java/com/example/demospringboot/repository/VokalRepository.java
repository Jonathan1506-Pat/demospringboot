package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Vokal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VokalRepository extends JpaRepository<Vokal, Integer> {
    
}
