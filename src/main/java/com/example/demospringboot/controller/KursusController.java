package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Kursus;
import com.example.demospringboot.entity.Kelas;
import com.example.demospringboot.service.KursusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class KursusController {

    @Autowired
    private KursusService kursusService;

    // --- HALAMAN LIST KURSUS ---
    @GetMapping("/kursus")
    public String kursusPage(Model model) {
        List<Kursus> kursusList = kursusService.getAllKursus();
       
        model.addAttribute("kursusInfo", new Kelas());
        model.addAttribute("kursusList", kursusList);
        return "kursus.html";
    }

    // --- GET KURSUS UNTUK EDIT ---
    @GetMapping("/kursus/{id}")
    public String getKursusById(@PathVariable String id, Model model) {
        Kursus kursusRec = kursusService.getKursusById(id);
        List<Kursus> kursusList = kursusService.getAllKursus();
        model.addAttribute("kursusInfo", kursusRec);
        model.addAttribute("kursusList", kursusList);
        return "kursus.html";
    }
    @PostMapping("/kursus/submit")
    public String addKursus(@ModelAttribute("kursusInfo") Kelas kursusInfo) {
        kursusService.addKursus(kursusInfo);
        return "redirect:/kursus";
    }

    // --- EDIT KURSUS
    @PostMapping("/kursus/edit/{id}")
    public String editKursus(@PathVariable String id, @ModelAttribute("kursusInfo") Kelas kursusInfo) {
        kursusService.updateKursus(id, kursusInfo);
        return "redirect:/kursus";
    }

    // --- HAPUS KURSUS
    @PostMapping("/kursus/delete/{id}")
    public String deleteKursus(@PathVariable String id) {
        kursusService.deleteKursus(id);
        return "redirect:/kursus";
    }
}
