package gestionReparation.dao.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Proprietaire extends Personne{
	@Column(length = 20)
	private String adresse;
	
	@Column(length = 20)
	private String email;
	
	@OneToMany(mappedBy = "proprie", cascade = CascadeType.REMOVE, fetch = FetchType.EAGER)
	private List<Reparateur> reparateurs;
	
}
