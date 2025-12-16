package spring.jpa.repository;

import spring.jpa.model.*;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
}
