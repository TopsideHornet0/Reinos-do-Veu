package com.reinosdoveu.dto.response;

import com.reinosdoveu.enums.ClasseHeroi;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ClasseHeroiResponse {

    private ClasseHeroi classe;

    private String nomeExibicao;

    private String descricao;

    private String estiloDeJogo;

    private String atributoPrincipal;

    private String dificuldade;

    private boolean recomendadoParaIniciantes;
}