package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class VisualItemResponse {
    
    private String categoria;

    private String nome;

    private String funcaoNoJogo;

    private String descricaoVisual;

    private String corresPrincipais;

    private String elementosMarcantes;

    private String climaDaImagem;

    private String imagemSugerida;
}