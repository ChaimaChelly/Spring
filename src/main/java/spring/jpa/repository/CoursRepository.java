package spring.jpa.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import spring.jpa.model.Cours;

public interface CoursRepository extends JpaRepository<Cours, Long> {
	Page<Cours> findByCodeLike(String mc, PageRequest pageRequest);
}
