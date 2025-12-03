package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("Renang")
public class Renang extends Olahraga {
    private Integer kedalamanKolom;
    private String gaya;
    private String kodeRenang;

    public Renang() {}

    public Renang(Integer kedalamanKolom, String gaya, String kodeRenang) {
        this.kedalamanKolom = kedalamanKolom;
        this.gaya = gaya;
        this.kodeRenang = kodeRenang;
    }

    public Integer getKedalamanKolom() {
        return kedalamanKolom;
    }

    public void setKedalamanKolom(Integer kedalamanKolom) {
        this.kedalamanKolom = kedalamanKolom;
    }

    public String getGaya() {
        return gaya;
    }

    public void setGaya(String gaya) {
        this.gaya = gaya;
    }

    public String getKodeRenang() {
        return kodeRenang;
    }

    public void setKodeRenang(String kodeRenang) {
        this.kodeRenang = kodeRenang;
    }
}
