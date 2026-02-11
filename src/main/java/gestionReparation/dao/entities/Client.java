package gestionReparation.dao.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Client {
	@Id
	@Column(length = 10)
	private String cin;
	
	@Column(length = 10)
	private String prenom;
	
	private String photo;
	
	@OneToMany(mappedBy = "clt", cascade = CascadeType.ALL)
	private List<Appareil> appareils; // Client 3ndo liste dyl les appareils

}
