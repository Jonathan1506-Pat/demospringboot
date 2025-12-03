package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Cabang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CabangRepository extends JpaRepository<Cabang, Integer> {
}
