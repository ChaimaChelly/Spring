package spring.jpa.jpa_spring_boot_MiniProjet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "spring.jpa.model")
@EnableJpaRepositories(basePackages = "spring.jpa.repository")
@ComponentScan(basePackages = "spring.jpa")
public class JpaSpringBootMiniProjetApplication {

	public static void main(String[] args) {
		SpringApplication.run(JpaSpringBootMiniProjetApplication.class, args);
	}

}
