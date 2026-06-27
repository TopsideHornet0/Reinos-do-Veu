package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.CampanhaStatusResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.entity.ProgressoCidade;
import com.reinosdoveu.entity.ProgressoMissao;
import com.reinosdoveu.enums.StatusProgressoMissao;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.HeroiRepository;
import com.reinosdoveu.repository.MissaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampanhaService {

    private final HeroiRepository heroiRepository;
    private final CidadeRepository cidadeRepository;
    private final MissaoRepository missaoRepository;
    private final ProgressoService progressoService;

    public CampanhaService(
            HeroiRepository heroiRepository,
            CidadeRepository cidadeRepository,
            MissaoRepository missaoRepository,
            ProgressoService progressoService
    ) {
        this.heroiRepository = heroiRepository;
        this.cidadeRepository = cidadeRepository;
        this.missaoRepository = missaoRepository;
        this.progressoService = progressoService;
    }

    public CampanhaStatusResponse buscarStatus(Long heroiId) {
        Heroi heroi = heroiRepository.findById(heroiId)
                .orElseThrow(() -> new RuntimeException("Herói não encontrado com ID: " + heroiId));

        List<Cidade> cidades = cidadeRepository.findAllByOrderByNivelMinimoAsc();

        if (cidades.isEmpty()) {
            throw new RuntimeException("Nenhuma cidade cadastrada na campanha.");
        }

        Missao missaoFinal = buscarMissaoFinal();
        boolean missaoFinalConcluida = missaoFinal != null && missaoEstaConcluida(heroi.getId(), missaoFinal.getId());

        if (missaoFinalConcluida) {
            Cidade ultimaCidade = cidades.get(cidades.size() - 1);

            return new CampanhaStatusResponse(
                    heroi.getId(),
                    heroi.getNome(),
                    heroi.getNivel(),
                    ultimaCidade.getId(),
                    ultimaCidade.getNome(),
                    5,
                    5,
                    true,
                    null,
                    null,
                    null,
                    null,
                    true,
                    "Campanha finalizada. Malakar foi derrotado e o reino foi libertado do Véu."
            );
        }

        Cidade cidadeAtual = encontrarPrimeiraCidadeNaoConcluida(heroi, cidades);

        if (cidadeAtual == null) {
            Cidade ultimaCidade = cidades.get(cidades.size() - 1);
            ProgressoCidade progressoCidade = progressoService.buscarOuCriarProgressoCidade(
                    heroi.getId(),
                    ultimaCidade.getId()
            );

            return new CampanhaStatusResponse(
                    heroi.getId(),
                    heroi.getNome(),
                    heroi.getNivel(),
                    ultimaCidade.getId(),
                    ultimaCidade.getNome(),
                    progressoCidade.getMissoesVencidas(),
                    progressoCidade.getMissoesNecessarias(),
                    progressoCidade.isCidadeConcluida(),
                    missaoFinal != null ? missaoFinal.getId() : null,
                    missaoFinal != null ? missaoFinal.getTitulo() : null,
                    null,
                    null,
                    false,
                    "Todas as cidades foram concluídas. Agora enfrente a missão final: "
                            + (missaoFinal != null ? missaoFinal.getTitulo() : "desafio final")
                            + "."
            );
        }

        ProgressoCidade progressoCidade = progressoService.buscarOuCriarProgressoCidade(
                heroi.getId(),
                cidadeAtual.getId()
        );

        boolean cidadeDesbloqueada = progressoService.cidadeDesbloqueada(heroi, cidadeAtual);

        Missao proximaMissao = null;

        if (cidadeDesbloqueada) {
            proximaMissao = encontrarProximaMissaoDisponivel(heroi, cidadeAtual);
        }

        Cidade proximaCidade = encontrarProximaCidade(cidadeAtual, cidades);

        String mensagem = montarMensagem(
                heroi,
                cidadeAtual,
                progressoCidade,
                proximaMissao,
                proximaCidade,
                cidadeDesbloqueada
        );

        return new CampanhaStatusResponse(
                heroi.getId(),
                heroi.getNome(),
                heroi.getNivel(),
                cidadeAtual.getId(),
                cidadeAtual.getNome(),
                progressoCidade.getMissoesVencidas(),
                progressoCidade.getMissoesNecessarias(),
                progressoCidade.isCidadeConcluida(),
                proximaMissao != null ? proximaMissao.getId() : null,
                proximaMissao != null ? proximaMissao.getTitulo() : null,
                proximaCidade != null ? proximaCidade.getId() : null,
                proximaCidade != null ? proximaCidade.getNome() : null,
                false,
                mensagem
        );
    }

    private Cidade encontrarPrimeiraCidadeNaoConcluida(Heroi heroi, List<Cidade> cidades) {
        for (Cidade cidade : cidades) {
            ProgressoCidade progressoCidade = progressoService.buscarOuCriarProgressoCidade(
                    heroi.getId(),
                    cidade.getId()
            );

            if (!progressoCidade.isCidadeConcluida()) {
                return cidade;
            }
        }

        return null;
    }

    private Missao encontrarProximaMissaoDisponivel(Heroi heroi, Cidade cidade) {
        List<Missao> missoes = missaoRepository.findByCidadeId(cidade.getId());

        for (Missao missao : missoes) {
            if (missao.isMissaoFinal()) {
                continue;
            }

            ProgressoMissao progressoMissao = progressoService.buscarProgressoMissao(
                    heroi.getId(),
                    missao.getId()
            );

            if (progressoMissao == null) {
                return missao;
            }

            if (progressoMissao.getStatus() == StatusProgressoMissao.DISPONIVEL) {
                return missao;
            }
        }

        return null;
    }

    private Cidade encontrarProximaCidade(Cidade cidadeAtual, List<Cidade> cidades) {
        for (int i = 0; i < cidades.size(); i++) {
            Cidade cidade = cidades.get(i);

            if (cidade.getId().equals(cidadeAtual.getId()) && i + 1 < cidades.size()) {
                return cidades.get(i + 1);
            }
        }

        return null;
    }

    private String montarMensagem(
            Heroi heroi,
            Cidade cidadeAtual,
            ProgressoCidade progressoCidade,
            Missao proximaMissao,
            Cidade proximaCidade,
            boolean cidadeDesbloqueada
    ) {
        if (!cidadeDesbloqueada) {
            return "Próximo destino: "
                    + cidadeAtual.getNome()
                    + ". Bloqueado no momento. Seu herói está no nível "
                    + heroi.getNivel()
                    + " e essa cidade exige nível "
                    + cidadeAtual.getNivelMinimo()
                    + ", além da conclusão da cidade anterior.";
        }

        if (progressoCidade.isCidadeConcluida() && proximaCidade != null) {
            return "Cidade concluída. Próximo destino liberado: " + proximaCidade.getNome() + ".";
        }

        if (progressoCidade.isCidadeConcluida()) {
            return "Cidade concluída. O caminho para o desafio final está aberto.";
        }

        if (proximaMissao != null) {
            return "Continue em "
                    + cidadeAtual.getNome()
                    + ". Próxima missão sugerida: "
                    + proximaMissao.getTitulo()
                    + ". Progresso: "
                    + progressoCidade.getMissoesVencidas()
                    + "/"
                    + progressoCidade.getMissoesNecessarias()
                    + ".";
        }

        return "Não há missão comum disponível nesta cidade no momento.";
    }

    private Missao buscarMissaoFinal() {
        return missaoRepository.findFirstByMissaoFinalTrue()
                .orElse(null);
    }

    private boolean missaoEstaConcluida(Long heroiId, Long missaoId) {
        ProgressoMissao progressoMissao = progressoService.buscarProgressoMissao(
                heroiId,
                missaoId
        );

        return progressoMissao != null
                && progressoMissao.getStatus() == StatusProgressoMissao.CONCLUIDA;
    }
}