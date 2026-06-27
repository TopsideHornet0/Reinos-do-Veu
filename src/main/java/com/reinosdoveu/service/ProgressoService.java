package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.ProgressoResultadoResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.entity.ProgressoCidade;
import com.reinosdoveu.entity.ProgressoMissao;
import com.reinosdoveu.enums.StatusProgressoMissao;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.ProgressoCidadeRepository;
import com.reinosdoveu.repository.ProgressoMissaoRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class ProgressoService {

    private static final int MISSOES_NECESSARIAS_POR_CIDADE = 5;

    private final ProgressoCidadeRepository progressoCidadeRepository;
    private final ProgressoMissaoRepository progressoMissaoRepository;
    private final CidadeRepository cidadeRepository;

    public ProgressoService(
            ProgressoCidadeRepository progressoCidadeRepository,
            ProgressoMissaoRepository progressoMissaoRepository,
            CidadeRepository cidadeRepository
    ) {
        this.progressoCidadeRepository = progressoCidadeRepository;
        this.progressoMissaoRepository = progressoMissaoRepository;
        this.cidadeRepository = cidadeRepository;
    }

    public ProgressoCidade buscarOuCriarProgressoCidade(Long heroiId, Long cidadeId) {
        return progressoCidadeRepository.findByHeroiIdAndCidadeId(heroiId, cidadeId)
                .orElseGet(() -> {
                    ProgressoCidade progressoCidade = new ProgressoCidade();
                    progressoCidade.setHeroiId(heroiId);
                    progressoCidade.setCidadeId(cidadeId);
                    progressoCidade.setMissoesVencidas(0);
                    progressoCidade.setMissoesNecessarias(MISSOES_NECESSARIAS_POR_CIDADE);
                    progressoCidade.setCidadeConcluida(false);

                    return progressoCidadeRepository.save(progressoCidade);
                });
    }

    public ProgressoMissao buscarProgressoMissao(Long heroiId, Long missaoId) {
        return progressoMissaoRepository.findByHeroiIdAndMissaoId(heroiId, missaoId)
                .orElse(null);
    }

    public boolean cidadeDesbloqueada(Heroi heroi, Cidade cidade) {
        if (heroi.getNivel() < cidade.getNivelMinimo()) {
            return false;
        }

        if (cidade.getNivelMinimo() <= 1) {
            return true;
        }

        Cidade cidadeAnterior = buscarCidadeAnterior(cidade);

        if (cidadeAnterior == null) {
            return true;
        }

        return progressoCidadeRepository
                .findByHeroiIdAndCidadeId(heroi.getId(), cidadeAnterior.getId())
                .map(ProgressoCidade::isCidadeConcluida)
                .orElse(false);
    }

    public void validarCidadeDesbloqueada(Heroi heroi, Cidade cidade) {
        if (!cidadeDesbloqueada(heroi, cidade)) {
            throw new RuntimeException("Cidade bloqueada. Para entrar em "
                    + cidade.getNome()
                    + ", você precisa ter nível "
                    + cidade.getNivelMinimo()
                    + " e concluir a cidade anterior.");
        }
    }

    public void validarMissaoPodeSerIniciada(Long heroiId, Missao missao) {
        boolean jaConcluida = progressoMissaoRepository.existsByHeroiIdAndMissaoIdAndStatus(
                heroiId,
                missao.getId(),
                StatusProgressoMissao.CONCLUIDA
        );

        if (jaConcluida) {
            throw new RuntimeException("Essa missão já foi concluída por esse herói. Escolha outra missão da cidade.");
        }

        if (missao.isMissaoFinal()) {
            ProgressoCidade progressoCidade = buscarOuCriarProgressoCidade(
                    heroiId,
                    missao.getCidadeId()
            );

            if (!progressoCidade.isCidadeConcluida()) {
                throw new RuntimeException("Missão final bloqueada. Vença "
                        + progressoCidade.getMissoesNecessarias()
                        + " missões nesta cidade antes de enfrentar o desafio final.");
            }
        }
    }

    public ProgressoResultadoResponse registrarVitoriaMissao(Long heroiId, Long cidadeId, Long missaoId) {
        ProgressoMissao progressoMissao = buscarOuCriarProgressoMissao(heroiId, cidadeId, missaoId);

        ProgressoCidade progressoCidade = buscarOuCriarProgressoCidade(heroiId, cidadeId);

        if (progressoMissao.getStatus() == StatusProgressoMissao.CONCLUIDA) {
            return new ProgressoResultadoResponse(
                    "Essa missão já estava concluída. O progresso da cidade não foi aumentado novamente.",
                    progressoCidade.getMissoesVencidas(),
                    progressoCidade.getMissoesNecessarias(),
                    progressoCidade.isCidadeConcluida(),
                    null,
                    null
            );
        }

        progressoMissao.setStatus(StatusProgressoMissao.CONCLUIDA);
        progressoMissao.setTentativas(progressoMissao.getTentativas() + 1);
        progressoMissao.setVitorias(progressoMissao.getVitorias() + 1);
        progressoMissaoRepository.save(progressoMissao);

        boolean cidadeJaEstavaConcluida = progressoCidade.isCidadeConcluida();

        if (!cidadeJaEstavaConcluida) {
            int novoTotal = progressoCidade.getMissoesVencidas() + 1;

            if (novoTotal > progressoCidade.getMissoesNecessarias()) {
                novoTotal = progressoCidade.getMissoesNecessarias();
            }

            progressoCidade.setMissoesVencidas(novoTotal);

            if (progressoCidade.getMissoesVencidas() >= progressoCidade.getMissoesNecessarias()) {
                progressoCidade.setCidadeConcluida(true);
            }

            progressoCidadeRepository.save(progressoCidade);
        }

        Cidade proximaCidade = null;

        if (progressoCidade.isCidadeConcluida()) {
            Cidade cidadeAtual = cidadeRepository.findById(cidadeId)
                    .orElseThrow(() -> new RuntimeException("Cidade não encontrada com ID: " + cidadeId));

            proximaCidade = buscarProximaCidade(cidadeAtual);
        }

        String mensagem;

        if (cidadeJaEstavaConcluida) {
            mensagem = "Missão concluída. A cidade já estava concluída; o progresso continua em "
                    + progressoCidade.getMissoesVencidas()
                    + "/"
                    + progressoCidade.getMissoesNecessarias()
                    + ".";
        } else if (progressoCidade.isCidadeConcluida() && proximaCidade != null) {
            mensagem = "Você venceu missões suficientes nesta cidade. Próxima cidade liberada: "
                    + proximaCidade.getNome()
                    + ".";
        } else if (progressoCidade.isCidadeConcluida()) {
            mensagem = "Você venceu missões suficientes nesta cidade. O caminho para o desafio final está aberto.";
        } else {
            mensagem = "Progresso da cidade atualizado: "
                    + progressoCidade.getMissoesVencidas()
                    + "/"
                    + progressoCidade.getMissoesNecessarias()
                    + " missões vencidas.";
        }

        return new ProgressoResultadoResponse(
                mensagem,
                progressoCidade.getMissoesVencidas(),
                progressoCidade.getMissoesNecessarias(),
                progressoCidade.isCidadeConcluida(),
                proximaCidade != null ? proximaCidade.getId() : null,
                proximaCidade != null ? proximaCidade.getNome() : null
        );
    }

    public ProgressoResultadoResponse registrarDerrotaMissao(Long heroiId, Long cidadeId, Long missaoId) {
        ProgressoMissao progressoMissao = buscarOuCriarProgressoMissao(heroiId, cidadeId, missaoId);

        progressoMissao.setStatus(StatusProgressoMissao.DISPONIVEL);
        progressoMissao.setTentativas(progressoMissao.getTentativas() + 1);
        progressoMissao.setDerrotas(progressoMissao.getDerrotas() + 1);
        progressoMissaoRepository.save(progressoMissao);

        ProgressoCidade progressoCidade = buscarOuCriarProgressoCidade(heroiId, cidadeId);

        return new ProgressoResultadoResponse(
                "Você perdeu a missão. Ela foi resetada e pode ser tentada novamente.",
                progressoCidade.getMissoesVencidas(),
                progressoCidade.getMissoesNecessarias(),
                progressoCidade.isCidadeConcluida(),
                null,
                null
        );
    }

    private ProgressoMissao buscarOuCriarProgressoMissao(Long heroiId, Long cidadeId, Long missaoId) {
        return progressoMissaoRepository.findByHeroiIdAndMissaoId(heroiId, missaoId)
                .orElseGet(() -> {
                    ProgressoMissao progressoMissao = new ProgressoMissao();
                    progressoMissao.setHeroiId(heroiId);
                    progressoMissao.setCidadeId(cidadeId);
                    progressoMissao.setMissaoId(missaoId);
                    progressoMissao.setStatus(StatusProgressoMissao.DISPONIVEL);
                    progressoMissao.setTentativas(0);
                    progressoMissao.setVitorias(0);
                    progressoMissao.setDerrotas(0);

                    return progressoMissaoRepository.save(progressoMissao);
                });
    }

    private Cidade buscarCidadeAnterior(Cidade cidadeAtual) {
        List<Cidade> cidades = cidadeRepository.findAllByOrderByNivelMinimoAsc();

        Cidade anterior = null;

        for (Cidade cidade : cidades) {
            if (cidade.getId().equals(cidadeAtual.getId())) {
                return anterior;
            }

            anterior = cidade;
        }

        return null;
    }

    private Cidade buscarProximaCidade(Cidade cidadeAtual) {
        List<Cidade> cidades = cidadeRepository.findAllByOrderByNivelMinimoAsc()
                .stream()
                .sorted(Comparator.comparingInt(Cidade::getNivelMinimo))
                .toList();

        for (int i = 0; i < cidades.size(); i++) {
            Cidade cidade = cidades.get(i);

            if (cidade.getId().equals(cidadeAtual.getId()) && i + 1 < cidades.size()) {
                return cidades.get(i + 1);
            }
        }

        return null;
    }
}