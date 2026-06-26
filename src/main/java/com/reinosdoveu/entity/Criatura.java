package com.reinosdoveu.entity;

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
}