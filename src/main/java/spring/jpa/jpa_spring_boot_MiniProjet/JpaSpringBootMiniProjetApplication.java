package spring.jpa.jpa_spring_boot_MiniProjet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import spring.jpa.model.*;
import spring.jpa.repository.*;

@SpringBootApplication
@EntityScan(basePackages = "spring.jpa.model")
@EnableJpaRepositories(basePackages = "spring.jpa.repository")
@ComponentScan(basePackages = "spring.jpa")
public class JpaSpringBootMiniProjetApplication implements CommandLineRunner {

    @Autowired
    private SpecialiteRepository specialiteRepo;

    @Autowired
    private FormateurRepository formateurRepo;

    @Autowired
    private EtudiantRepository etudiantRepo;

    @Autowired
    private CoursRepository coursRepo;

    @Autowired
    private GroupeRepository groupeRepo;

    @Autowired
    private SeanceRepository seanceRepo;

    @Autowired
    private NoteRepository noteRepo;

    @Autowired
    private InscriptionRepository inscriptionRepo;

    public static void main(String[] args) {
        SpringApplication.run(JpaSpringBootMiniProjetApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        // ===== Specialité =====
        Specialite sp = new Specialite();
        sp.setNom("Informatique");
        sp.setDescription("Développement et systèmes");
        specialiteRepo.save(sp);

        // ===== Formateur =====
        Formateur f = new Formateur();
        f.setNom("Ali");
        f.setPrenom("Ben Salah");
        f.setEmail("ali@iit.tn");
        f.setMotDePasse("123");
        f.setBiographie("Expert Java");
        f.setSpecialite(sp);
        formateurRepo.save(f);

        // ===== Etudiant =====
        Etudiant e = new Etudiant();
        e.setNom("Amira");
        e.setPrenom("Trabelsi");
        e.setEmail("amira@iit.tn");
        e.setMotDePasse("123");
        e.setMatricule("GL2025");
        e.setDateInscription(LocalDate.now());
        etudiantRepo.save(e);

        // ===== Cours =====
        Cours c = new Cours();
        c.setCode("JEE01");
        c.setDescription("Backend Java");
        c.setFormateur(f);
        coursRepo.save(c);

        // ===== Groupe =====
        Groupe g = new Groupe();
        g.setCode("G1");
        g.setDescription("Groupe GL");
        groupeRepo.save(g);

        // ===== Séance =====
        Seance s = new Seance();
        s.setDate(LocalDate.now());
        s.setHeureDebut(LocalTime.of(9, 0));
        s.setHeureFin(LocalTime.of(11, 0));
        s.setSalle("Salle A");
        s.setCours(c);
        s.setGroupe(g);
        seanceRepo.save(s);

        // ===== Inscription =====
        Inscription ins = new Inscription();
        ins.setDateInscription(LocalDate.now());
        ins.setEtudiant(e);
        ins.setCours(c);
        inscriptionRepo.save(ins);

        // ===== Note =====
        Note n = new Note();
        n.setValeur(16.5);
        n.setType(TypeNote.EXAMEN);
        n.setEtudiant(e);
        n.setCours(c);
        noteRepo.save(n);

        System.out.println("✔ Données insérées avec succès !");
    }
}