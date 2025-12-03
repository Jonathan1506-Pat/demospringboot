package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Seni;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeniRepository extends JpaRepository<Seni, Integer> {

}
