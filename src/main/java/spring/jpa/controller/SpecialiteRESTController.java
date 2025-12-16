package spring.jpa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Specialite;
import spring.jpa.repository.SpecialiteRepository;

@RestController
@RequestMapping("/api/specialites")
@RequiredArgsConstructor
public class SpecialiteRESTController {

    private SpecialiteRepository specialiteRepository;

    // GET : toutes les spécialités
    @GetMapping
    public List<Specialite> getAllSpecialites() {
        return specialiteRepository.findAll();
    }

    // GET : spécialité par id
    @GetMapping("/{id}")
    public ResponseEntity<Specialite> getSpecialiteById(@PathVariable Long id) {
        return specialiteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST : créer une spécialité
    @PostMapping
    public ResponseEntity<Specialite> createSpecialite(@RequestBody Specialite specialite) {
        Specialite saved = specialiteRepository.save(specialite);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // PUT : modifier une spécialité
    @PutMapping("/{id}")
    public ResponseEntity<Specialite> updateSpecialite(
            @PathVariable Long id,
            @RequestBody Specialite specialite) {

        return specialiteRepository.findById(id)
                .map(existing -> {
                    specialite.setId(existing.getId());
                    return ResponseEntity.ok(specialiteRepository.save(specialite));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE : supprimer une spécialité
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpecialite(@PathVariable Long id) {
        if (!specialiteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        specialiteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
