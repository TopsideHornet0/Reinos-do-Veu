package com.reinosdoveu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class JogoResumoResponse {

    private HeroiResponse heroi;

    private CampanhaStatusResponse campanha;

    private List<MissaoResponse> missoesDisponiveis;

    private List<HabilidadeResponse> habilidades;

    private CombateEstadoResponse combateEmAndamento;

    private String mensagem;
}