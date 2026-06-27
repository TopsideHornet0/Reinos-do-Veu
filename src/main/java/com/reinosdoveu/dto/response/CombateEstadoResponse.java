package com.reinosdoveu.dto.response;

import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.enums.StatusCombate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CombateEstadoResponse {

    private Long combateId;

    private Long heroiId;
    private String nomeHeroi;
    private ClasseHeroi classeHeroi;
    private int nivelHeroi;

    private int vidaMaximaHeroi;
    private int vidaAtualHeroi;

    private int manaMaximaHeroi;
    private int manaAtualHeroi;

    private Long criaturaId;
    private String nomeCriatura;

    private int vidaMaximaCriatura;
    private int vidaAtualCriatura;

    private Long cidadeId;
    private Long missaoId;

    private int turnoAtual;
    private int turnosMaximos;

    private StatusCombate status;

    private List<HabilidadeResponse> habilidadesDisponiveis;

    private String mensagem;
}