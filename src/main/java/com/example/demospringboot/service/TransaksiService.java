package com.example.demospringboot.service;

import com.example.demospringboot.entity.Transaksi;
import com.example.demospringboot.repository.TransaksiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransaksiService {

    @Autowired
    private TransaksiRepository transaksiRepository;

    public List<Transaksi> getAllTransaksi() {
        return transaksiRepository.findAll();
    }

    public Transaksi getTransaksiById(Integer id) {
        return transaksiRepository.findById(id).orElse(null);
    }

    public void saveTransaksi(Transaksi transaksi) {
        transaksiRepository.save(transaksi);
    }

    public void updateTransaksi(Integer id, Transaksi newData) {
        Transaksi existing = transaksiRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setTanggalBayar(newData.getTanggalBayar());
            existing.setJumlahBayar(newData.getJumlahBayar());
            existing.setProsesBayar(newData.getProsesBayar());
            existing.setCetakStruk(newData.getCetakStruk());
            transaksiRepository.save(existing);
        }
    }

    public void deleteTransaksi(Integer id) {
        transaksiRepository.deleteById(id);
    }
}
