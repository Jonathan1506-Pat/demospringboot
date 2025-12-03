package com.example.demospringboot.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Pengajar")
public class Pengajar extends Person {

    private String namaPengajar;
    private String kontakPengajar; // ubah jadi String

    public Pengajar() {
        super();
    }

    public Pengajar(String kode, String name, String noHP, String namaPengajar, String kontakPengajar) {
        super(kode, name, noHP);
        this.namaPengajar = namaPengajar;
        this.kontakPengajar = kontakPengajar;
    }

    public String getNamaPengajar() {
        return namaPengajar;
    }

    public void setNamaPengajar(String namaPengajar) {
        this.namaPengajar = namaPengajar;
    }

    public String getKontakPengajar() {
        return kontakPengajar;
    }

    public void setKontakPengajar(String kontakPengajar) {
        this.kontakPengajar = kontakPengajar;
    }
}
