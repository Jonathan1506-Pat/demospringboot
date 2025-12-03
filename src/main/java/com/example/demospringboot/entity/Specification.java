package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Specification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPengajar;

    private String idKelas;

    public Specification() {
    }

    public Specification(Integer idPengajar, String idKelas) {
        this.idPengajar = idPengajar;
        this.idKelas = idKelas;
    }

    public Integer getIdPengajar() {
        return idPengajar;
    }

    public void setIdPengajar(Integer idPengajar) {
        this.idPengajar = idPengajar;
    }

    public String getIdKelas() {
        return idKelas;
    }

    public void setIdKelas(String idKelas) {
        this.idKelas = idKelas;
    }
}
