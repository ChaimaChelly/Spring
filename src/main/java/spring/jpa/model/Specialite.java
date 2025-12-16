package spring.jpa.model;


import jakarta.persistence.*;
import lombok.*;

@Entity

@NoArgsConstructor
@AllArgsConstructor
public class Specialite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    @Setter
    private Long id;
    
    @Getter
    @Setter
    private String nom;
    
    @Getter
    @Setter
    private String description;

	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setId(Long id2) {
		// TODO Auto-generated method stub
		
	}

	public void setNom(String string) {
		// TODO Auto-generated method stub
		
	}

	public void setDescription(String string) {
		// TODO Auto-generated method stub
		
	}
}
