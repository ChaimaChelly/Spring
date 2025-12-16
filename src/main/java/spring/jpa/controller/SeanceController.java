package spring.jpa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Seance;
import spring.jpa.repository.SeanceRepository;

@Controller
@RequestMapping("/seances")
@RequiredArgsConstructor
public class SeanceController {

    private SeanceRepository seanceRepository;

    // Liste des séances
    @GetMapping
    public String listSeances(Model model) {
        model.addAttribute("seances", seanceRepository.findAll());
        return "seances/list";
    }

    // Formulaire d'ajout
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("seance", new Seance());
        return "seances/form";
    }

    // Enregistrement
    @PostMapping("/save")
    public String saveSeance(@ModelAttribute Seance seance) {
        seanceRepository.save(seance);
        return "redirect:/seances";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String deleteSeance(@PathVariable Long id) {
        seanceRepository.deleteById(id);
        return "redirect:/seances";
    }

    // Détails
    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Seance seance = seanceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Séance invalide : " + id));
        model.addAttribute("seance", seance);
        return "seances/details";
    }
}
