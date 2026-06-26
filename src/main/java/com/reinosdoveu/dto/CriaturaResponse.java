package com.reinosdoveu.dto;

import com.reinosdoveu.entity.Criatura;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CriaturaResponse {

    private Long id;
    private String nome;
    private int nivelRecomendado;
    private int vidaMaxima;
    private int ataque;
    private int defesa;
    private int chanceAcerto;
    private int xpRecompensa;
    private int ouroRecompensa;

    public CriaturaResponse(Criatura criatura) {
        this.id = criatura.getId();
        this.nome = criatura.getNome();
        this.nivelRecomendado = criatura.getNivelRecomendado();
        this.vidaMaxima = criatura.getVidaMaxima();
        this.ataque = criatura.getAtaque();
        this.defesa = criatura.getDefesa();
        this.chanceAcerto = criatura.getChanceAcerto();
        this.xpRecompensa = criatura.getXpRecompensa();
        this.ouroRecompensa = criatura.getOuroRecompensa();
    }
}