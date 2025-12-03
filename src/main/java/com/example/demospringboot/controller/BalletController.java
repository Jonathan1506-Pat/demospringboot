package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Ballet;
import com.example.demospringboot.service.BalletService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/ballet")
public class BalletController {

    private final BalletService balletService;

    public BalletController(BalletService balletService) {
        this.balletService = balletService;
    }

    // --- HALAMAN LIST ---
    @GetMapping({"", "/"})
    public String list(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        model.addAttribute("balletList", balletService.findAll());
        model.addAttribute("balletInfo", new Ballet()); 
        model.addAttribute("logPengajar", request.getSession().getAttribute("Siswa"));
        
        return "ballet"; // Tanpa .html
    }

    // --- SAAT TOMBOL EDIT DI TABEL DIKLIK ---
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        Ballet ballet = balletService.findById(id);
        
        model.addAttribute("balletInfo", ballet);
        model.addAttribute("balletList", balletService.findAll());
        model.addAttribute("logPengajar", request.getSession().getAttribute("Siswa"));
        
        return "ballet"; // Tanpa .html
    }

    // --- TOMBOL ADD (Name="add") ---
    @PostMapping(value = { "/submit/", "/submit/{id}" }, params = "add")
    public String add(@ModelAttribute Ballet ballet, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        balletService.save(ballet);
        return "redirect:/ballet";
    }

    // --- TOMBOL EDIT (Name="edit") ---
    @PostMapping(value = "/submit/{id}", params = "edit")
    public String update(@PathVariable Integer id, @ModelAttribute Ballet ballet, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        ballet.setId(id); // Pastikan ID tersetting
        balletService.save(ballet);
        return "redirect:/ballet";
    }

    // --- TOMBOL DELETE (Name="delete") ---
    @PostMapping(value = "/submit/{id}", params = "delete")
    public String delete(@PathVariable Integer id, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        balletService.delete(id);
        return "redirect:/ballet";
    }
}