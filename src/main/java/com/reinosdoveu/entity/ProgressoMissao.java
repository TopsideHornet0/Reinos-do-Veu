package com.reinosdoveu.entity;

import com.reinosdoveu.enums.StatusProgressoMissao;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProgressoMissao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long heroiId;

    private Long cidadeId;

    private Long missaoId;

    @Enumerated(EnumType.STRING)
    private StatusProgressoMissao status;

    private int tentativas;

    private int vitorias;

    private int derrotas;
}