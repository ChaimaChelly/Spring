package spring.jpa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import spring.jpa.model.Groupe;
import spring.jpa.repository.GroupeRepository;

@RestController
@RequestMapping("/api/groupes")
@RequiredArgsConstructor
public class GroupeRESTController {

    private GroupeRepository groupeRepository;

    // GET : tous les groupes
    @GetMapping
    public List<Groupe> getAllGroupes() {
        return groupeRepository.findAll();
    }

    // GET : groupe par id
    @GetMapping("/{id}")
    public ResponseEntity<Groupe> getGroupeById(@PathVariable Long id) {
        return groupeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST : créer un groupe
    @PostMapping
    public ResponseEntity<Groupe> createGroupe(@RequestBody Groupe groupe) {
        Groupe savedGroupe = groupeRepository.save(groupe);
        return new ResponseEntity<>(savedGroupe, HttpStatus.CREATED);
    }

    // PUT : modifier un groupe
    @PutMapping("/{id}")
    public ResponseEntity<Groupe> updateGroupe(
            @PathVariable Long id,
            @RequestBody Groupe groupe) {

        return groupeRepository.findById(id)
                .map(existing -> {
                    groupe.setId(existing.getId());
                    return ResponseEntity.ok(groupeRepository.save(groupe));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE : supprimer un groupe
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroupe(@PathVariable Long id) {
        if (!groupeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        groupeRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
