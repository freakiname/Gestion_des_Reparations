package gestionReparation.metier;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import gestionReparation.dao.entities.Client;
import gestionReparation.dao.repositories.ClientRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class GestionClient {
	private ClientRepo cr;
	
	@Transactional
	public Client ajouterClient(Client clt) {
		return cr.save(clt);
	}
	
	@Transactional
	public void supprimerClient(String cin) {
		cr.deleteById(cin);
	}

	public Client chercherClient(String cin) {
		Optional<Client> clt = cr.findById(cin);
		if(clt.isPresent())
			return clt.get();
		else
			throw new RuntimeException("Client non trouver");
	}
	
	public List<Client> listerClients(){
		return cr.findAll();
	}
}
