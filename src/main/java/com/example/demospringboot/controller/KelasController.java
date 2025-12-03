package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Kelas;
import com.example.demospringboot.repository.KelasRepository;
import jakarta.servlet.http.HttpServletRequest; // Tambahan import
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
@RequestMapping("/kelas") // Prefix URL
public class KelasController {

    @Autowired
    private KelasRepository repo;

    // 1. HALAMAN UTAMA
    @GetMapping
    public String kelasPage(Model model, HttpServletRequest request) {
        // Cek Login
        if (request.getSession().getAttribute("Pengajar") == null && 
            request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }

        model.addAttribute("kelasList", repo.findAll());
        model.addAttribute("kelasInfo", new Kelas());
        
        // Info User Login
        model.addAttribute("logPengajar", request.getSession().getAttribute("Pengajar"));
        model.addAttribute("logSiswa", request.getSession().getAttribute("Siswa"));
        
        return "kelas.html";
    }

    // 2. FORM EDIT (Saat tombol Edit ditekan)
    @GetMapping("/{id}")
    public String editForm(@PathVariable String id, Model model, HttpServletRequest request) {
        // Cek Login
        if (request.getSession().getAttribute("Pengajar") == null && 
            request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }

        model.addAttribute("kelasList", repo.findAll());
        // Ambil data berdasarkan ID, jika tidak ada buat baru
        model.addAttribute("kelasInfo", repo.findById(id).orElse(new Kelas()));
        
        model.addAttribute("logPengajar", request.getSession().getAttribute("Pengajar"));
        model.addAttribute("logSiswa", request.getSession().getAttribute("Siswa"));

        return "kelas.html";
    }

    // 3. SUBMIT (ADD / EDIT / DELETE)
    @PostMapping("/submit")
    public String submit(
            @ModelAttribute("kelasInfo") Kelas kelas,
            @RequestParam(required = false) String add,
            @RequestParam(required = false) String edit,
            @RequestParam(required = false) String delete,
            HttpServletRequest request
    ) {
        // Cek Login (Security)
        if (request.getSession().getAttribute("Pengajar") == null) {
             // Opsional: return "redirect:/login"; 
        }

        if (add != null) {
            // Generate PK Otomatis jika kosong (Insert Baru)
            if (kelas.getKodeKursus() == null || kelas.getKodeKursus().isEmpty()) {
                kelas.setKodeKursus("KLS-" + UUID.randomUUID().toString().substring(0, 6));
            }
            repo.save(kelas); 

        } else if (edit != null) {
            // Update Data (ID sudah ada dari hidden input)
            repo.save(kelas); 

        } else if (delete != null) {
            // Delete Data
            repo.deleteById(kelas.getKodeKursus());
        }

        return "redirect:/kelas";
    }
}