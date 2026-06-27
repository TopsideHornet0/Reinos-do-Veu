package com.reinosdoveu.dto.response;

import com.reinosdoveu.entity.Habilidade;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.enums.Elemento;
import com.reinosdoveu.enums.TipoHabilidade;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HabilidadeResponse {

    private Long id;

    private String nome;

    private String descricao;

    private ClasseHeroi classePermitida;

    private TipoHabilidade tipo;

    private Elemento elemento;

    private int poder;

    private int custoMana;

    private int chanceAcerto;

    private String animacao;

    private String som;

    public HabilidadeResponse(Habilidade habilidade) {
        this.id = habilidade.getId();
        this.nome = habilidade.getNome();
        this.descricao = habilidade.getDescricao();
        this.classePermitida = habilidade.getClassePermitida();
        this.tipo = habilidade.getTipo();
        this.elemento = habilidade.getElemento();
        this.poder = habilidade.getPoder();
        this.custoMana = habilidade.getCustoMana();
        this.chanceAcerto = habilidade.getChanceAcerto();
        this.animacao = habilidade.getAnimacao();
        this.som = habilidade.getSom();
    }
}