package gestionReparation.dao.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import gestionReparation.dao.entities.Reparateur;
import java.util.List;


public interface ReparateurRepo extends JpaRepository<Reparateur, Integer>{
	Optional<Reparateur> findByUsername(String username);
	
	@Query("SELECT r FROM Reparateur r WHERE r.proprie.id_p = :id")
	List<Reparateur> findByProprietaire(@Param("id") Integer id);


}
