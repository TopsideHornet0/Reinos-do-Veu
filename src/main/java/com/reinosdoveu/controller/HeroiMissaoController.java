package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.MissaoResponse;
import com.reinosdoveu.service.MissaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/herois")
public class HeroiMissaoController {

    private final MissaoService missaoService;

    public HeroiMissaoController(MissaoService missaoService) {
        this.missaoService = missaoService;
    }

    @GetMapping("/{heroiId}/missoes-disponiveis")
    public List<MissaoResponse> listarMissoesDisponiveis(@PathVariable Long heroiId) {
        return missaoService.listarDisponiveisDoHeroi(heroiId);
    }
}