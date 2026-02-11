package gestionReparation.dao.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import gestionReparation.dao.entities.Client;

public interface ClientRepo extends JpaRepository<Client, String>{

}
