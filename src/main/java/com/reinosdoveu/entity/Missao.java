package com.reinosdoveu.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Missao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Column(length = 1500)
    private String descricao;

    private Long cidadeId;
    private Long criaturaId;

    private int nivelRecomendado;
    private int xpRecompensa;
    private int ouroRecompensa;

    private boolean missaoFinal;

    private int ordemNaRegiao;

    private boolean chefeRegional;

    @Column(length = 1500)
    private String inimigosTexto;

    @Column(length = 2500)
    private String textoIntroducao;

    @Column(length = 2500)
    private String textoVitoria;

    @Column(length = 2500)
    private String textoDerrota;

    @Column(length = 2500)
    private String revelacaoHistoria;

    private String imagemSugerida;

    private String somAmbiente;

    @Column(length = 1500)
    private String finalBom;

    @Column(length = 1500)
    private String finalRuim;

    public Missao(
            Long id,
            String titulo,
            String descricao,
            Long cidadeId,
            Long criaturaId,
            int nivelRecomendado,
            int xpRecompensa,
            int ouroRecompensa,
            boolean missaoFinal,
            String finalBom,
            String finalRuim
    ) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.cidadeId = cidadeId;
        this.criaturaId = criaturaId;
        this.nivelRecomendado = nivelRecomendado;
        this.xpRecompensa = xpRecompensa;
        this.ouroRecompensa = ouroRecompensa;
        this.missaoFinal = missaoFinal;
        this.finalBom = finalBom;
        this.finalRuim = finalRuim;

        this.ordemNaRegiao = 0;
        this.chefeRegional = false;
        this.inimigosTexto = null;
        this.textoIntroducao = null;
        this.textoVitoria = null;
        this.textoDerrota = null;
        this.revelacaoHistoria = null;
        this.imagemSugerida = null;
        this.somAmbiente = null;
    }
}