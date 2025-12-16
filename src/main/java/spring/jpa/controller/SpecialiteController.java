package spring.jpa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Specialite;
import spring.jpa.repository.SpecialiteRepository;

@Controller
@RequestMapping("/specialites")
@RequiredArgsConstructor
public class SpecialiteController {

    private SpecialiteRepository specialiteRepository;

    // Liste des spécialités
    @GetMapping
    public String listSpecialites(Model model) {
        model.addAttribute("specialites", specialiteRepository.findAll());
        return "specialites/list";
    }

    // Formulaire d'ajout
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("specialite", new Specialite());
        return "specialites/form";
    }

    // Enregistrement
    @PostMapping("/save")
    public String saveSpecialite(@ModelAttribute Specialite specialite) {
        specialiteRepository.save(specialite);
        return "redirect:/specialites";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String deleteSpecialite(@PathVariable Long id) {
        specialiteRepository.deleteById(id);
        return "redirect:/specialites";
    }

    // Détails
    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Specialite specialite = specialiteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Spécialité invalide : " + id));
        model.addAttribute("specialite", specialite);
        return "specialites/details";
    }
}
