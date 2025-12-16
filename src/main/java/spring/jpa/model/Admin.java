package spring.jpa.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Admin extends Utilisateur{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;
	
	public Long getId() {
	    return id;
	}

	public void setId(Long id2) {
		// TODO Auto-generated method stub
		
	}

}
