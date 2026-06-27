package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class MissaoCenaResponse {

    private Long missaoId;

    private String tituloMissao;

    private String regiao;

    private int ordemNaRegiao;

    private boolean chefeRegional;

    private boolean missaoFinal;

    private String tipoCena;

    private String texto;

    private String inimigosTexto;

    private String revelacaoHistoria;

    private String imagemSugerida;

    private String somAmbiente;

    private String proximaAcao;
}