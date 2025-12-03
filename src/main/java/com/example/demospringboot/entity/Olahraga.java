package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("Olahraga")
public class Olahraga extends Cabang {
    private Integer idOlahraga;
    private String lokasiLapangan;
    private String fasilitas;
    private Integer kapasitasLapangan;

    public Olahraga() {
    }

    public Olahraga(Integer idOlahraga, String lokasiLapangan, String fasilitas, Integer kapasitasLapangan) {
        this.idOlahraga = idOlahraga;
        this.lokasiLapangan = lokasiLapangan;
        this.fasilitas = fasilitas;
        this.kapasitasLapangan = kapasitasLapangan;
    }

    public Integer getIdOlahraga() {
        return idOlahraga;
    }

    public void setIdOlahraga(Integer idOlahraga) {
        this.idOlahraga = idOlahraga;
    }

    public String getLokasiLapangan() {
        return lokasiLapangan;
    }

    public void setLokasiLapangan(String lokasiLapangan) {
        this.lokasiLapangan = lokasiLapangan;
    }

    public String getFasilitas() {
        return fasilitas;
    }

    public void setFasilitas(String fasilitas) {
        this.fasilitas = fasilitas;
    }

    public Integer getKapasitasLapangan() {
        return kapasitasLapangan;
    }

    public void setKapasitasLapangan(Integer kapasitasLapangan) {
        this.kapasitasLapangan = kapasitasLapangan;
    }
}
