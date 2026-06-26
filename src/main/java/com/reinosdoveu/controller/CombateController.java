package com.reinosdoveu.controller;

import com.reinosdoveu.dto.AcaoCombateRequest;
import com.reinosdoveu.dto.CombateResponse;
import com.reinosdoveu.dto.IniciarCombateRequest;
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

    @PostMapping("/{combateId}/acao")
    public CombateResponse executarAcao(
            @PathVariable Long combateId,
            @RequestBody @Valid AcaoCombateRequest request
    ) {
        return combateService.executarAcao(combateId, request);
    }
}