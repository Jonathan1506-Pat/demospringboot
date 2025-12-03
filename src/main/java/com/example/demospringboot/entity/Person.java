package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; // PK unik, autoincrement untuk semua turunan (Siswa, Pengajar, dst.)

    private String kode; // kode unik/manual jika dibutuhkan (misal NIS/user)
    private String name;
    private String noHP;
    private String email;
    private String alamat;

    public Person() {
    }

    public Person(String kode, String name, String noHP) {
        this.kode = kode;
        this.name = name;
        this.noHP = noHP;
    }

    public Person(String kode, String name, String noHP, String email, String alamat) {
        this.kode = kode;
        this.name = name;
        this.noHP = noHP;
        this.email = email;
        this.alamat = alamat;
    }

    // Getter & Setter PK (id)
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNoHP() {
        return noHP;
    }

    public void setNoHP(String noHP) {
        this.noHP = noHP;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
}
