package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.HeroiSeasonResponse;
import com.reinosdoveu.service.HeroiSeasonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/herois")
@Tag(
        name = "herois-season-controller",
        description = "Heróis oficiais jogáveis da Season 1."
)
public class HeroiSeasonController {

    private final HeroiSeasonService heroiSeasonService;

    public HeroiSeasonController(HeroiSeasonService heroiSeasonService) {
        this.heroiSeasonService = heroiSeasonService;
    }

    @GetMapping("/season/1")
    @Operation(
            summary = "Lista os heróis oficiais da Season 1",
            description = "Retorna os 5 heróis jogáveis oficiais, suas armas iniciais, evolução de arma, estilo de jogo e imagem sugerida."
    )
    public List<HeroiSeasonResponse> listarHeroisSeasonUm() {
        return heroiSeasonService.listarHeroisSeasonUm();
    }
}