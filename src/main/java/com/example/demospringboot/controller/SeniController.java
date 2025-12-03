package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Seni;
import com.example.demospringboot.service.SeniService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class SeniController {

    @Autowired
    private SeniService seniService;

    @GetMapping("/seni")
    public String seniPage(Model model) {
        List<Seni> seniList = seniService.getAllSeni();
        model.addAttribute("seniList", seniList);
        model.addAttribute("seniInfo", new Seni());
        return "seni.html";
    }

    @GetMapping("/seni/{id}")
    public String getSeniById(@PathVariable Integer id, Model model) {
        Seni seni = seniService.getSeniById(id);
        model.addAttribute("seniInfo", seni);
        model.addAttribute("seniList", seniService.getAllSeni());
        return "seni.html";
    }

    @PostMapping("/seni/submit")
    public String addSeni(@ModelAttribute Seni seniInfo) {
        seniService.addSeni(seniInfo);
        return "redirect:/seni";
    }

    @PostMapping("/seni/edit/{id}")
    public String editSeni(@PathVariable Integer id, @ModelAttribute Seni seniInfo) {
        seniService.updateSeni(id, seniInfo);
        return "redirect:/seni";
    }

    @PostMapping("/seni/delete/{id}")
    public String deleteSeni(@PathVariable Integer id) {
        seniService.deleteSeni(id);
        return "redirect:/seni";
    }
}
