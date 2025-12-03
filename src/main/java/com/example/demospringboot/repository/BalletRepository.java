package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Ballet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BalletRepository extends JpaRepository<Ballet, Integer> {
    
}
