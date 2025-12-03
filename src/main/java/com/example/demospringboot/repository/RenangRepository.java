package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Renang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RenangRepository extends JpaRepository<Renang, Integer> {

}
