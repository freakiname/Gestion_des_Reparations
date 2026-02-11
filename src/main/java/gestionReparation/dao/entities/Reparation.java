package gestionReparation.dao.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reparation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id_rep;
	
	private LocalDate date_rep;
	
	private double cout;
	
	private double avance;
	
	@ManyToOne
	private Personne repa;
	
	@OneToOne
	private Appareil appar;

}
