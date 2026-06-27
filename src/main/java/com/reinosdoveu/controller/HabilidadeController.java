package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.HabilidadeResponse;
import com.reinosdoveu.service.HabilidadeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/herois")
public class HabilidadeController {

    private final HabilidadeService habilidadeService;

    public HabilidadeController(HabilidadeService habilidadeService) {
        this.habilidadeService = habilidadeService;
    }

    @GetMapping("/{heroiId}/habilidades")
    public List<HabilidadeResponse> listarHabilidadesDoHeroi(@PathVariable Long heroiId) {
        return habilidadeService.listarPorHeroi(heroiId);
    }
}