package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.CampanhaFluxoResponse;
import com.reinosdoveu.service.CampanhaFluxoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/campanha")
@Tag(
        name = "campanha-fluxo-controller",
        description = "Fluxo oficial da campanha: regiões, missões liberadas e caminho até Malakar."
)
public class CampanhaFluxoController {

    private final CampanhaFluxoService campanhaFluxoService;

    public CampanhaFluxoController(CampanhaFluxoService campanhaFluxoService) {
        this.campanhaFluxoService = campanhaFluxoService;
    }

    @GetMapping("/fluxo")
    @Operation(
            summary = "Mostra o fluxo atual da campanha do herói",
            description = "Retorna regiões concluídas, região atual, próxima missão e liberação da missão final contra Malakar."
    )
    public CampanhaFluxoResponse buscarFluxo(@RequestParam Long heroiId) {
        return campanhaFluxoService.buscarFluxo(heroiId);
    }
}