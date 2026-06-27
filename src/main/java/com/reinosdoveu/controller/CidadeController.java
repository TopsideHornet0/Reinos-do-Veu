package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.CidadeResponse;
import com.reinosdoveu.dto.response.MissaoResponse;
import com.reinosdoveu.service.CidadeService;
import com.reinosdoveu.service.MissaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cidades")
public class CidadeController {

    private final CidadeService cidadeService;
    private final MissaoService missaoService;

    public CidadeController(CidadeService cidadeService, MissaoService missaoService) {
        this.cidadeService = cidadeService;
        this.missaoService = missaoService;
    }

    @GetMapping
    public List<CidadeResponse> listar(@RequestParam(required = false) Long heroiId) {
        return cidadeService.listar(heroiId);
    }

    @GetMapping("/{cidadeId}/missoes")
    public List<MissaoResponse> listarMissoesDaCidade(
            @PathVariable Long cidadeId,
            @RequestParam(required = false) Long heroiId
    ) {
        return missaoService.listarPorCidade(cidadeId, heroiId);
    }
}