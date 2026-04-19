package com.example.visites.controller;

import com.example.visites.model.VisitaMedica;
import com.example.visites.repository.VisitaMedicaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class VisitaMedicaController {

    private final VisitaMedicaRepository repo;

    public VisitaMedicaController(VisitaMedicaRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("visites", repo.findAll());
        return "list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("visita", new VisitaMedica());
        return "form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute VisitaMedica visita) {
        repo.save(visita);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("visita", repo.findById(id).orElse(null));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}