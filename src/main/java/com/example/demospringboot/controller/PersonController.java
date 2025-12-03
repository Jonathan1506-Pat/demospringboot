package com.example.demospringboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demospringboot.entity.Person;
import com.example.demospringboot.entity.Siswa;
import com.example.demospringboot.entity.Specification;
import com.example.demospringboot.repository.PersonRepository;
import com.example.demospringboot.service.PersonService;
import com.example.demospringboot.service.SiswaService;
import com.example.demospringboot.service.SpecificationService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class PersonController {

    @Autowired
    private PersonService personService;

    @Autowired
    private SiswaService siswaService;

    @Autowired
    private SpecificationService specificationService;

    @Autowired 
    private PersonRepository personRepository;

    // ==============================
    // PERSON PAGE
    // ==============================
    @GetMapping({ "/person", "/person/" })
    public String personPage(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null) {
            return "redirect:/login";
        }

        List<Person> personList = personService.getAllPerson();

        model.addAttribute("personList", personList);
        model.addAttribute("personInfo", new Person());
        model.addAttribute("logSiswa", request.getSession().getAttribute("Siswa"));

        return "person.html";
    }

    @GetMapping("/person/{id}")
    public String editPersonForm(@PathVariable("id") Integer id, Model model, HttpServletRequest request) {

        if (request.getSession().getAttribute("Siswa") == null)
            return "redirect:/login";

        Person person = personRepository.findById(id).orElse(null);

        model.addAttribute("personList", personService.getAllPerson());
        model.addAttribute("personInfo", person);
        model.addAttribute("logSiswa", request.getSession().getAttribute("Siswa"));

        return "person.html";
    }

    // ADD PERSON
    @PostMapping(value = "/person/submit", params = "add")
    public String addPerson(@ModelAttribute("personInfo") Person personInfo, HttpServletRequest request) {
        if (request.getSession().getAttribute("Siswa") == null)
            return "redirect:/login";

        personRepository.save(personInfo);
        return "redirect:/person";
    }

    // EDIT PERSON
    @PostMapping(value = "/person/submit/{id}", params = "edit")
    public String editPerson(
            @ModelAttribute("personInfo") Person personInfo,
            @PathVariable("id") Integer id,
            HttpServletRequest request) {

        if (request.getSession().getAttribute("Siswa") == null)
            return "redirect:/login";

        personInfo.setId(id);
        personRepository.save(personInfo);

        return "redirect:/person";
    }

    // DELETE PERSON
    @PostMapping(value = "/person/submit/{id}", params = "delete")
    public String deletePerson(@PathVariable("id") Integer id, HttpServletRequest request) {

        if (request.getSession().getAttribute("Siswa") == null)
            return "redirect:/login";

        personRepository.deleteById(id);
        return "redirect:/person";
    }


    // ==============================
    // SISWA PAGE
    // ==============================    

    @GetMapping({ "/siswa", "/siswa/" })
    public String siswaPage(Model model, HttpServletRequest request) {

        if (request.getSession().getAttribute("Siswa") == null)
            return "redirect:/login";

        model.addAttribute("siswaList", siswaService.getAllSiswa());
        model.addAttribute("specList", specificationService.getAllSpecification());
        model.addAttribute("siswaInfo", new Siswa());
        model.addAttribute("logSiswa", request.getSession().getAttribute("Siswa"));

        return "siswa.html";
    }

    @GetMapping("/siswa/{id}")
    public String siswaEditForm(@PathVariable("id") Integer id, Model model, HttpServletRequest request) {

        if (request.getSession().getAttribute("Siswa") == null)
            return "redirect:/login";

        Siswa rec = siswaService.getSiswaById(id);

        model.addAttribute("siswaList", siswaService.getAllSiswa());
        model.addAttribute("specList", specificationService.getAllSpecification());
        model.addAttribute("siswaInfo", rec);
        model.addAttribute("logSiswa", request.getSession().getAttribute("Siswa"));

        return "siswa.html";
    }

    @PostMapping(value = "/siswa/submit", params = "add")
    public String siswaAdd(
            @ModelAttribute("siswaInfo") Siswa siswaInfo,
            @RequestParam("objSpecificationId") Integer objSpecificationId,
            HttpServletRequest request) {

        if (request.getSession().getAttribute("Siswa") == null)
            return "redirect:/login";

        Specification spec = specificationService.getSpecificationById(objSpecificationId);
        siswaInfo.setObjSpecification(spec);

        siswaService.addSiswa(siswaInfo);

        return "redirect:/siswa";
    }

    @PostMapping(value = "/siswa/submit/{id}", params = "edit")
    public String siswaEdit(
            @ModelAttribute("siswaInfo") Siswa siswaInfo,
            @RequestParam("objSpecificationId") Integer objSpecificationId,
            @PathVariable("id") Integer id,
            HttpServletRequest request) {

        if (request.getSession().getAttribute("Siswa") == null)
            return "redirect:/login";

        Specification spec = specificationService.getSpecificationById(objSpecificationId);
        siswaInfo.setObjSpecification(spec);
        siswaInfo.setId(id);

        siswaService.updateSiswa(id, siswaInfo);

        return "redirect:/siswa";
    }

    @PostMapping(value = "/siswa/submit/{id}", params = "delete")
    public String siswaDelete(@PathVariable("id") Integer id, HttpServletRequest request) {

        if (request.getSession().getAttribute("Siswa") == null)
            return "redirect:/login";

        siswaService.deleteSiswa(id);

        return "redirect:/siswa";
    }


    // ==============================
    // LOGIN
    // ==============================    
    @GetMapping("/login")
    public String loginPage() {
        return "login.html";
    }

    @PostMapping("/validateLogin")
    public String validateLogin(HttpServletRequest request,
            @RequestParam("id") Integer id,
            @RequestParam("password") String password) {

        Siswa siswa = siswaService.findSiswaByIdAndPassword(id, password);
        if (siswa != null) {
            request.getSession().setAttribute("Siswa", siswa);
            return "redirect:/siswa";
        }
        return "redirect:/login";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        request.getSession().invalidate();
        return "redirect:/login";
    }
}
