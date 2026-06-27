package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.SeasonMissoesResponse;
import com.reinosdoveu.dto.response.SeasonResumoResponse;
import com.reinosdoveu.service.SeasonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/season")
@Tag(
        name = "season-controller",
        description = "Endpoints com informações estruturadas das seasons, regiões e arcos principais do jogo."
)
public class SeasonController {

    private final SeasonService seasonService;

    public SeasonController(SeasonService seasonService) {
        this.seasonService = seasonService;
    }

    @GetMapping("/1")
    @Operation(
            summary = "Retorna o resumo oficial da Season 1",
            description = "Mostra o arco O Arauto da Primeira Fenda, as 8 regiões oficiais, chefes regionais, quantidade de missões e gancho para a Season 2."
    )
    public SeasonResumoResponse buscarSeasonUm() {
        return seasonService.buscarSeasonUm();
    }

    @GetMapping("/1/missoes")
    @Operation(
            summary = "Lista o roteiro oficial das missões da Season 1",
            description = "Retorna as 41 missões oficiais da Season 1, incluindo região, ordem, inimigos, chefes e revelação narrativa."
    )
    public SeasonMissoesResponse listarMissoesSeasonUm() {
        return seasonService.listarMissoesSeasonUm();
    }
}