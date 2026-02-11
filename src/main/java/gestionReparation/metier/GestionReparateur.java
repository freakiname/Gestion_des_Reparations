package gestionReparation.metier;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import gestionReparation.dao.entities.Proprietaire;
import gestionReparation.dao.entities.Reparateur;
import gestionReparation.dao.repositories.ReparateurRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class GestionReparateur {
	private ReparateurRepo rr;
	
	@Transactional
	public Reparateur ajouterReparateur(Reparateur repa) {
		return rr.save(repa);
	}
	
	@Transactional
	public Reparateur modifierReparateur(Reparateur repa) {
	    Reparateur existingReparateur = rr.findById(repa.getId_p()).orElse(null);
	    
	    if (existingReparateur != null) {
	        existingReparateur.setNom(repa.getNom());
	        existingReparateur.setPrenom(repa.getPrenom());
	        existingReparateur.setUsername(repa.getNom() + "." + repa.getPrenom());
	        existingReparateur.setTelephone(repa.getTelephone());
	        existingReparateur.setCommission(repa.getCommission());
	        existingReparateur.setPassword(repa.getPassword());

	        return rr.save(existingReparateur); // Update existing reparateur
	    }

	    return null; // 
	}
	
	@Transactional
	public void supprimerReparateur(int id) {
		rr.deleteById(id);
	}
	
	public Reparateur rechercherReparateur(int id) {
		Optional<Reparateur> r = rr.findById(id);
		
		if (r.isPresent())
			return r.get();
		else
			throw new RuntimeException("Reparateur non trouver");
	}
	
	public List<Reparateur> listerReparateurs(){
		return rr.findAll();
	}
	
	public List<Reparateur> listerReparateursParProprietaire(Integer idProprietaire) {
	    return rr.findByProprietaire(idProprietaire);
	}

	public int loginCheck(String username, String password) {
		Optional<Reparateur> r = rr.findByUsername(username);
		
		if(r.isPresent()) {
			Reparateur rep = r.get();
			if(password.equals(rep.getPassword()))
				return rep.getId_p();
			else
				return 0;
		}
		else
			return 0;
	}
	
	

}
