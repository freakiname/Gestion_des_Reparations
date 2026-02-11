package gestionReparation.metier;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestionReparation.dao.entities.Appareil;
import gestionReparation.dao.entities.Reparation;
import gestionReparation.dao.repositories.AppareilRepo;
import gestionReparation.dao.repositories.EmpruntRepo;
import gestionReparation.dao.repositories.ReparationRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class GestionReparation {

	private ReparationRepo rr;
	private AppareilRepo ar;
	
	@Transactional
	public Reparation ajouterReparation(Reparation reparation) {
		return rr.save(reparation);
	}
	
	@Transactional
	public void supprimerReparation(int id) {
		rr.deleteById(id);
	}
	
	public Reparation rechercherReparation(int id) {
		Optional<Reparation> r = rr.findById(id);
		if (r.isPresent())
			return r.get();
		else
			throw new RuntimeException("Réparation non trouver");
	}
	
	@Transactional
	public Reparation modifierReparation(Reparation rep) {
		Reparation existingReparation = rr.findById(rep.getId_rep()).orElse(null);
		if(existingReparation != null) {
			existingReparation.setCout(rep.getCout());
			existingReparation.setAvance(rep.getAvance());
			existingReparation.setDate_rep(rep.getDate_rep());
			existingReparation.setAppar(rep.getAppar());
			existingReparation.setRepa(rep.getRepa());
			return rr.save(existingReparation);
		}
		return null;
	}
	
	public List<Reparation> listerReparations(){
		return rr.findAll();
	}
	
	public List<Reparation> listerReparationsParPersonne(Integer idProprietaire) {
	    return rr.findByPersonne(idProprietaire);
	}

	public List<Reparation> filterReparationsByDate(Integer year, Integer month, LocalDate day) {
	    return rr.findAll().stream()
	        .filter(rep -> (year == null || rep.getDate_rep().getYear() == year)) // Match year
	        .filter(rep -> (month == null || rep.getDate_rep().getMonthValue() == month)) // Match month
	        .filter(rep -> (day == null || rep.getDate_rep().equals(day))) // Match specific day
	        .collect(Collectors.toList());
	}


	public List<Integer> getUniqueMonths() {
	    return rr.findAll().stream()
	        .map(rep -> rep.getDate_rep().getMonthValue()) // Extract month values
	        .distinct() // Remove duplicates
	        .sorted() // Sort in ascending order
	        .collect(Collectors.toList());
	}
	public List<Integer> getUniqueYears() {
	    return rr.findAll().stream()
	        .map(rep -> rep.getDate_rep().getYear()) // Extract year values
	        .distinct() // Remove duplicates
	        .sorted() // Sort in ascending order
	        .collect(Collectors.toList());
	}
	
	public Reparation findByCodeSuivi(String code) {
	    return rr.findByCodeSuivi(code).orElse(null);
	}

}
