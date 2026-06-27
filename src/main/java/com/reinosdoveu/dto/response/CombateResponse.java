package com.reinosdoveu.dto.response;

import com.reinosdoveu.entity.Combate;
import com.reinosdoveu.enums.Elemento;
import com.reinosdoveu.enums.StatusCombate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CombateResponse {

    private Long combateId;

    private Long cidadeId;

    private Long missaoId;

    private String heroi;

    private String criatura;

    private int vidaHeroi;

    private int vidaCriatura;

    private int manaHeroi;

    private int turnoAtual;

    private int turnosMaximos;

    private StatusCombate status;

    private String mensagem;

    private int xpGanho;

    private int ouroGanho;

    private int nivelHeroi;

    private String habilidadeUsada;

    private Elemento elemento;

    private String animacao;

    private String som;

    private String mensagemProgresso;

    private int missoesVencidas;

    private int missoesNecessarias;

    private boolean cidadeConcluida;

    private Long proximaCidadeId;

    private String proximaCidadeLiberada;

    public CombateResponse(
            Combate combate,
            String mensagem,
            int xpGanho,
            int ouroGanho,
            int nivelHeroi
    ) {
        this(combate, mensagem, xpGanho, ouroGanho, nivelHeroi, null);
    }

    public CombateResponse(
            Combate combate,
            String mensagem,
            int xpGanho,
            int ouroGanho,
            int nivelHeroi,
            ProgressoResultadoResponse progresso
    ) {
        this.combateId = combate.getId();
        this.cidadeId = combate.getCidadeId();
        this.missaoId = combate.getMissaoId();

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

        if (progresso != null) {
            this.mensagemProgresso = progresso.getMensagemProgresso();
            this.missoesVencidas = progresso.getMissoesVencidas();
            this.missoesNecessarias = progresso.getMissoesNecessarias();
            this.cidadeConcluida = progresso.isCidadeConcluida();
            this.proximaCidadeId = progresso.getProximaCidadeId();
            this.proximaCidadeLiberada = progresso.getProximaCidadeLiberada();
        }
    }
}