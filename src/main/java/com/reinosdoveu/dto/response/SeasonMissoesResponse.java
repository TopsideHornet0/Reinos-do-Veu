package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class SeasonMissoesResponse {

    private int season;

    private String tituloSeason;

    private String mundo;

    private int totalMissoes;

    private String estrutura;

    private List<MissaoSeasonResponse> missoes;
}