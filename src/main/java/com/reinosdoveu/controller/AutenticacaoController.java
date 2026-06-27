package com.reinosdoveu.controller;

import com.reinosdoveu.dto.request.LoginRequest;
import com.reinosdoveu.dto.response.LoginResponse;
import com.reinosdoveu.service.AutenticacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(
        name = "autenticacao-controller",
        description = "Endpoints de login do jogador. Base para a futura tela de login do front-end."
)
public class AutenticacaoController {

    private final AutenticacaoService autenticacaoService;

    public AutenticacaoController(AutenticacaoService autenticacaoService) {
        this.autenticacaoService = autenticacaoService;
    }

    @PostMapping("/login")
    @Operation(
            summary = "Realiza login do jogador",
            description = "Valida e-mail e senha de um jogador cadastrado e retorna os heróis vinculados. Ainda não gera token JWT."
    )
    public LoginResponse login(@RequestBody @Valid LoginRequest request) {
        return autenticacaoService.login(request);
    }
}