package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.MissaoCenaResponse;
import com.reinosdoveu.service.MissaoCenaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/missoes")
@Tag(
        name = "missao-cena-controller",
        description = "Endpoints de cenas narrativas das missões."
)
public class MissaoCenaController {

    private final MissaoCenaService missaoCenaService;

    public MissaoCenaController(MissaoCenaService missaoCenaService) {
        this.missaoCenaService = missaoCenaService;
    }

    @GetMapping("/{missaoId}/cena")
    @Operation(
            summary = "Busca a cena narrativa de uma missão",
            description = "Retorna o texto de introdução, vitória ou derrota de uma missão, junto com imagem sugerida, som ambiente e próxima ação."
    )
    public MissaoCenaResponse buscarCena(
            @PathVariable Long missaoId,
            @RequestParam(required = false) String tipo
    ) {
        return missaoCenaService.buscarCena(missaoId, tipo);
    }
}