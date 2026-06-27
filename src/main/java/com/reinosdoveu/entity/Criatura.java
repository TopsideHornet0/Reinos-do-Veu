package com.reinosdoveu.entity;

import com.reinosdoveu.enums.Elemento;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Criatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private int nivelRecomendado;

    private int vidaMaxima;
    private int ataque;
    private int defesa;
    private int chanceAcerto;

    private int xpRecompensa;
    private int ouroRecompensa;

    @Enumerated(EnumType.STRING)
    private Elemento fraqueza;

    @Enumerated(EnumType.STRING)
    private Elemento resistencia;

    public Criatura(
            Long id,
            String nome,
            int nivelRecomendado,
            int vidaMaxima,
            int ataque,
            int defesa,
            int chanceAcerto,
            int xpRecompensa,
            int ouroRecompensa
    ) {
        this.id = id;
        this.nome = nome;
        this.nivelRecomendado = nivelRecomendado;
        this.vidaMaxima = vidaMaxima;
        this.ataque = ataque;
        this.defesa = defesa;
        this.chanceAcerto = chanceAcerto;
        this.xpRecompensa = xpRecompensa;
        this.ouroRecompensa = ouroRecompensa;
        this.fraqueza = Elemento.FISICO;
        this.resistencia = null;
    }
}