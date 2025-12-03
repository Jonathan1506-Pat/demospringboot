package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Pengajar;
import com.example.demospringboot.service.PengajarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

@Controller
public class PengajarController {

    @Autowired
    private PengajarService pengajarService;


    @GetMapping("/pengajar")
    public String pengajarPage(Model model, HttpServletRequest request) {
        
        if (request.getSession().getAttribute("Siswa") == null) { 
             return "redirect:/login";
        }

        List<Pengajar> pengajarList = pengajarService.getAllPengajar();
        model.addAttribute("pengajarList", pengajarList);
        model.addAttribute("pengajarInfo", new Pengajar());
        
        model.addAttribute("logUser", request.getSession().getAttribute("Siswa")); 
        return "pengajar.html";
    }

  
    @GetMapping("/pengajar/{id}") 
    public String pengajarGetRec(Model model, @PathVariable("id") Integer id, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
             return "redirect:/login";
        }
        Pengajar pengajarRec = (Pengajar) pengajarService.getAllPengajar().stream()
                .filter(p -> p.getId().equals(id)).findFirst().orElse(null);
        
        List<Pengajar> pengajarList = pengajarService.getAllPengajar();
        model.addAttribute("pengajarList", pengajarList);
        model.addAttribute("pengajarInfo", pengajarRec);
        return "pengajar.html";
    }

    // --- ADD PENGAJAR ---
    @PostMapping(value = { "/pengajar/submit", "/pengajar/submit/" }, params = "add")
    public String pengajarAdd(@ModelAttribute("pengajarInfo") Pengajar pengajarInfo) {
        pengajarService.addPengajar(pengajarInfo);
        return "redirect:/pengajar";
    }

    // --- EDIT PENGAJAR ---
    @PostMapping(value = "/pengajar/submit/{id}", params = "edit")
    public String pengajarEdit(@ModelAttribute("pengajarInfo") Pengajar pengajarInfo, @PathVariable("id") Integer id) {
        pengajarInfo.setId(id); // Set ID dari path variable
        pengajarService.addPengajar(pengajarInfo); 
        return "redirect:/pengajar";
    }

    // --- DELETE PENGAJAR ---
    @PostMapping(value = "/pengajar/submit/{id}", params = "delete")
    public String pengajarDelete(@PathVariable("id") Integer id) {
     
        return "redirect:/pengajar";
    }
}