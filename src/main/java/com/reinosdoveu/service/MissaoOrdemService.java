package com.reinosdoveu.service;

import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.enums.StatusProgressoMissao;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.MissaoRepository;
import com.reinosdoveu.repository.ProgressoMissaoRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class MissaoOrdemService {

    private final CidadeRepository cidadeRepository;
    private final MissaoRepository missaoRepository;
    private final ProgressoMissaoRepository progressoMissaoRepository;

    public MissaoOrdemService(
            CidadeRepository cidadeRepository,
            MissaoRepository missaoRepository,
            ProgressoMissaoRepository progressoMissaoRepository
    ) {
        this.cidadeRepository = cidadeRepository;
        this.missaoRepository = missaoRepository;
        this.progressoMissaoRepository = progressoMissaoRepository;
    }

    public void validarMissaoPodeSerIniciadaNaOrdem(Long heroiId, Missao missao) {
        if (missaoConcluida(heroiId, missao.getId())) {
            throw new RuntimeException("Esta missão já foi concluída por este herói.");
        }

        if (missao.isMissaoFinal()) {
            validarMissaoFinalPodeSerIniciada(heroiId);
            return;
        }

        Cidade regiaoAtual = buscarRegiao(missao.getCidadeId());

        validarRegiaoDesbloqueada(heroiId, regiaoAtual);

        Missao proximaMissaoEsperada = buscarProximaMissaoDaRegiao(heroiId, regiaoAtual.getId());

        if (proximaMissaoEsperada == null) {
            throw new RuntimeException("Todas as missões desta região já foram concluídas.");
        }

        if (!proximaMissaoEsperada.getId().equals(missao.getId())) {
            throw new RuntimeException("Missão bloqueada. A próxima missão correta é: "
                    + proximaMissaoEsperada.getTitulo()
                    + ".");
        }
    }

    private void validarMissaoFinalPodeSerIniciada(Long heroiId) {
        List<Cidade> regioes = cidadeRepository.findAllByOrderByNivelMinimoAsc();

        for (Cidade regiao : regioes) {
            if (!chefeRegionalConcluido(heroiId, regiao.getId())) {
                throw new RuntimeException("A missão final contra Malakar ainda está bloqueada. Liberte todas as regiões primeiro.");
            }
        }
    }

    private void validarRegiaoDesbloqueada(Long heroiId, Cidade regiaoAtual) {
        List<Cidade> regioes = cidadeRepository.findAllByOrderByNivelMinimoAsc();

        int indiceRegiaoAtual = -1;

        for (int i = 0; i < regioes.size(); i++) {
            if (regioes.get(i).getId().equals(regiaoAtual.getId())) {
                indiceRegiaoAtual = i;
                break;
            }
        }

        if (indiceRegiaoAtual == -1) {
            throw new RuntimeException("Região da missão não encontrada na campanha.");
        }

        if (indiceRegiaoAtual == 0) {
            return;
        }

        Cidade regiaoAnterior = regioes.get(indiceRegiaoAtual - 1);

        if (!chefeRegionalConcluido(heroiId, regiaoAnterior.getId())) {
            throw new RuntimeException("Região bloqueada. Conclua o chefe regional de "
                    + regiaoAnterior.getNome()
                    + " primeiro.");
        }
    }

    private Missao buscarProximaMissaoDaRegiao(Long heroiId, Long regiaoId) {
        return missaoRepository.findByCidadeId(regiaoId)
                .stream()
                .filter(missao -> !missao.isMissaoFinal())
                .sorted(Comparator.comparingInt(Missao::getOrdemNaRegiao))
                .filter(missao -> !missaoConcluida(heroiId, missao.getId()))
                .findFirst()
                .orElse(null);
    }

    private boolean chefeRegionalConcluido(Long heroiId, Long regiaoId) {
        return missaoRepository.findByCidadeId(regiaoId)
                .stream()
                .filter(Missao::isChefeRegional)
                .anyMatch(missao -> missaoConcluida(heroiId, missao.getId()));
    }

    private boolean missaoConcluida(Long heroiId, Long missaoId) {
        return progressoMissaoRepository.existsByHeroiIdAndMissaoIdAndStatus(
                heroiId,
                missaoId,
                StatusProgressoMissao.CONCLUIDA
        );
    }

    private Cidade buscarRegiao(Long regiaoId) {
        return cidadeRepository.findById(regiaoId)
                .orElseThrow(() -> new RuntimeException("Região não encontrada com ID: " + regiaoId));
    }
}