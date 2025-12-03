package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("Vokal")
public class Vokal extends Seni {
    private String jenisSuara;
    private String laguLatihan;
    private String kodeVokal;

    public Vokal() {}

    public Vokal(String jenisSuara, String laguLatihan, String kodeVokal) {
        this.jenisSuara = jenisSuara;
        this.laguLatihan = laguLatihan;
        this.kodeVokal = kodeVokal;
    }

    public String getJenisSuara() {
        return jenisSuara;
    }

    public void setJenisSuara(String jenisSuara) {
        this.jenisSuara = jenisSuara;
    }

    public String getLaguLatihan() {
        return laguLatihan;
    }

    public void setLaguLatihan(String laguLatihan) {
        this.laguLatihan = laguLatihan;
    }

    public String getKodeVokal() {
        return kodeVokal;
    }

    public void setKodeVokal(String kodeVokal) {
        this.kodeVokal = kodeVokal;
    }
}
