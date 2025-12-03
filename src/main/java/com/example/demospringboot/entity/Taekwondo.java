package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("Taekwondo")
public class Taekwondo extends Olahraga {
    private String sabuk;
    private String kodeTaekwondo;

    public Taekwondo() {
    }

    public Taekwondo(String sabuk, String kodeTaekwondo) {
        this.sabuk = sabuk;
        this.kodeTaekwondo = kodeTaekwondo;
    }

    public String getSabuk() {
        return sabuk;
    }

    public void setSabuk(String sabuk) {
        this.sabuk = sabuk;
    }

    public String getKodeTaekwondo() {
        return kodeTaekwondo;
    }

    public void setKodeTaekwondo(String kodeTaekwondo) {
        this.kodeTaekwondo = kodeTaekwondo;
    }
}
