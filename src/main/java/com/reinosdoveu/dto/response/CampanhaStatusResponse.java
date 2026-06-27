package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CampanhaStatusResponse {

    private Long heroiId;
    private String nomeHeroi;
    private int nivelHeroi;

    private Long cidadeAtualId;
    private String cidadeAtualNome;

    private int missoesVencidas;
    private int missoesNecessarias;
    private boolean cidadeConcluida;

    private Long proximaMissaoId;
    private String proximaMissaoTitulo;

    private Long proximaCidadeId;
    private String proximaCidadeNome;

    private boolean campanhaFinalizada;

    private String mensagem;
}