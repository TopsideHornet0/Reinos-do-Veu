package com.reinosdoveu.dto.response;

import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.enums.ClasseHeroi;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HeroiResponse {

    private Long id;
    private Long jogadorId;
    private String nome;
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
    private String evolucaoArma;
    private String imagemSugerida;

    public HeroiResponse(Heroi heroi) {
        this.id = heroi.getId();
        this.jogadorId = heroi.getJogadorId();
        this.nome = heroi.getNome();
        this.classe = heroi.getClasse();
        this.nivel = heroi.getNivel();
        this.xp = heroi.getXp();
        this.ouro = heroi.getOuro();
        this.vidaMaxima = heroi.getVidaMaxima();
        this.vidaAtual = heroi.getVidaAtual();
        this.manaMaxima = heroi.getManaMaxima();
        this.manaAtual = heroi.getManaAtual();
        this.forca = heroi.getForca();
        this.agilidade = heroi.getAgilidade();
        this.inteligencia = heroi.getInteligencia();
        this.carisma = heroi.getCarisma();
        this.defesa = heroi.getDefesa();
        this.poderMagico = heroi.getPoderMagico();
        this.resistenciaMagica = heroi.getResistenciaMagica();
        this.armaAtual = heroi.getArmaAtual();
        this.estagioArma = heroi.getEstagioArma();
        this.evolucaoArma = heroi.getEvolucaoArma();
        this.imagemSugerida = heroi.getImagemSugerida();
    }
}