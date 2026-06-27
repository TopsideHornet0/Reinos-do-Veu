package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class GuiaApiResponse {

    private String titulo;

    private String descricao;

    private String usuarioSwagger;

    private String senhaSwagger;

    private List<PassoGuiaResponse> passos;
}