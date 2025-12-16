package spring.jpa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import spring.jpa.model.Cours;
import spring.jpa.repository.CoursRepository;

@Controller
@RequestMapping(value = "/cours")
public class CoursController {

    @Autowired
    private CoursRepository coursRepos;

    // LISTE + RECHERCHE + PAGINATION
    @RequestMapping(value = "/index")
    public String index(Model model,
            @RequestParam(name = "page", defaultValue = "0") int p,
            @RequestParam(name = "motCle", defaultValue = "") String mc) {

        // Recherche sur le code du cours (ou description si vous préférez)
    	Page<Cours> pg = coursRepos.findByCodeLike("%" + mc + "%", PageRequest.of(p, 6));


        int nbrePages = pg.getTotalPages();
        int[] pages = new int[nbrePages];
        for (int i = 0; i < nbrePages; i++) {
            pages[i] = i;
        }

        model.addAttribute("pages", pages);
        model.addAttribute("pageCours", pg);
        model.addAttribute("pageCourante", p);
        model.addAttribute("motCle", mc);

        return "cours"; // créer cours.html
    }

    // FORMULAIRE AJOUT
    @RequestMapping(value = "/form", method = RequestMethod.GET)
    public String formCours(Model model) {
        model.addAttribute("cours", new Cours());
        return "formCours"; // créer formCours.html
    }

    // SAUVEGARDE AJOUT
    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String save(Model model, @Valid Cours cours, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "formCours";
        }
        coursRepos.save(cours);
        return "confirmation"; // même confirmation.html
    }

    // SUPPRESSION
    @RequestMapping(value = "/delete", method = RequestMethod.GET)
    public String delete(Long id, int page, String motCle) {
        coursRepos.deleteById(id);
        return "redirect:index?page=" + page + "&motCle=" + motCle;
    }

    // FORMULAIRE EDITION
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String edit(Model model, @RequestParam(name = "id") Long id) {
        Cours c = coursRepos.findById(id).orElse(null);
        model.addAttribute("cours", c);
        return "editCours"; // créer editCours.html
    }

    // MISE À JOUR
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public String update(Model model, @Valid Cours cours, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "editCours";
        }
        coursRepos.save(cours);
        return "confirmation";
    }
}
