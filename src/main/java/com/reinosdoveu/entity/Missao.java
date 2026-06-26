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

    @Column(length = 1500)
    private String finalBom;

    @Column(length = 1500)
    private String finalRuim;
}