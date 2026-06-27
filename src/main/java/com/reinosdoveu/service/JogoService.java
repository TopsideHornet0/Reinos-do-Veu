package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.CampanhaStatusResponse;
import com.reinosdoveu.dto.response.CombateEstadoResponse;
import com.reinosdoveu.dto.response.HabilidadeResponse;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.dto.response.JogoResumoResponse;
import com.reinosdoveu.dto.response.MissaoResponse;
import com.reinosdoveu.entity.Combate;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.enums.StatusCombate;
import com.reinosdoveu.repository.CombateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JogoService {

    private final HeroiService heroiService;
    private final CampanhaService campanhaService;
    private final MissaoService missaoService;
    private final HabilidadeService habilidadeService;
    private final CombateService combateService;
    private final CombateRepository combateRepository;

    public JogoService(
            HeroiService heroiService,
            CampanhaService campanhaService,
            MissaoService missaoService,
            HabilidadeService habilidadeService,
            CombateService combateService,
            CombateRepository combateRepository
    ) {
        this.heroiService = heroiService;
        this.campanhaService = campanhaService;
        this.missaoService = missaoService;
        this.habilidadeService = habilidadeService;
        this.combateService = combateService;
        this.combateRepository = combateRepository;
    }

    public JogoResumoResponse buscarResumo(Long heroiId) {
        Heroi heroiEntidade = heroiService.buscarEntidadePorId(heroiId);

        HeroiResponse heroi = new HeroiResponse(heroiEntidade);

        CampanhaStatusResponse campanha = campanhaService.buscarStatus(heroiId);

        List<MissaoResponse> missoesDisponiveis = missaoService.listarDisponiveisDoHeroi(heroiId);

        List<HabilidadeResponse> habilidades = habilidadeService.listarPorHeroi(heroiId);

        CombateEstadoResponse combateEmAndamento = buscarCombateEmAndamento(heroiId);

        String mensagem = montarMensagemResumo(
                campanha,
                missoesDisponiveis,
                combateEmAndamento
        );

        return new JogoResumoResponse(
                heroi,
                campanha,
                missoesDisponiveis,
                habilidades,
                combateEmAndamento,
                mensagem
        );
    }

    private CombateEstadoResponse buscarCombateEmAndamento(Long heroiId) {
        return combateRepository
                .findFirstByHeroiIdAndStatusOrderByIdDesc(heroiId, StatusCombate.EM_ANDAMENTO)
                .map(Combate::getId)
                .map(combateService::buscarEstado)
                .orElse(null);
    }

    private String montarMensagemResumo(
            CampanhaStatusResponse campanha,
            List<MissaoResponse> missoesDisponiveis,
            CombateEstadoResponse combateEmAndamento
    ) {
        if (combateEmAndamento != null) {
            return "Existe um combate em andamento. Continue a batalha antes de iniciar outra missão.";
        }

        if (campanha.isCampanhaFinalizada()) {
            return "Campanha finalizada. O reino foi libertado do Véu.";
        }

        if (missoesDisponiveis == null || missoesDisponiveis.isEmpty()) {
            return "Nenhuma missão disponível no momento. Verifique o status da campanha.";
        }

        return "Resumo carregado. Escolha uma missão disponível para continuar sua jornada.";
    }
}