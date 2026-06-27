package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class IntroducaoJogoResponse {

    private String titulo;

    private String nomeReino;

    private String subtitulo;

    private String vilaoPrincipal;

    private String resumo;

    private String musicaTema;

    private List<IntroducaoCenaResponse> cenas;
}