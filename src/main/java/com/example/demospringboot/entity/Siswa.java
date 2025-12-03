package com.example.demospringboot.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

@Entity
@DiscriminatorValue("Siswa")
public class Siswa extends Person {

    @Size(min = 3, max = 100)
    private String namaSiswa;

    private Integer idCabangKursus;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "specification_id")
    private Specification objSpecification;

    @Size(min = 3)
    private String password;

    // Wajib untuk JPA
    public Siswa() {
    }

    // Constructor tanpa id, id diwariskan otomatis dari parent
    public Siswa(String namaSiswa, Integer idCabangKursus, Specification objSpecification, String password) {
        this.namaSiswa = namaSiswa;
        this.idCabangKursus = idCabangKursus;
        this.objSpecification = objSpecification;
        this.password = password;
    }

    public String getNamaSiswa() {
        return namaSiswa;
    }

    public void setNamaSiswa(String namaSiswa) {
        this.namaSiswa = namaSiswa;
    }

    public Integer getIdCabangKursus() {
        return idCabangKursus;
    }

    public void setIdCabangKursus(Integer idCabangKursus) {
        this.idCabangKursus = idCabangKursus;
    }

    public Specification getObjSpecification() {
        return objSpecification;
    }

    public void setObjSpecification(Specification objSpecification) {
        this.objSpecification = objSpecification;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    // Tidak perlu deklarasi id lagi di sini! Akses pakai getId(), setId() dari
    // parent.
}
