package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Siswa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SiswaRepository extends JpaRepository<Siswa, Integer> {
    Siswa findByKode(String kode); 
    Siswa findByIdAndPassword(Integer id, String password);

}
