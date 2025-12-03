package com.example.demospringboot.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demospringboot.entity.Siswa;
import com.example.demospringboot.repository.SiswaRepository;

@Service
public class SiswaService {

    @Autowired
    private SiswaRepository siswaRepository;

    // Ambil semua siswa
    public List<Siswa> getAllSiswa() {
        return siswaRepository.findAll();
    }

    // Ambil siswa by id (PK, Integer)
    public Siswa getSiswaById(Integer id) {
        return siswaRepository.findById(id).orElse(null);
    }

    // Ambil siswa by kode (untuk login)
    public Siswa findSiswa(String kode) {
        return siswaRepository.findByKode(kode); // asalkan field kode ada di entity
    }

    // Tambah siswa baru
    public void addSiswa(Siswa siswa) {
        siswaRepository.save(siswa);
    }

    // Update siswa berdasarkan id (Integer)
    public void updateSiswa(Integer id, Siswa siswa) {
        siswa.setId(id); // GUNAKAN setId() dari parent (Person), bukan setIdSiswa()
        siswaRepository.save(siswa);
    }

    // Hapus siswa berdasarkan id (Integer)
    public void deleteSiswa(Integer id) {
        siswaRepository.deleteById(id);
    }

    public Siswa findSiswaByIdAndPassword(Integer id, String password) {
        return siswaRepository.findByIdAndPassword(id, password);
    }

}
