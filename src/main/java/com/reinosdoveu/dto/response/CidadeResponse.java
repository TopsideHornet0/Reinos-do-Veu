package com.reinosdoveu.dto.response;

import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.ProgressoCidade;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CidadeResponse {

    private Long id;

    private String nome;

    private String descricao;

    private int nivelMinimo;

    private int dificuldade;

    private boolean desbloqueada;

    private int missoesVencidas;

    private int missoesNecessarias;

    private boolean concluida;

    public CidadeResponse(Cidade cidade, boolean desbloqueada) {
        this(cidade, desbloqueada, null);
    }

    public CidadeResponse(Cidade cidade, boolean desbloqueada, ProgressoCidade progressoCidade) {
        this.id = cidade.getId();
        this.nome = cidade.getNome();
        this.descricao = cidade.getDescricao();
        this.nivelMinimo = cidade.getNivelMinimo();
        this.dificuldade = cidade.getDificuldade();
        this.desbloqueada = desbloqueada;

        if (progressoCidade != null) {
            this.missoesVencidas = progressoCidade.getMissoesVencidas();
            this.missoesNecessarias = progressoCidade.getMissoesNecessarias();
            this.concluida = progressoCidade.isCidadeConcluida();
        } else {
            this.missoesVencidas = 0;
            this.missoesNecessarias = 5;
            this.concluida = false;
        }
    }
}