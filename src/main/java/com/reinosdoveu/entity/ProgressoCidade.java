package com.reinosdoveu.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProgressoCidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long heroiId;

    private Long cidadeId;

    private int missoesVencidas;

    private int missoesNecessarias;

    private boolean cidadeConcluida;
}