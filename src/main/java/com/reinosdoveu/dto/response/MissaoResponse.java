package com.reinosdoveu.dto.response;

import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.entity.ProgressoMissao;
import com.reinosdoveu.enums.StatusProgressoMissao;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MissaoResponse {

    private Long id;

    private String titulo;

    private String descricao;

    private Long cidadeId;

    private String cidadeNome;

    private Long criaturaId;

    private String criaturaNome;

    private int nivelRecomendado;

    private int xpRecompensa;

    private int ouroRecompensa;

    private boolean missaoFinal;

    private String finalBom;

    private String finalRuim;

    private String statusProgresso;

    private boolean concluida;

    private boolean disponivel;

    private boolean bloqueada;

    private String motivoBloqueio;

    private int tentativas;

    private int vitorias;

    private int derrotas;

    public MissaoResponse(Missao missao, Cidade cidade, Criatura criatura) {
        this(missao, cidade, criatura, null);
    }

    public MissaoResponse(
            Missao missao,
            Cidade cidade,
            Criatura criatura,
            ProgressoMissao progressoMissao
    ) {
        this.id = missao.getId();

        this.titulo = missao.getTitulo();
        this.descricao = missao.getDescricao();

        this.cidadeId = cidade.getId();
        this.cidadeNome = cidade.getNome();

        this.criaturaId = criatura.getId();
        this.criaturaNome = criatura.getNome();

        this.nivelRecomendado = missao.getNivelRecomendado();
        this.xpRecompensa = missao.getXpRecompensa();
        this.ouroRecompensa = missao.getOuroRecompensa();

        this.missaoFinal = missao.isMissaoFinal();

        this.finalBom = missao.getFinalBom();
        this.finalRuim = missao.getFinalRuim();

        this.bloqueada = false;
        this.motivoBloqueio = null;

        if (progressoMissao != null) {
            this.statusProgresso = progressoMissao.getStatus().name();
            this.concluida = progressoMissao.getStatus() == StatusProgressoMissao.CONCLUIDA;
            this.disponivel = progressoMissao.getStatus() == StatusProgressoMissao.DISPONIVEL;
            this.tentativas = progressoMissao.getTentativas();
            this.vitorias = progressoMissao.getVitorias();
            this.derrotas = progressoMissao.getDerrotas();
        } else {
            this.statusProgresso = StatusProgressoMissao.DISPONIVEL.name();
            this.concluida = false;
            this.disponivel = true;
            this.tentativas = 0;
            this.vitorias = 0;
            this.derrotas = 0;
        }
    }
}