package gestionReparation.presentation;


import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import gestionReparation.dao.entities.Appareil;
import gestionReparation.dao.entities.Reparation;
import gestionReparation.metier.GestionReparation;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class ClientController {
	private GestionReparation gestionReparation;
    
    @GetMapping("/suivi-etat")
    public String deviceInfoPage() {
    	return "Suivi_etat";
    }
	
    @GetMapping("/suivi-etat/getDevice")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getDeviceInfo(@RequestParam String code) {
        // Find reparation by code_suivi
        Reparation reparation = gestionReparation.findByCodeSuivi(code);

        if (reparation == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Code introuvable"));
        }

        // Get the associated Appareil
        Appareil appareil = reparation.getAppar();

        // Construct JSON response
        Map<String, Object> response = new HashMap<>();
        response.put("type", appareil.getType());
        response.put("marque", appareil.getMarque());
        response.put("model", appareil.getModel());
        response.put("code_suivi", appareil.getCode_suivi());
        response.put("date_depot", reparation.getDate_rep());
        response.put("etat", appareil.getEtat()); // Assuming status exists in Reparation
        response.put("montant", reparation.getCout() - reparation.getAvance());

        return ResponseEntity.ok(response);
    }

}
