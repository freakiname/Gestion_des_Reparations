package gestionReparation.dao.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import gestionReparation.dao.entities.Proprietaire;

public interface ProprietaireRepo extends JpaRepository<Proprietaire, Integer>{
	Optional<Proprietaire> findByEmail(String email);
}
