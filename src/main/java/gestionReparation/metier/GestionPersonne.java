package gestionReparation.metier;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import gestionReparation.dao.entities.Personne;
import gestionReparation.dao.entities.Reparateur;
import gestionReparation.dao.repositories.PersonneRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class GestionPersonne {
	private PersonneRepo pr;
	
	public List<Personne> listerPersonne() {
		return pr.findAll();
	}
	
	public Personne rechercherPersonne(int id) {
		Optional<Personne> p = pr.findById(id);
		if(p.isPresent())
			return p.get();
		else
			throw new RuntimeException("personne non trouve");
	}
	
}
