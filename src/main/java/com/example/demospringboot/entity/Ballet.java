package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("Ballet")
public class Ballet extends Seni {
    private String sepatuBallet;
    private String kostum;
    private String kodeBallet;

    public Ballet() {
    }

    public Ballet(String sepatuBallet, String kostum, String kodeBallet) {
        this.sepatuBallet = sepatuBallet;
        this.kostum = kostum;
        this.kodeBallet = kodeBallet;
    }

    public String getSepatuBallet() {
        return sepatuBallet;
    }

    public void setSepatuBallet(String sepatuBallet) {
        this.sepatuBallet = sepatuBallet;
    }

    public String getKostum() {
        return kostum;
    }

    public void setKostum(String kostum) {
        this.kostum = kostum;
    }

    public String getKodeBallet() {
        return kodeBallet;
    }

    public void setKodeBallet(String kodeBallet) {
        this.kodeBallet = kodeBallet;
    }
}
