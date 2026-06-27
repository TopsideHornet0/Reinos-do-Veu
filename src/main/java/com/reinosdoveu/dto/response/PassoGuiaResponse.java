package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PassoGuiaResponse {

    private int ordem;

    private String titulo;

    private String metodo;

    private String endpoint;

    private String bodyExemplo;

    private String explicacao;
}