package spring.jpa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Etudiant;
import spring.jpa.repository.EtudiantRepository;

@Controller
@RequestMapping("/etudiants")
@RequiredArgsConstructor
public class EtudiantController {

    private EtudiantRepository etudiantRepository;

    // Liste des étudiants
    @GetMapping
    public String listEtudiants(Model model) {
        model.addAttribute("etudiants", etudiantRepository.findAll());
        return "etudiants/list";
    }

    // Formulaire d'ajout
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        return "etudiants/form";
    }

    // Enregistrement
    @PostMapping("/save")
    public String saveEtudiant(@ModelAttribute Etudiant etudiant) {
        etudiantRepository.save(etudiant);
        return "redirect:/etudiants";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String deleteEtudiant(@PathVariable Long id) {
        etudiantRepository.deleteById(id);
        return "redirect:/etudiants";
    }

    // Détails
    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Etudiant etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Etudiant invalide : " + id));
        model.addAttribute("etudiant", etudiant);
        return "etudiants/details";
    }
}
