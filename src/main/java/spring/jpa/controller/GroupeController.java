package spring.jpa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Groupe;
import spring.jpa.repository.GroupeRepository;

@Controller
@RequestMapping("/groupes")
@RequiredArgsConstructor
public class GroupeController {

    private GroupeRepository groupeRepository;

    // Liste des groupes
    @GetMapping
    public String listGroupes(Model model) {
        model.addAttribute("groupes", groupeRepository.findAll());
        return "groupes/list";
    }

    // Formulaire d'ajout
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("groupe", new Groupe());
        return "groupes/form";
    }

    // Enregistrement
    @PostMapping("/save")
    public String saveGroupe(@ModelAttribute Groupe groupe) {
        groupeRepository.save(groupe);
        return "redirect:/groupes";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String deleteGroupe(@PathVariable Long id) {
        groupeRepository.deleteById(id);
        return "redirect:/groupes";
    }

    // Détails
    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Groupe groupe = groupeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Groupe invalide : " + id));
        model.addAttribute("groupe", groupe);
        return "groupes/details";
    }
}
