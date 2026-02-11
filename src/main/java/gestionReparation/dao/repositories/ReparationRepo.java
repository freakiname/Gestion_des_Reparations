package gestionReparation.dao.repositories;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import gestionReparation.dao.entities.Reparation;


public interface ReparationRepo extends JpaRepository<Reparation, Integer>{
	@Query("SELECT DISTINCT r.appar.type FROM Reparation r")
	List<String> findDistinctTypes();

	@Query("SELECT DISTINCT r.appar.marque FROM Reparation r")
	List<String> findDistinctMarques();

	@Query("SELECT DISTINCT r.appar.model FROM Reparation r")
	List<String> findDistinctModels();
	
	@Query("SELECT DISTINCT MONTH(r.date_rep) FROM Reparation r ORDER BY MONTH(r.date_rep)")
	List<Integer> getUniqueMonths();
	
	@Query("SELECT DISTINCT YEAR(r.date_rep) FROM Reparation r ORDER BY YEAR(r.date_rep)")
	List<Integer> getUniqueYears();
	
	@Query("SELECT r FROM Reparation r WHERE r.repa.id_p = :id")
	List<Reparation> findByPersonne(@Param("id") Integer id);
	
	@Query("SELECT r FROM Reparation r WHERE r.appar.code_suivi = :code")
	Optional<Reparation> findByCodeSuivi(@Param("code") String code);





}
