package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class VisualSeasonResponse {

    private int season;

    private String titulo;

    private String direcaoVisual;

    private String estiloGeral;

    private String interfaceDoJogo;

    private String formatoDasCenas;

    private List<VisualItemResponse> itensVisuais;
}