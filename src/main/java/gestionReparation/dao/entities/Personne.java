package gestionReparation.dao.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
public class Personne {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id_p;

	@Column(length = 20)
	private String nom;

	@Column(length = 20)
	private String prenom;

	private int telephone;
	
	private double commission;
	
	@OneToMany(mappedBy = "repa", cascade = CascadeType.REMOVE, fetch = FetchType.EAGER)
    private List<Reparation> reparations;
	
	@Column(length = 15)
	private String password;

}
