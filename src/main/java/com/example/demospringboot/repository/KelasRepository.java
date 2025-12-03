package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Kelas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KelasRepository extends JpaRepository<Kelas, String> { // <- String, bukan Long!
}
