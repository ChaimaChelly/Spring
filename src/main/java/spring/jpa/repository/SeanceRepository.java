package spring.jpa.repository;
import spring.jpa.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SeanceRepository extends JpaRepository<Seance, Long> {

    List<Seance> findByDate(LocalDate date);

    List<Seance> findByGroupeId(Long groupeId);
}
