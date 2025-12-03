package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("Seni")
public class Seni extends Cabang {
    private Integer idSeni;
    private Integer noRuangLatihan;

    public Seni() {
    }

    public Seni(Integer idSeni, Integer noRuangLatihan) {
        this.idSeni = idSeni;
        this.noRuangLatihan = noRuangLatihan;
    }

    public Integer getIdSeni() {
        return idSeni;
    }

    public void setIdSeni(Integer idSeni) {
        this.idSeni = idSeni;
    }

    public Integer getNoRuangLatihan() {
        return noRuangLatihan;
    }

    public void setNoRuangLatihan(Integer noRuangLatihan) {
        this.noRuangLatihan = noRuangLatihan;
    }
}
