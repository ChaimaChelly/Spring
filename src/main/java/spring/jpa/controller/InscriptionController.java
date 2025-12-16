package spring.jpa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Inscription;
import spring.jpa.repository.InscriptionRepository;

@Controller
@RequestMapping("/inscriptions")
@RequiredArgsConstructor
public class InscriptionController {

    private InscriptionRepository inscriptionRepository;

    // Liste des inscriptions
    @GetMapping
    public String listInscriptions(Model model) {
        model.addAttribute("inscriptions", inscriptionRepository.findAll());
        return "inscriptions/list";
    }

    // Formulaire d'ajout
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("inscription", new Inscription());
        return "inscriptions/form";
    }

    // Enregistrement
    @PostMapping("/save")
    public String saveInscription(@ModelAttribute Inscription inscription) {
        inscriptionRepository.save(inscription);
        return "redirect:/inscriptions";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String deleteInscription(@PathVariable Long id) {
        inscriptionRepository.deleteById(id);
        return "redirect:/inscriptions";
    }

    // Détails
    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Inscription inscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Inscription invalide : " + id));
        model.addAttribute("inscription", inscription);
        return "inscriptions/details";
    }
}
