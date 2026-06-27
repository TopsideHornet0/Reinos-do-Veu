package com.reinosdoveu.controller;

import com.reinosdoveu.dto.request.AcaoCombateRequest;
import com.reinosdoveu.dto.request.IniciarCombateRequest;
import com.reinosdoveu.dto.request.UsarHabilidadeRequest;
import com.reinosdoveu.dto.response.CombateEstadoResponse;
import com.reinosdoveu.dto.response.CombateResponse;
import com.reinosdoveu.service.CombateService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/combates")
public class CombateController {

    private final CombateService combateService;

    public CombateController(CombateService combateService) {
        this.combateService = combateService;
    }

    @PostMapping("/iniciar")
    public CombateResponse iniciar(@RequestBody @Valid IniciarCombateRequest request) {
        return combateService.iniciar(request);
    }

    @GetMapping("/{combateId}")
    public CombateEstadoResponse buscarEstado(@PathVariable Long combateId) {
        return combateService.buscarEstado(combateId);
    }

    @PostMapping("/{combateId}/acao")
    public CombateResponse executarAcao(
            @PathVariable Long combateId,
            @RequestBody @Valid AcaoCombateRequest request
    ) {
        return combateService.executarAcao(combateId, request);
    }

    @PostMapping("/{combateId}/habilidade")
    public CombateResponse usarHabilidade(
            @PathVariable Long combateId,
            @RequestBody @Valid UsarHabilidadeRequest request
    ) {
        return combateService.usarHabilidade(combateId, request);
    }
}