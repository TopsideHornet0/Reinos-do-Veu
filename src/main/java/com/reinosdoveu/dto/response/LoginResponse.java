package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {

    private boolean autenticado;

    private JogadorResponse jogador;

    private List<HeroiResponse> herois;

    private String mensagem;
}