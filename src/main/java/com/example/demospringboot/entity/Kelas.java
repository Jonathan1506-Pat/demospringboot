package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("Kelas")
public class Kelas extends Kursus {
    private Integer kapasitas;

    public Kelas() {
    }

    // Constructor lengkap, harus mengisi kodeKursus biar PK parent tidak null!
    public Kelas(String kodeKursus, Integer kapasitas, Integer biaya, String level, Integer durasi) {
        super(kodeKursus, biaya, level, durasi);
        this.kapasitas = kapasitas;
    }

    public Integer getKapasitas() {
        return kapasitas;
    }

    public void setKapasitas(Integer kapasitas) {
        this.kapasitas = kapasitas;
    }
}
