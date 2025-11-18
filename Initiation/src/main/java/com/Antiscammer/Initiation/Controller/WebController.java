package com.Antiscammer.Initiation.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.Antiscammer.Initiation.Service.GameService;

@Controller
public class WebController {
	private final GameService gameService;
	
	public WebController(GameService gameService) {
		this.gameService = gameService;
	}
	@GetMapping("/")
    public String index() {
        return "index"; // templates/index.html
    }

    @GetMapping("/ranking")
    public String rankingPage(Model model) {
        model.addAttribute("ranking", gameService.listar());
        return "ranking"; // templates/ranking.html
    }
}
