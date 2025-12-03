package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Cabang;
import com.example.demospringboot.service.CabangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cabang")
public class CabangController {

    @Autowired
    private CabangService cabangService;

    @GetMapping
    public String listCabang(Model model) {
        model.addAttribute("listCabang", cabangService.getAllCabang());
        return "cabang/list-cabang";   
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("cabang", new Cabang());
        return "cabang/add-cabang";
    }

    @PostMapping("/save")
    public String saveCabang(@ModelAttribute Cabang cabang) {
        cabangService.addCabang(cabang);
        return "redirect:/cabang";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Cabang cabang = cabangService.getCabangById(id);
        model.addAttribute("cabang", cabang);
        return "cabang/edit-cabang";
    }

    @PostMapping("/update/{id}")
    public String updateCabang(@PathVariable Integer id,
                               @ModelAttribute Cabang cabang) {
        cabangService.updateCabang(id, cabang);
        return "redirect:/cabang";
    }

    @GetMapping("/delete/{id}")
    public String deleteCabang(@PathVariable Integer id) {
        cabangService.deleteCabang(id);
        return "redirect:/cabang";
    }
}
