package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class HeroiSeasonResponse {

    private String codigo;

    private String nome;

    private String estiloDeJogo;

    private String descricao;

    private String armaInicial;

    private String evolucaoArma;

    private String funcaoNoGrupo;

    private String atributoPrincipal;

    private String dificuldade;

    private boolean recomendadoParaIniciantes;

    private String imagemSugerida;
}