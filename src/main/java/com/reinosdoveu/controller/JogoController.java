package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.JogoResumoResponse;
import com.reinosdoveu.service.JogoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jogo")
@Tag(
        name = "jogo-controller",
        description = "Endpoints principais para o futuro front-end do jogo."
)
public class JogoController {

    private final JogoService jogoService;

    public JogoController(JogoService jogoService) {
        this.jogoService = jogoService;
    }

    @GetMapping("/resumo")
    @Operation(
            summary = "Carrega o resumo geral do jogo para um herói",
            description = "Use este endpoint depois do login ou depois da criação do herói. Ele retorna herói, campanha, missões disponíveis, habilidades e combate em andamento."
    )
    public JogoResumoResponse buscarResumo(@RequestParam Long heroiId) {
        return jogoService.buscarResumo(heroiId);
    }
}