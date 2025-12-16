package spring.jpa.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Formateur;
import spring.jpa.repository.FormateurRepository;

@RestController
@RequestMapping("/api/formateurs")
@RequiredArgsConstructor
public class FormateurRESTController {

    private FormateurRepository formateurRepository;

    // GET : tous les formateurs
    @GetMapping
    public List<Formateur> getAllFormateurs() {
        return formateurRepository.findAll();
    }

    // GET : formateur par id
    @GetMapping("/{id}")
    public ResponseEntity<Formateur> getFormateurById(@PathVariable Long id) {
        return formateurRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST : créer formateur
    @PostMapping
    public ResponseEntity<Formateur> createFormateur(@RequestBody Formateur formateur) {
        Formateur savedFormateur = formateurRepository.save(formateur);
        return new ResponseEntity<>(savedFormateur, HttpStatus.CREATED);
    }

    // PUT : modifier formateur
    @PutMapping("/{id}")
    public ResponseEntity<Formateur> updateFormateur(
            @PathVariable Long id,
            @RequestBody Formateur formateur) {

        return formateurRepository.findById(id)
                .map(existing -> {
                    formateur.setId(existing.getId());
                    return ResponseEntity.ok(formateurRepository.save(formateur));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE : supprimer formateur
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFormateur(@PathVariable Long id) {
        if (!formateurRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        formateurRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
