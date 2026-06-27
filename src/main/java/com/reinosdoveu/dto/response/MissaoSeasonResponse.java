package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class MissaoSeasonResponse {

    private int numero;

    private String titulo;

    private String regiao;

    private int ordemNaRegiao;

    private boolean chefeRegional;

    private boolean missaoFinal;

    private String chefe;

    private String inimigos;

    private String descricao;

    private String revelacaoHistoria;
}