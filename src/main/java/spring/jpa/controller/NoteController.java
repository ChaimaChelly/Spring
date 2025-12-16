package spring.jpa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Note;
import spring.jpa.repository.NoteRepository;

@Controller
@RequestMapping("/notes")
@RequiredArgsConstructor
public class NoteController {

    private NoteRepository noteRepository;

    // Liste des notes
    @GetMapping
    public String listNotes(Model model) {
        model.addAttribute("notes", noteRepository.findAll());
        return "notes/list";
    }

    // Formulaire d'ajout
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("note", new Note());
        return "notes/form";
    }

    // Enregistrement
    @PostMapping("/save")
    public String saveNote(@ModelAttribute Note note) {
        noteRepository.save(note);
        return "redirect:/notes";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String deleteNote(@PathVariable Long id) {
        noteRepository.deleteById(id);
        return "redirect:/notes";
    }

    // Détails
    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Note invalide : " + id));
        model.addAttribute("note", note);
        return "notes/details";
    }
}
