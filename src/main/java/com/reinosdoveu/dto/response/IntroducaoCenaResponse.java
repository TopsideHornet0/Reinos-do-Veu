package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class IntroducaoCenaResponse {

    private int ordem;

    private String tituloCena;

    private String textoNarracao;

    private String imagemSugerida;

    private String animacaoSugerida;

    private String somAmbiente;

    private int duracaoSegundos;
}