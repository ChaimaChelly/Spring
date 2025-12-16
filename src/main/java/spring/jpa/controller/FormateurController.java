package spring.jpa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Formateur;
import spring.jpa.repository.FormateurRepository;

@Controller
@RequestMapping("/formateurs")
@RequiredArgsConstructor
public class FormateurController {

    private FormateurRepository formateurRepository;

    // Liste des formateurs
    @GetMapping
    public String listFormateurs(Model model) {
        model.addAttribute("formateurs", formateurRepository.findAll());
        return "formateurs/list";
    }

    // Formulaire d'ajout
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("formateur", new Formateur());
        return "formateurs/form";
    }

    // Enregistrement
    @PostMapping("/save")
    public String saveFormateur(@ModelAttribute Formateur formateur) {
        formateurRepository.save(formateur);
        return "redirect:/formateurs";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String deleteFormateur(@PathVariable Long id) {
        formateurRepository.deleteById(id);
        return "redirect:/formateurs";
    }

    // Détails
    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Formateur invalide : " + id));
        model.addAttribute("formateur", formateur);
        return "formateurs/details";
    }
}