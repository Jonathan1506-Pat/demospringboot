package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("Cabang")
public class Cabang extends Siswa {
    private Boolean ujianKenaikan;

    public Cabang() {
    }

    public Cabang(Boolean ujianKenaikan) {
        this.ujianKenaikan = ujianKenaikan;
    }

    public Boolean getUjianKenaikan() {
        return ujianKenaikan;
    }

    public void setUjianKenaikan(Boolean ujianKenaikan) {
        this.ujianKenaikan = ujianKenaikan;
    }
}
