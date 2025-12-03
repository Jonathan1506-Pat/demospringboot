package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Taekwondo;
import com.example.demospringboot.service.TaekwondoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/taekwondo")
public class TaekwondoController {

    private final TaekwondoService taekwondoService;

    public TaekwondoController(TaekwondoService taekwondoService) {
        this.taekwondoService = taekwondoService;
    }

    // --- HALAMAN LIST ---
    @GetMapping({"", "/"})
    public String list(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        model.addAttribute("taekwondoList", taekwondoService.findAll());
        model.addAttribute("taekwondoInfo", new Taekwondo()); 
        model.addAttribute("logPengajar", request.getSession().getAttribute("Siswa"));
        
        return "taekwondo";
    }

   
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        Taekwondo tkd = taekwondoService.findById(id);
        
        model.addAttribute("taekwondoInfo", tkd);
        model.addAttribute("taekwondoList", taekwondoService.findAll());
        model.addAttribute("logPengajar", request.getSession().getAttribute("Siswa"));
        
        return "taekwondo"; // Tanpa .html
    }

    
    @PostMapping(value = { "/submit/", "/submit/{id}" }, params = "add")
    public String add(@ModelAttribute Taekwondo taekwondo, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        taekwondoService.save(taekwondo);
        return "redirect:/taekwondo";
    }

    // --- TOMBOL EDIT (name="edit") ---
    @PostMapping(value = "/submit/{id}", params = "edit")
    public String update(@PathVariable Integer id, @ModelAttribute Taekwondo taekwondo, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        taekwondo.setId(id); // Pastikan ID tersetting
        taekwondoService.save(taekwondo);
        return "redirect:/taekwondo";
    }

    // --- TOMBOL DELETE (name="delete") ---
    @PostMapping(value = "/submit/{id}", params = "delete")
    public String delete(@PathVariable Integer id, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }
        taekwondoService.deleteById(id);
        return "redirect:/taekwondo";
    }
}