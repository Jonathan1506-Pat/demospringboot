package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Siswa;
import com.example.demospringboot.entity.Transaksi;
import com.example.demospringboot.service.TransaksiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

@Controller
@RequestMapping("/transaksi")
public class TransaksiController {

    @Autowired
    private TransaksiService transaksiService;

    // --- LIST & FORM ---
    @GetMapping
    public String listTransaksi(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
             return "redirect:/login";
        }

        Siswa siswaLogin = (Siswa) request.getSession().getAttribute("Siswa");

        List<Transaksi> transaksiList = transaksiService.getAllTransaksi();
        model.addAttribute("transaksiList", transaksiList);
        model.addAttribute("transaksiInfo", new Transaksi());
        model.addAttribute("logSiswa", siswaLogin);
        
        return "transaksi.html"; 
    }

    @GetMapping("/{id}")
    public String getTransaksi(@PathVariable Integer id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
             return "redirect:/login";
        }
        
        Siswa siswaLogin = (Siswa) request.getSession().getAttribute("Siswa");
        Transaksi trx = transaksiService.getTransaksiById(id);
        
        model.addAttribute("transaksiInfo", trx);
        model.addAttribute("transaksiList", transaksiService.getAllTransaksi());
        model.addAttribute("logSiswa", siswaLogin);
        
        return "transaksi.html";
    }

    // --- ACTION: ADD ---
    @PostMapping(value = { "/submit", "/submit/" }, params = "add")
    public String saveTransaksi(@ModelAttribute Transaksi transaksi, HttpServletRequest request) {
        
        Siswa siswaLogin = (Siswa) request.getSession().getAttribute("Siswa");
        if (siswaLogin == null) return "redirect:/login";

        // LOGIKA BARU (Warisan):
        // Karena Transaksi ADALAH Siswa, kita copy data identitas Siswa ke Transaksi
        transaksi.setName(siswaLogin.getName());
        transaksi.setEmail(siswaLogin.getEmail());
        transaksi.setNoHP(siswaLogin.getNoHP());
        transaksi.setAlamat(siswaLogin.getAlamat());
        // Password & Kode disamakan atau digenerate baru (tergantung validasi db)
        transaksi.setKode("TRX-" + System.currentTimeMillis()); 
        transaksi.setPassword(siswaLogin.getPassword());

        transaksiService.saveTransaksi(transaksi);
        return "redirect:/transaksi";
    }

    // --- ACTION: EDIT ---
    @PostMapping(value = "/submit/{id}", params = "edit")
    public String updateTransaksi(@PathVariable Integer id, @ModelAttribute Transaksi transaksi, HttpServletRequest request) {
        
        Siswa siswaLogin = (Siswa) request.getSession().getAttribute("Siswa");
        if (siswaLogin == null) return "redirect:/login";

        transaksi.setId(id);
        
        // Copy identitas lagi agar tidak null saat update
        transaksi.setName(siswaLogin.getName());
        transaksi.setEmail(siswaLogin.getEmail());
        transaksi.setKode("TRX-" + id); // Atau pertahankan kode lama
        
        transaksiService.saveTransaksi(transaksi); 
        return "redirect:/transaksi";
    }

    // --- ACTION: DELETE ---
    @PostMapping(value = "/submit/{id}", params = "delete")
    public String deleteTransaksi(@PathVariable Integer id, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        transaksiService.deleteTransaksi(id);
        return "redirect:/transaksi";
    }
}