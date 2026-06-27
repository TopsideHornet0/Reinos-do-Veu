package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ProgressoResultadoResponse {

    private String mensagemProgresso;

    private int missoesVencidas;

    private int missoesNecessarias;

    private boolean cidadeConcluida;

    private Long proximaCidadeId;

    private String proximaCidadeLiberada;
}