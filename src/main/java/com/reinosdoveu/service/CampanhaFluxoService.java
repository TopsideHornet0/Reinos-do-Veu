package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.CampanhaFluxoResponse;
import com.reinosdoveu.dto.response.RegiaoProgressoResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.enums.StatusProgressoMissao;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.MissaoRepository;
import com.reinosdoveu.repository.ProgressoMissaoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class CampanhaFluxoService {

    private final HeroiService heroiService;
    private final CidadeRepository cidadeRepository;
    private final MissaoRepository missaoRepository;
    private final ProgressoMissaoRepository progressoMissaoRepository;

    public CampanhaFluxoService(
            HeroiService heroiService,
            CidadeRepository cidadeRepository,
            MissaoRepository missaoRepository,
            ProgressoMissaoRepository progressoMissaoRepository
    ) {
        this.heroiService = heroiService;
        this.cidadeRepository = cidadeRepository;
        this.missaoRepository = missaoRepository;
        this.progressoMissaoRepository = progressoMissaoRepository;
    }

    public CampanhaFluxoResponse buscarFluxo(Long heroiId) {
        Heroi heroi = heroiService.buscarEntidadePorId(heroiId);

        List<Cidade> regioes = cidadeRepository.findAllByOrderByNivelMinimoAsc();

        List<RegiaoProgressoResponse> progressoRegioes = new ArrayList<>();

        boolean regiaoAnteriorConcluida = true;
        boolean encontrouRegiaoAtual = false;

        Missao proximaMissao = null;
        String proximaRegiao = null;

        for (int i = 0; i < regioes.size(); i++) {
            Cidade regiao = regioes.get(i);

            List<Missao> missoesDaRegiao = buscarMissoesPrincipaisDaRegiao(regiao.getId());

            int totalMissoes = missoesDaRegiao.size();
            int missoesConcluidas = contarMissoesConcluidas(heroiId, missoesDaRegiao);
            boolean chefeRegionalConcluido = verificarChefeRegionalConcluido(heroiId, missoesDaRegiao);

            boolean desbloqueada = i == 0 || regiaoAnteriorConcluida;
            boolean concluida = totalMissoes > 0 && chefeRegionalConcluido;
            boolean atual = false;

            if (desbloqueada && !concluida && !encontrouRegiaoAtual) {
                atual = true;
                encontrouRegiaoAtual = true;

                proximaMissao = buscarPrimeiraMissaoNaoConcluida(heroiId, missoesDaRegiao);
                proximaRegiao = regiao.getNome();
            }

            progressoRegioes.add(new RegiaoProgressoResponse(
                    i + 1,
                    regiao.getId(),
                    regiao.getNome(),
                    desbloqueada,
                    atual,
                    concluida,
                    missoesConcluidas,
                    totalMissoes,
                    chefeRegionalConcluido,
                    montarMensagemRegiao(desbloqueada, atual, concluida, regiao.getNome())
            ));

            regiaoAnteriorConcluida = concluida;
        }

        Missao missaoFinal = missaoRepository.findFirstByMissaoFinalTrue().orElse(null);

        boolean todasRegioesConcluidas = progressoRegioes.stream()
                .allMatch(RegiaoProgressoResponse::isConcluida);

        boolean missaoFinalConcluida = missaoFinal != null
                && missaoConcluida(heroiId, missaoFinal.getId());

        boolean missaoFinalDisponivel = todasRegioesConcluidas && !missaoFinalConcluida;

        if (missaoFinalDisponivel) {
            proximaMissao = missaoFinal;
            proximaRegiao = "Fortaleza Entre Véus";
        }

        boolean campanhaFinalizada = todasRegioesConcluidas && missaoFinalConcluida;

        String mensagem = montarMensagemCampanha(
                campanhaFinalizada,
                missaoFinalDisponivel,
                proximaMissao,
                proximaRegiao
        );

        return new CampanhaFluxoResponse(
                heroi.getId(),
                heroi.getNome(),
                "Season 1 — O Arauto da Primeira Fenda",
                campanhaFinalizada,
                missaoFinalDisponivel,
                proximaMissao != null ? proximaMissao.getId() : null,
                proximaMissao != null ? proximaMissao.getTitulo() : null,
                proximaRegiao,
                mensagem,
                progressoRegioes
        );
    }

    private List<Missao> buscarMissoesPrincipaisDaRegiao(Long regiaoId) {
        return missaoRepository.findByCidadeId(regiaoId)
                .stream()
                .filter(missao -> !missao.isMissaoFinal())
                .sorted(Comparator.comparingInt(Missao::getOrdemNaRegiao))
                .toList();
    }

    private int contarMissoesConcluidas(Long heroiId, List<Missao> missoes) {
        return (int) missoes.stream()
                .filter(missao -> missaoConcluida(heroiId, missao.getId()))
                .count();
    }

    private boolean verificarChefeRegionalConcluido(Long heroiId, List<Missao> missoes) {
        return missoes.stream()
                .filter(Missao::isChefeRegional)
                .anyMatch(missao -> missaoConcluida(heroiId, missao.getId()));
    }

    private Missao buscarPrimeiraMissaoNaoConcluida(Long heroiId, List<Missao> missoes) {
        return missoes.stream()
                .filter(missao -> !missaoConcluida(heroiId, missao.getId()))
                .findFirst()
                .orElse(null);
    }

    private boolean missaoConcluida(Long heroiId, Long missaoId) {
        return progressoMissaoRepository.existsByHeroiIdAndMissaoIdAndStatus(
                heroiId,
                missaoId,
                StatusProgressoMissao.CONCLUIDA
        );
    }

    private String montarMensagemRegiao(
            boolean desbloqueada,
            boolean atual,
            boolean concluida,
            String nomeRegiao
    ) {
        if (!desbloqueada) {
            return nomeRegiao + " ainda está bloqueada.";
        }

        if (concluida) {
            return nomeRegiao + " foi libertada da corrupção dimensional.";
        }

        if (atual) {
            return nomeRegiao + " é a região atual da campanha.";
        }

        return nomeRegiao + " está desbloqueada.";
    }

    private String montarMensagemCampanha(
            boolean campanhaFinalizada,
            boolean missaoFinalDisponivel,
            Missao proximaMissao,
            String proximaRegiao
    ) {
        if (campanhaFinalizada) {
            return "Season 1 finalizada. Malakar caiu, mas Véu já ouviu o chamado de Nhar’Zul.";
        }

        if (missaoFinalDisponivel) {
            return "As oito regiões foram libertadas. A Fortaleza Entre Véus está aberta. Enfrente Malakar.";
        }

        if (proximaMissao != null) {
            return "Próxima missão: "
                    + proximaMissao.getTitulo()
                    + " em "
                    + proximaRegiao
                    + ".";
        }

        return "Nenhuma próxima missão encontrada.";
    }
}