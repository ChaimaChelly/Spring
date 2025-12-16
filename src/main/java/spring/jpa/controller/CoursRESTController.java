package spring.jpa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import spring.jpa.model.Cours;
import spring.jpa.repository.CoursRepository;

@RestController
@RequestMapping("/api/cours")
@CrossOrigin(origins = "*")
public class CoursRESTController {

    @Autowired
    private CoursRepository coursRepos;

    // ========================
    // GET ALL (sans pagination)
    // ========================
    @GetMapping
    public List<Cours> getAllCours() {
        return coursRepos.findAll();
    }

    // ========================
    // GET PAGINÉ + RECHERCHE
    // ========================
    @GetMapping("/page")
    public Page<Cours> getCoursPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "6") int size,
            @RequestParam(defaultValue = "") String motCle) {

        return coursRepos.findByCodeLike(
                "%" + motCle + "%",
                PageRequest.of(page, size)
        );
    }

    // ========================
    // GET BY ID
    // ========================
    @GetMapping("/{id}")
    public Cours getCoursById(@PathVariable Long id) {
        return coursRepos.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
    }

    // ========================
    // CREATE
    // ========================
    @PostMapping
    public Cours createCours(@RequestBody Cours cours) {
        return coursRepos.save(cours);
    }

    // ========================
    // UPDATE
    // ========================
    @PutMapping("/{id}")
    public Cours updateCours(@PathVariable Long id, @RequestBody Cours cours) {
        cours.setId(id);
        return coursRepos.save(cours);
    }

    // ========================
    // DELETE
    // ========================
    @DeleteMapping("/{id}")
    public void deleteCours(@PathVariable Long id) {
        coursRepos.deleteById(id);
    }
}
