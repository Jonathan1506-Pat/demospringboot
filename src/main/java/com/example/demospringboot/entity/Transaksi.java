package com.example.demospringboot.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("Transaksi")
public class Transaksi extends Siswa {
    private LocalDate tanggalBayar;
    private Integer jumlahBayar;
    private String prosesBayar;
    private Boolean cetakStruk;

    public Transaksi() {
    }

    public Transaksi(String namaSiswa, Integer idCabangKursus, Specification objSpecification,
            String password, LocalDate tanggalBayar, Integer jumlahBayar, String prosesBayar, Boolean cetakStruk) {
        super(namaSiswa, idCabangKursus, objSpecification, password); // Panggil constructor Siswa
        this.tanggalBayar = tanggalBayar;
        this.jumlahBayar = jumlahBayar;
        this.prosesBayar = prosesBayar;
        this.cetakStruk = cetakStruk;
    }

    public LocalDate getTanggalBayar() {
        return tanggalBayar;
    }

    public void setTanggalBayar(LocalDate tanggalBayar) {
        this.tanggalBayar = tanggalBayar;
    }

    public Integer getJumlahBayar() {
        return jumlahBayar;
    }

    public void setJumlahBayar(Integer jumlahBayar) {
        this.jumlahBayar = jumlahBayar;
    }

    public String getProsesBayar() {
        return prosesBayar;
    }

    public void setProsesBayar(String prosesBayar) {
        this.prosesBayar = prosesBayar;
    }

    public Boolean getCetakStruk() {
        return cetakStruk;
    }

    public void setCetakStruk(Boolean cetakStruk) {
        this.cetakStruk = cetakStruk;
    }
}
