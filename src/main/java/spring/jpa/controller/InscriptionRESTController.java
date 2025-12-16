package spring.jpa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Inscription;
import spring.jpa.repository.InscriptionRepository;

@RestController
@RequestMapping("/api/inscriptions")
@RequiredArgsConstructor
public class InscriptionRESTController {

    private InscriptionRepository inscriptionRepository;

    // GET : toutes les inscriptions
    @GetMapping
    public List<Inscription> getAllInscriptions() {
        return inscriptionRepository.findAll();
    }

    // GET : inscription par id
    @GetMapping("/{id}")
    public ResponseEntity<Inscription> getInscriptionById(@PathVariable Long id) {
        return inscriptionRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST : créer une inscription
    @PostMapping
    public ResponseEntity<Inscription> createInscription(@RequestBody Inscription inscription) {
        Inscription saved = inscriptionRepository.save(inscription);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // PUT : modifier une inscription
    @PutMapping("/{id}")
    public ResponseEntity<Inscription> updateInscription(
            @PathVariable Long id,
            @RequestBody Inscription inscription) {

        return inscriptionRepository.findById(id)
                .map(existing -> {
                    inscription.setId(existing.getId());
                    return ResponseEntity.ok(inscriptionRepository.save(inscription));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE : supprimer une inscription
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInscription(@PathVariable Long id) {
        if (!inscriptionRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        inscriptionRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
