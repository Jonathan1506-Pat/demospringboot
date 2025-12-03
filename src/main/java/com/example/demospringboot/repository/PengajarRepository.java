package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Pengajar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PengajarRepository extends JpaRepository<Pengajar, Integer> {
}
