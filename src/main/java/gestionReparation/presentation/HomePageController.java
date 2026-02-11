package gestionReparation.presentation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Controller
public class HomePageController {
	@GetMapping("/")
	public String showHomePage() {
		return "home";
	}

}
