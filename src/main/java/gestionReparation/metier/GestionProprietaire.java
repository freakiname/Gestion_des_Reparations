package gestionReparation.metier;

import java.util.Optional;

import org.springframework.stereotype.Service;

import gestionReparation.dao.entities.Proprietaire;
import gestionReparation.dao.entities.Reparateur;
import gestionReparation.dao.repositories.ProprietaireRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class GestionProprietaire {
	private ProprietaireRepo pr;
	
	@Transactional
	public Proprietaire ajouterProprietaire(Proprietaire propri) {
		return pr.save(propri);
	}
	
	@Transactional
	public void supprimerProprietaire(int id) {
		pr.deleteById(id);
	}
	
	@Transactional
	public Proprietaire modifierReparateur(Proprietaire repa) {
	    Proprietaire existingProprietaire = pr.findById(repa.getId_p()).orElse(null);
	    
	    if (existingProprietaire != null) {
	        existingProprietaire.setNom(repa.getNom());
	        existingProprietaire.setPrenom(repa.getPrenom());
	        existingProprietaire.setTelephone(repa.getTelephone());
	        existingProprietaire.setCommission(repa.getCommission());
	        existingProprietaire.setPassword(repa.getPassword());

	        return pr.save(existingProprietaire); // Update existing reparateur
	    }

	    return null; // Or handle case where reparateur doesn't exist
	}
	
	public Proprietaire rechercherProprietaire(int id) {
		Optional<Proprietaire> p = pr.findById(id);
		if (p.isPresent())
			return p.get();
		else
			return null;
	}
	
	public int loginCheck(String email, String password) {
		Optional<Proprietaire> p = pr.findByEmail(email);
		
		if(p.isPresent()) {
			Proprietaire proprie = p.get();
			if(password.equals(proprie.getPassword()))
				return proprie.getId_p();
			else
				return 0;
		}
		else
			return 0;
	}

}
