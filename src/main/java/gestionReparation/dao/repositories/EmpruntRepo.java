package gestionReparation.dao.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import gestionReparation.dao.entities.Emprunt;

public interface EmpruntRepo extends JpaRepository<Emprunt, Integer>{

}
