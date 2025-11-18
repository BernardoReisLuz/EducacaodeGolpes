package com.Antiscammer.Initiation.Controller;


import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Antiscammer.Initiation.Service.GameService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.ArrayList;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/game")
@CrossOrigin(origins = "*")

public  class GameController {
	private final GameService gameService ;
	
	public GameController(GameService gameService) {
		this.gameService = gameService;
		
	}
	
    private final List<Map<String,Object>> ranking = new ArrayList<>();
     private final List<Map<String,Object>> perguntas = List.of(
        Map.of("q","Você recebe uma mensagem dizendo que ganhou um prêmio, mas precisa pagar uma taxa.",
               "options", List.of("Pago a taxa.","Ignoro e bloqueio.","Envio meus dados."), "correct", 1),
        Map.of("q","Um e-mail do 'banco' pede para atualizar sua senha por um link.",
               "options", List.of("Clico no link.","Ligo no banco para confirmar.","Respondo o e-mail."), "correct", 1),
        Map.of("q","Uma loja desconhecida está vendendo celulares 80% mais baratos.",
               "options", List.of("Compro rápido.","Pesquiso a reputação.","Passo o cartão mesmo assim."), "correct", 1),
        Map.of("q","Um amigo pede dinheiro urgente, mas o perfil parece estranho.",
               "options", List.of("Envio o dinheiro.","Ligo para confirmar.","Respondo no chat."), "correct", 1),
        Map.of("q","Você recebe um QR Code para pagamento que não estava esperando.",
               "options", List.of("Pago sem pensar.","Confirmo a origem antes.","Peço outro QR Code."), "correct", 1)
    );

    @GetMapping("/perguntas")
     public List<Map<String,Object>> getPerguntas() {
        return perguntas;
    }

    @PostMapping("/pontuacao")
     public void salvarPontuacao(@RequestBody Map<String,Object> p) {
        ranking.add(p);
        ranking.sort((a,b) -> ((Integer)b.get("pontos")).compareTo((Integer)a.get("pontos")));
    }
    @GetMapping("/ranking")
     public List<Map<String,Object>> getRanking() {
        return ranking;
    }
   
    
    
    
    
    

}