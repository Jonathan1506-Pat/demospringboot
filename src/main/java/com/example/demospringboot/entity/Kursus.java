package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.DiscriminatorColumn;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "kategori")
public abstract class Kursus {
    @Id
    private String kodeKursus; // Unik, manual, wajib diisi tiap record!

    private Integer biaya;
    private String level;
    private Integer durasi;

    public Kursus() {}

    public Kursus(String kodeKursus, Integer biaya, String level, Integer durasi) {
        this.kodeKursus = kodeKursus;
        this.biaya = biaya;
        this.level = level;
        this.durasi = durasi;
    }

    public String getKodeKursus() { return kodeKursus; }
    public void setKodeKursus(String kodeKursus) { this.kodeKursus = kodeKursus; }

    public Integer getBiaya() { return biaya; }
    public void setBiaya(Integer biaya) { this.biaya = biaya; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public Integer getDurasi() { return durasi; }
    public void setDurasi(Integer durasi) { this.durasi = durasi; }
}
