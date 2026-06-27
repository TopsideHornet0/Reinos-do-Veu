package com.reinosdoveu.entity;

import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.enums.Elemento;
import com.reinosdoveu.enums.TipoHabilidade;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Habilidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(length = 1000)
    private String descricao;

    @Enumerated(EnumType.STRING)
    private ClasseHeroi classePermitida;

    @Enumerated(EnumType.STRING)
    private TipoHabilidade tipo;

    @Enumerated(EnumType.STRING)
    private Elemento elemento;

    private int poder;

    private int custoMana;

    private int chanceAcerto;

    private String animacao;

    private String som;
}