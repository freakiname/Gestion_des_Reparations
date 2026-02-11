package gestionReparation.presentation;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import gestionReparation.dao.entities.Reparateur;
import gestionReparation.dao.entities.Reparation;
import gestionReparation.metier.GestionAppareil;
import gestionReparation.metier.GestionClient;
import gestionReparation.metier.GestionReparateur;
import gestionReparation.metier.GestionReparation;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
@AllArgsConstructor
@RequestMapping("/Reparateur")
public class ReparateurController {
	private GestionReparateur gr;
	private GestionReparation greparation;
	private GestionClient gc;
	private GestionAppareil ga;
	
	@GetMapping("/login")
	public String loginPage() {
		return "login_Reparateur";
	}
	
	@PostMapping("/login")
	public String confirmerLogin(@RequestParam String username, @RequestParam String password, HttpSession session) {
		int id = gr.loginCheck(username, password);
		if(id != 0) {
			Reparateur rep = gr.rechercherReparateur(id);
			session.setAttribute("repa", rep); // Store in session
			return "redirect:/Reparateur/dashboard";
		}
		else
			return "login_Reparateur";
	}
	
	@GetMapping("/dashboard")
	public String mainPage(HttpSession session, Model model) {
		Reparateur repa = (Reparateur) session.getAttribute("repa");
		if (repa != null) {
			model.addAttribute("repa", repa);

	     // Retrieve only Reparations associated with the logged-in Proprietaire
	        List<Reparation> listeReparation = greparation.listerReparationsParPersonne(repa.getId_p());

			model.addAttribute("listeReparation", listeReparation);
			model.addAttribute("reparation", new Reparation());

			return "reparateur_page";
		}
		else
			return "redirect:/Reparateur/login";	 
	}
	@PostMapping("/add_reparation")
	public String ajouterReparation(@ModelAttribute Reparation reparation,HttpSession session) {
		// associe la reparation au proprietaire active
		Reparateur repa = (Reparateur) session.getAttribute("repa");

		reparation.setRepa(repa);

		//la date de reparation courrant
		LocalDate aujourdhui = LocalDate.now();
		reparation.setDate_rep(aujourdhui);
		//donner la valeur par default de l'etat de l'appareil en cours
		reparation.getAppar().setEtat("en cours");
		//generate a suivi code(6 characteres)
		String code_suivi = UUID.randomUUID().toString().replaceAll("-", "").substring(0, 6);
		reparation.getAppar().setCode_suivi(code_suivi);



		gc.ajouterClient(reparation.getAppar().getClt()); // ajout de client

		ga.ajouterAppareil(reparation.getAppar()); // ajout d'appareil




		// Save the reparation
		greparation.ajouterReparation(reparation);

		return "redirect:/Reparateur/dashboard";
	}
	
	@PostMapping("/updateEtat")
	public String updateEtat(@RequestParam int idReparation, @RequestParam String etat) {
	    Reparation reparation = greparation.rechercherReparation(idReparation);
	    reparation.getAppar().setEtat(etat); // Update the appareil's état
	    greparation.ajouterReparation(reparation); // Save changes
	    return "redirect:/Reparateur/dashboard"; // Redirect back to the repair history page
	}
	
	
	
	

}
