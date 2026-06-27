package com.reinosdoveu.entity;

import com.reinosdoveu.enums.ClasseHeroi;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Heroi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long jogadorId;

    private String nome;

    @Enumerated(EnumType.STRING)
    private ClasseHeroi classe;

    private int nivel;
    private int xp;
    private int ouro;

    private int vidaMaxima;
    private int vidaAtual;

    private int manaMaxima;
    private int manaAtual;

    private int forca;
    private int agilidade;
    private int inteligencia;
    private int carisma;
    private int defesa;

    private int poderMagico;
    private int resistenciaMagica;

    private String armaAtual;

    private int estagioArma;

    @Column(length = 1000)
    private String evolucaoArma;

    private String imagemSugerida;
}