package com.reinosdoveu.dto.response;

import com.reinosdoveu.entity.Jogador;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class JogadorResponse {

    private Long id;

    private String nome;

    private String email;

    private LocalDateTime criadoEm;

    private int totalHerois;

    public JogadorResponse(Jogador jogador) {
        this.id = jogador.getId();
        this.nome = jogador.getNome();
        this.email = jogador.getEmail();
        this.criadoEm = jogador.getCriadoEm();
        this.totalHerois = 0;
    }

    public JogadorResponse(Jogador jogador, int totalHerois) {
        this.id = jogador.getId();
        this.nome = jogador.getNome();
        this.email = jogador.getEmail();
        this.criadoEm = jogador.getCriadoEm();
        this.totalHerois = totalHerois;
    }
}