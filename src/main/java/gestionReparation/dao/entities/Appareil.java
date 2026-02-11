package gestionReparation.dao.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Appareil {
	@Id
	private Integer imei;
	
	@Column(length = 15)
	private String type;
	
	@Column(length = 15)
	private String marque;
	
	@Column(length = 15)
	private String model;
	
	@Column(length = 10)
	private String etat;
	
	@Column(length = 6)
	private String code_suivi;
	
	@ManyToOne
	private Client clt; // appareil 3ndha client wahd
	
	@OneToOne(mappedBy = "appar",cascade = CascadeType.REMOVE)
	private Reparation rep;

}
