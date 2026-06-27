package com.reinosdoveu.controller;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.service.HeroiService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/herois")
public class HeroiController {

    private final HeroiService heroiService;

    public HeroiController(HeroiService heroiService) {
        this.heroiService = heroiService;
    }

    @PostMapping
    public HeroiResponse criar(@RequestBody @Valid HeroiRequest request) {
        return heroiService.criar(request);
    }

    @GetMapping
    public List<HeroiResponse> listar() {
        return heroiService.listar();
    }

    @PostMapping("/{heroiId}/descansar")
    public HeroiResponse descansar(@PathVariable Long heroiId) {
        return heroiService.descansar(heroiId);
    }
}