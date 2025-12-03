package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Vokal;
import com.example.demospringboot.service.VokalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/vokal")
public class VokalController {

    private final VokalService vokalService;

    public VokalController(VokalService vokalService) {
        this.vokalService = vokalService;
    }

    // --- HALAMAN LIST ---
    @GetMapping({"", "/"})
    public String list(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
      
        model.addAttribute("vokalList", vokalService.findAll());
        model.addAttribute("vokalInfo", new Vokal()); 
        
        model.addAttribute("logPengajar", request.getSession().getAttribute("Siswa"));
        
        return "vokal"; // Tanpa .html
    }

    // --- TOMBOL EDIT (Di Tabel) ---
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        Vokal vokal = vokalService.findById(id);
        
        model.addAttribute("vokalInfo", vokal);
        model.addAttribute("vokalList", vokalService.findAll());
        model.addAttribute("logPengajar", request.getSession().getAttribute("Siswa"));
        
        return "vokal"; // Tanpa .html
    }

    // --- TOMBOL ADD (Name="add") ---
    @PostMapping(value = { "/submit/", "/submit/{id}" }, params = "add")
    public String add(@ModelAttribute Vokal vokal, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        vokalService.save(vokal);
        return "redirect:/vokal";
    }

    // --- TOMBOL EDIT (Name="edit") ---
    @PostMapping(value = "/submit/{id}", params = "edit")
    public String update(@PathVariable Integer id, @ModelAttribute Vokal vokal, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        vokal.setId(id); 
        vokalService.save(vokal);
        return "redirect:/vokal";
    }

    // --- TOMBOL DELETE (Name="delete") ---
    @PostMapping(value = "/submit/{id}", params = "delete")
    public String delete(@PathVariable Integer id, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        vokalService.delete(id);
        return "redirect:/vokal";
    }
}