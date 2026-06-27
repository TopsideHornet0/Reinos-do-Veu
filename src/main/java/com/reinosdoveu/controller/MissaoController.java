package com.reinosdoveu.controller;

import com.reinosdoveu.dto.CombateResponse;
import com.reinosdoveu.dto.IniciarMissaoRequest;
import com.reinosdoveu.dto.MissaoResponse;
import com.reinosdoveu.service.MissaoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/missoes")
public class MissaoController {

    private final MissaoService missaoService;

    public MissaoController(MissaoService missaoService) {
        this.missaoService = missaoService;
    }

    @GetMapping("/{missaoId}")
    public MissaoResponse buscarPorId(
            @PathVariable Long missaoId,
            @RequestParam(required = false) Long heroiId
    ) {
        return missaoService.buscarPorId(missaoId, heroiId);
    }

    @PostMapping("/{missaoId}/iniciar-combate")
    public CombateResponse iniciarCombateDaMissao(
            @PathVariable Long missaoId,
            @RequestBody @Valid IniciarMissaoRequest request
    ) {
        return missaoService.iniciarCombateDaMissao(missaoId, request);
    }
}