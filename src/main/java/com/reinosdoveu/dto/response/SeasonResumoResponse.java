package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class SeasonResumoResponse {

    private int numero;

    private String titulo;

    private String subtitulo;

    private String mundo;

    private String vilaoPrincipal;

    private String chefeFinal;

    private String resumo;

    private int totalRegioes;

    private int totalMissoesPrincipais;

    private int totalChefesRegionais;

    private int totalMissoesFinais;

    private List<RegiaoSeasonResponse> regioes;

    private String ganchoProximaSeason;
}