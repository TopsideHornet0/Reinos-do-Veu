package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.CriaturaResponse;
import com.reinosdoveu.service.CriaturaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/criaturas")
public class CriaturaController {

    private final CriaturaService criaturaService;

    public CriaturaController(CriaturaService criaturaService) {
        this.criaturaService = criaturaService;
    }

    @GetMapping
    public List<CriaturaResponse> listar() {
        return criaturaService.listar();
    }
}