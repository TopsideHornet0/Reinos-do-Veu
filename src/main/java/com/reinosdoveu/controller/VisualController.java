package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.VisualSeasonResponse;
import com.reinosdoveu.service.VisualService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/visual")
@Tag(
        name = "visual-controller",
        description = "Guia visual da Season 1: heróis, regiões, chefes, inimigos e direção de arte."
)
public class VisualController {

    private final VisualService visualService;

    public VisualController(VisualService visualService) {
        this.visualService = visualService;
    }

    @GetMapping("/season/1")
    @Operation(
            summary = "Retorna a bíblia visual da Season 1",
            description = "Lista heróis, regiões, chefes, inimigos e direção visual para o futuro front-end e geração de artes."
    )
    public VisualSeasonResponse buscarVisualSeasonUm() {
        return visualService.buscarVisualSeasonUm();
    }
}