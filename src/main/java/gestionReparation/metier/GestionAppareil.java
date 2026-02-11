package gestionReparation.metier;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import gestionReparation.dao.entities.Appareil;
import gestionReparation.dao.repositories.AppareilRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class GestionAppareil {
	private AppareilRepo ar;
	
	@Transactional
	public Appareil ajouterAppareil(Appareil a) {
		return ar.save(a);
	}
	
	@Transactional
	public void supprimerAppareil(Integer imei) {
		ar.deleteById(imei);
	}
	
	public Appareil chercherAppareil(Integer imei) {
		Optional<Appareil> a = ar.findById(imei);
		if(a.isPresent())
			return a.get();
		else
			throw new RuntimeException("Appareil non trouver");
	}
	
	public List<Appareil> listerAppareils(){
		return ar.findAll();
	}
	
	public Appareil findByCode(String code_suivi) {
        return ar.findByCode_suivi(code_suivi).orElse(null);
    }
	
	

}
