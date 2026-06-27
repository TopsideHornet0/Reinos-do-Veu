package com.reinosdoveu.controller;

import com.reinosdoveu.dto.response.ClasseHeroiResponse;
import com.reinosdoveu.service.ClasseHeroiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/herois")
@Tag(
        name = "classes-heroi-controller",
        description = "Explica as classes disponíveis para criação de heróis."
)
public class ClasseHeroiController {

    private final ClasseHeroiService classeHeroiService;

    public ClasseHeroiController(ClasseHeroiService classeHeroiService) {
        this.classeHeroiService = classeHeroiService;
    }

    @GetMapping("/classes")
    @Operation(
            summary = "Lista as classes disponíveis",
            description = "Use este endpoint antes de criar um herói. Ele explica cada classe, estilo de jogo, dificuldade e recomendação para iniciantes."
    )
    public List<ClasseHeroiResponse> listarClasses() {
        return classeHeroiService.listarClasses();
    }
}