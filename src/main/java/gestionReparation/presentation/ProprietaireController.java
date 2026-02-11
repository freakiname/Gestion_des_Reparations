package gestionReparation.presentation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import gestionReparation.dao.entities.Proprietaire;
import gestionReparation.dao.entities.Reparateur;
import gestionReparation.dao.entities.Reparation;
import gestionReparation.metier.GestionAppareil;
import gestionReparation.metier.GestionClient;
import gestionReparation.metier.GestionProprietaire;
import gestionReparation.metier.GestionReparateur;
import gestionReparation.metier.GestionReparation;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
@RequestMapping("/Proprietaire")
public class ProprietaireController {
	private GestionProprietaire gp;
	private GestionReparateur gr;
	private GestionReparation greparation;
	private GestionClient gc;
	private GestionAppareil ga;


	@GetMapping("/register")
	public String registrationPage(Model model) {
		model.addAttribute("proprie", new Proprietaire());
		return "registration_Proprietaire";
	}
	@PostMapping("/register")
	public String ajouterProprietaire(@ModelAttribute Proprietaire proprie) {
		proprie.setCommission(100);
		gp.ajouterProprietaire(proprie);
		return "redirect:/Proprietaire/login";
	}

	@GetMapping("/login")
	public String loginPage() {
		return "login_Proprietaire";
	}

	@PostMapping("/login")
	public String confirmerLogin(@RequestParam String email, @RequestParam String password, HttpSession session) {
		int id = gp.loginCheck(email, password);
		if(id != 0) {
			Proprietaire proprie = gp.rechercherProprietaire(id);
			session.setAttribute("proprie", proprie); // Store in session
			return "redirect:/Proprietaire/dashboard";
		}
		else
			return "login_Proprietaire";
	}

	@GetMapping("/dashboard")
	public String MainPage(HttpSession session, Model model) {
		Proprietaire proprie = (Proprietaire) session.getAttribute("proprie");
		if (proprie != null) {
			model.addAttribute("proprie", proprie);

			//liste des reparateur associe au proprietaire active
	        List<Reparateur> listeReparateur = gr.listerReparateursParProprietaire(proprie.getId_p());
	      //liste des reparation pour le proprietaire active
	        List<Reparation> listeReparation = greparation.listerReparationsParPersonne(proprie.getId_p());
	     //ajouter chaque reparation de reparateur associe au proprietaire au dashboard
	        List<Reparation> listeReparationAssocie = new ArrayList<Reparation>();
	        for (Reparateur reparateur : listeReparateur) {
	             listeReparationAssocie.addAll(reparateur.getReparations());
	        }
			model.addAttribute("listeReparateur", listeReparateur);
			model.addAttribute("listeReparation", listeReparation);
			model.addAttribute("listeReparationAssocie",listeReparationAssocie);
			model.addAttribute("reparateur",new Reparateur());
			model.addAttribute("reparation", new Reparation());

			return "proprietaire_page";
		}
		else
			return "redirect:/Proprietaire/login";	    
	}

	@PostMapping("/add_reparateur")
	public String ajouterReparateur(@ModelAttribute Reparateur rep,HttpSession session) {
		Proprietaire proprie = (Proprietaire) session.getAttribute("proprie");
		rep.setProprie(proprie);
		rep.setUsername(rep.getNom() + "." + rep.getPrenom());
		proprie.getReparateurs().add(rep);
		gr.ajouterReparateur(rep);
		return "redirect:/Proprietaire/dashboard";
	}


	@GetMapping("/editer_rep/{id}")
	public String modifierReparateurPage(@PathVariable("id") int id, Model model) {
		Reparateur rep =gr.rechercherReparateur(id);
		model.addAttribute("rep", rep);
		return "edit_Reparateur";
	}

	@PostMapping("/update_rep")
	public String modifierReparateur(@ModelAttribute Reparateur rep) {
		gr.modifierReparateur(rep);
		return "redirect:/Proprietaire/dashboard";
	}

	@GetMapping("/supprimer_rep/{id}")
	public String supprimerReparateur(@PathVariable("id") int id) {
		gr.supprimerReparateur(id);
		return "redirect:/Proprietaire/dashboard";
	}

	@PostMapping("/add_reparation")
	public String ajouterReparation(@ModelAttribute Reparation reparation,HttpSession session) {
		// associe la reparation au proprietaire active
		Proprietaire proprie = (Proprietaire) session.getAttribute("proprie");

		reparation.setRepa(proprie);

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

		return "redirect:/Proprietaire/dashboard";
	}
	@GetMapping("/editer_reparation/{id}")
	public String modifierReparationPage(@PathVariable("id") int id, Model model) {
		Reparation rep =greparation.rechercherReparation(id);
		model.addAttribute("rep", rep);
		return "edit_Reparation";
	}

	@PostMapping("/update_reparation")
	public String modifierReparation(@ModelAttribute Reparation rep) {
		greparation.modifierReparation(rep);
		return "redirect:/Proprietaire/dashboard";
	}
	
	@PostMapping("/updateEtat")
	public String updateEtat(@RequestParam int idReparation, @RequestParam String etat) {
	    Reparation reparation = greparation.rechercherReparation(idReparation);
	    reparation.getAppar().setEtat(etat); // Update the appareil's état
	    greparation.ajouterReparation(reparation); // Save changes
	    return "redirect:/Proprietaire/dashboard"; // Redirect back to the repair history page
	}


	@GetMapping("/Proprietaire/filterRecette")
	@ResponseBody
	public Map<String, Object> filterRecette(@RequestParam(required = false) Integer year,
			@RequestParam(required = false) Integer month,
			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate day) {
		List<Reparation> reparations = greparation.filterReparationsByDate(year, month, day);

		if (reparations.isEmpty()) {
			System.out.println("⚠ No reparations found for selected filters!");
		}

		double totalRecette = reparations.stream()
				.mapToDouble(rep -> (rep.getRepa().getCommission() / 100) * rep.getCout())
				.sum();

		Map<String, Object> response = new HashMap<>();
		response.put("reparations", reparations);
		response.put("totalRecette", totalRecette);

		return response;
	}

	@GetMapping("/supprimer-compte/{id}")
	public String supprimerProprietaire(@PathVariable("id") int id) {
		gp.supprimerProprietaire(id);
		return "redirect:/";
	}


}
