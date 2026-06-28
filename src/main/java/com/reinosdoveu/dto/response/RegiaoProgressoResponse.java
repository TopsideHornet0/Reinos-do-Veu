package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RegiaoProgressoResponse {

    private int ordem;

    private Long regiaoId;

    private String nome;

    private boolean desbloqueada;

    private boolean atual;

    private boolean concluida;

    private int missoesConcluidas;

    private int totalMissoes;

    private boolean chefeRegionalConcluido;

    private String mensagem;
}