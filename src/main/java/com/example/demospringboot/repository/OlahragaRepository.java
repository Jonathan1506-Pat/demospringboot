package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Olahraga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OlahragaRepository extends JpaRepository<Olahraga, Integer> {
   
}
