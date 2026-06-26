package com.reinosdoveu.dto;

import com.reinosdoveu.entity.Combate;
import com.reinosdoveu.enums.StatusCombate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CombateResponse {

    private Long combateId;

    private String heroi;
    private String criatura;

    private int vidaHeroi;
    private int vidaCriatura;

    private int turnoAtual;
    private int turnosMaximos;

    private StatusCombate status;

    private String mensagem;

    private int xpGanho;
    private int ouroGanho;
    private int nivelHeroi;

    public CombateResponse(Combate combate, String mensagem, int xpGanho, int ouroGanho, int nivelHeroi) {
        this.combateId = combate.getId();
        this.heroi = combate.getNomeHeroi();
        this.criatura = combate.getNomeCriatura();
        this.vidaHeroi = combate.getVidaHeroi();
        this.vidaCriatura = combate.getVidaCriatura();
        this.turnoAtual = combate.getTurnoAtual();
        this.turnosMaximos = combate.getTurnosMaximos();
        this.status = combate.getStatus();
        this.mensagem = mensagem;
        this.xpGanho = xpGanho;
        this.ouroGanho = ouroGanho;
        this.nivelHeroi = nivelHeroi;
    }
}