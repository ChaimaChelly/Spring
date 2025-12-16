package spring.jpa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Seance;
import spring.jpa.repository.SeanceRepository;

@RestController
@RequestMapping("/api/seances")
@RequiredArgsConstructor
public class SeanceRESTController {

    private SeanceRepository seanceRepository;

    // GET : toutes les séances
    @GetMapping
    public List<Seance> getAllSeances() {
        return seanceRepository.findAll();
    }

    // GET : séance par id
    @GetMapping("/{id}")
    public ResponseEntity<Seance> getSeanceById(@PathVariable Long id) {
        return seanceRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST : créer une séance
    @PostMapping
    public ResponseEntity<Seance> createSeance(@RequestBody Seance seance) {
        Seance saved = seanceRepository.save(seance);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // PUT : modifier une séance
    @PutMapping("/{id}")
    public ResponseEntity<Seance> updateSeance(
            @PathVariable Long id,
            @RequestBody Seance seance) {

        return seanceRepository.findById(id)
                .map(existing -> {
                    seance.setId(existing.getId());
                    return ResponseEntity.ok(seanceRepository.save(seance));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE : supprimer une séance
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeance(@PathVariable Long id) {
        if (!seanceRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        seanceRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
