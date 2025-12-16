package spring.jpa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Admin;
import spring.jpa.repository.AdminRepository;

@Controller
@RequestMapping("/admins")
@RequiredArgsConstructor
public class AdminController {

    private AdminRepository adminRepository;

    // Liste des admins
    @GetMapping
    public String listAdmins(Model model) {
        model.addAttribute("admins", adminRepository.findAll());
        return "admins/list";
    }

    // Formulaire d'ajout
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("admin", new Admin());
        return "admins/form";
    }

    // Enregistrement
    @PostMapping("/save")
    public String saveAdmin(@ModelAttribute Admin admin) {
        adminRepository.save(admin);
        return "redirect:/admins";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String deleteAdmin(@PathVariable Long id) {
        adminRepository.deleteById(id);
        return "redirect:/admins";
    }

    // Détails
    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Admin invalide : " + id));
        model.addAttribute("admin", admin);
        return "admins/details";
    }
}
