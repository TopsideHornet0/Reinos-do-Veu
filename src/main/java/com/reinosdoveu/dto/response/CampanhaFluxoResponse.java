package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class CampanhaFluxoResponse {

    private Long heroiId;

    private String nomeHeroi;

    private String season;

    private boolean campanhaFinalizada;

    private boolean missaoFinalDisponivel;

    private Long proximaMissaoId;

    private String proximaMissaoTitulo;

    private String proximaRegiao;

    private String mensagem;

    private List<RegiaoProgressoResponse> regioes;
}