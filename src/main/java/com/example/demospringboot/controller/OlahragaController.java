package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Olahraga;
import com.example.demospringboot.service.OlahragaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class OlahragaController {

    @Autowired
    private OlahragaService olahragaService;

    @GetMapping("/olahraga")
    public String olahragaPage(Model model) {
        List<Olahraga> olahragaList = olahragaService.getAllOlahraga();
        model.addAttribute("olahragaList", olahragaList);
        model.addAttribute("olahragaInfo", new Olahraga());
        return "olahraga.html";
    }

    @GetMapping("/olahraga/{id}")
    public String getOlahragaById(@PathVariable Integer id, Model model) {
        Olahraga olahraga = olahragaService.getOlahragaById(id);
        model.addAttribute("olahragaInfo", olahraga);
        model.addAttribute("olahragaList", olahragaService.getAllOlahraga());
        return "olahraga.html";
    }

    @PostMapping("/olahraga/submit")
    public String addOlahraga(@ModelAttribute Olahraga olahragaInfo) {
        olahragaService.addOlahraga(olahragaInfo);
        return "redirect:/olahraga";
    }

    @PostMapping("/olahraga/edit/{id}")
    public String editOlahraga(@PathVariable Integer id, @ModelAttribute Olahraga olahragaInfo) {
        olahragaService.updateOlahraga(id, olahragaInfo);
        return "redirect:/olahraga";
    }

    @PostMapping("/olahraga/delete/{id}")
    public String deleteOlahraga(@PathVariable Integer id) {
        olahragaService.deleteOlahraga(id);
        return "redirect:/olahraga";
    }
}
