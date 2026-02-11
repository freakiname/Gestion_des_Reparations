package gestionReparation.dao.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import gestionReparation.dao.entities.Appareil;
import java.util.List;


public interface AppareilRepo extends JpaRepository<Appareil, Integer> {
	@Query("SELECT a FROM Appareil a WHERE a.code_suivi = :code")
	Optional<Appareil> findByCode_suivi(@Param("code") String code);


}
