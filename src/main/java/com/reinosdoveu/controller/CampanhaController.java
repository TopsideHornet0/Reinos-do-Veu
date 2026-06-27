package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.CampanhaStatusResponse;
import com.reinosdoveu.service.CampanhaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/campanha")
public class CampanhaController {

    private final CampanhaService campanhaService;

    public CampanhaController(CampanhaService campanhaService) {
        this.campanhaService = campanhaService;
    }

    @GetMapping("/status")
    public CampanhaStatusResponse buscarStatus(@RequestParam Long heroiId) {
        return campanhaService.buscarStatus(heroiId);
    }
}