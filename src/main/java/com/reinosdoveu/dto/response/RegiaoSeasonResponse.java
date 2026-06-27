package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class RegiaoSeasonResponse {

    private int ordem;

    private String nome;

    private String titulo;

    private String tema;

    private String descricao;

    private String efeitoDaCorupcao;

    private String chefeRegional;

    private List<String> inimigosPrincipais;

    private int quantidadeMissoes;
    
    }
