package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Renang;
import com.example.demospringboot.service.RenangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

@Controller
public class RenangController {

    @Autowired
    private RenangService renangService;

    // --- HALAMAN UTAMA (LIST) ---
    @GetMapping("/renang")
    public String renangPage(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        List<Renang> renangList = renangService.getAllRenang();
        model.addAttribute("renangList", renangList);
        model.addAttribute("renangInfo", new Renang());
        model.addAttribute("logPengajar", request.getSession().getAttribute("Siswa")); 
        

        return "renang"; 
    }


    @GetMapping("/renang/{id}")
    public String renangGetRec(Model model, @PathVariable("id") Integer id, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        Renang renangRec = renangService.getRenangById(id);
        List<Renang> renangList = renangService.getAllRenang(); // Biar tabel tetap muncul
        model.addAttribute("renangList", renangList);
        model.addAttribute("renangInfo", renangRec); // Data masuk ke form
        model.addAttribute("logPengajar", request.getSession().getAttribute("Siswa"));
        
        // PASTIKAN INI JUGA: Cuma "renang"
        return "renang";
    }

    // --- PROSES ADD ---
    @PostMapping(value = { "/renang/submit/", "/renang/submit/{id}" }, params = "add")
    public String renangAdd(@ModelAttribute("renangInfo") Renang renangInfo, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        renangService.addRenang(renangInfo);
        return "redirect:/renang";
    }

    // --- PROSES EDIT ---
    @PostMapping(value = "/renang/submit/{id}", params = "edit")
    public String renangEdit(@ModelAttribute("renangInfo") Renang renangInfo,
            @PathVariable("id") Integer id,
            HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        renangService.updateRenang(id, renangInfo);
        return "redirect:/renang";
    }

    // --- PROSES DELETE ---
    @PostMapping(value = "/renang/submit/{id}", params = "delete")
    public String renangDelete(@PathVariable("id") Integer id, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        renangService.deleteRenang(id);
        return "redirect:/renang";
    }
}