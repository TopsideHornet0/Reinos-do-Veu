package com.reinosdoveu.controller;

import com.reinosdoveu.dto.request.JogadorRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.dto.response.JogadorResponse;
import com.reinosdoveu.service.JogadorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jogadores")
@Tag(
        name = "jogador-controller",
        description = "Cadastro de jogadores e vínculo com heróis. Base para o futuro login do jogo."
)
public class JogadorController {

    private final JogadorService jogadorService;

    public JogadorController(JogadorService jogadorService) {
        this.jogadorService = jogadorService;
    }

    @PostMapping
    @Operation(
            summary = "Cria um jogador",
            description = "Cria a conta de jogador. Nesta fase, o login real ainda não substitui o admin/admin123 do Swagger."
    )
    public JogadorResponse criar(@RequestBody @Valid JogadorRequest request) {
        return jogadorService.criar(request);
    }

    @GetMapping
    @Operation(
            summary = "Lista jogadores",
            description = "Lista os jogadores cadastrados e mostra quantos heróis cada um possui."
    )
    public List<JogadorResponse> listar() {
        return jogadorService.listar();
    }

    @GetMapping("/{jogadorId}")
    @Operation(
            summary = "Busca jogador por ID",
            description = "Busca dados públicos de um jogador pelo ID."
    )
    public JogadorResponse buscarPorId(@PathVariable Long jogadorId) {
        return jogadorService.buscarPorId(jogadorId);
    }

    @GetMapping("/{jogadorId}/herois")
    @Operation(
            summary = "Lista heróis do jogador",
            description = "Retorna os heróis vinculados a um jogador específico."
    )
    public List<HeroiResponse> listarHeroisDoJogador(@PathVariable Long jogadorId) {
        return jogadorService.listarHeroisDoJogador(jogadorId);
    }
}