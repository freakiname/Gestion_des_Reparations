package gestionReparation.dao.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reparateur extends Personne{
	@Column(length = 20)
	private String username;
	
	@OneToMany(mappedBy = "repa", cascade = CascadeType.ALL)
	private List<Emprunt> emprunts; // Reparateur 3ndo liste dyl les emprunts
	
	@ManyToOne
	private Proprietaire proprie;

}
