package gestionReparation.dao.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import gestionReparation.dao.entities.Personne;

public interface PersonneRepo extends JpaRepository<Personne, Integer>{

}
