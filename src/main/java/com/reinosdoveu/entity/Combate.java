package com.reinosdoveu.entity;

import com.reinosdoveu.enums.StatusCombate;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Combate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long heroiId;

    private Long criaturaId;

    private Long cidadeId;

    private Long missaoId;

    private String nomeHeroi;

    private String nomeCriatura;

    private int vidaHeroi;

    private int vidaCriatura;

    private int turnoAtual;

    private int turnosMaximos;

    @Enumerated(EnumType.STRING)
    private StatusCombate status;
}