package com.reinosdoveu.service;

import com.reinosdoveu.dto.request.IniciarCombateRequest;
import com.reinosdoveu.dto.request.IniciarMissaoRequest;
import com.reinosdoveu.dto.response.CombateResponse;
import com.reinosdoveu.dto.response.MissaoResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.entity.ProgressoCidade;
import com.reinosdoveu.entity.ProgressoMissao;
import com.reinosdoveu.enums.StatusProgressoMissao;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.repository.HeroiRepository;
import com.reinosdoveu.repository.MissaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MissaoService {

    private final MissaoRepository missaoRepository;
    private final CidadeRepository cidadeRepository;
    private final CriaturaRepository criaturaRepository;
    private final HeroiRepository heroiRepository;
    private final CombateService combateService;
    private final ProgressoService progressoService;
    private final MissaoOrdemService missaoOrdemService;

    public MissaoService(
            MissaoRepository missaoRepository,
            CidadeRepository cidadeRepository,
            CriaturaRepository criaturaRepository,
            HeroiRepository heroiRepository,
            CombateService combateService,
            ProgressoService progressoService,
            MissaoOrdemService missaoOrdemService
    ) {
        this.missaoRepository = missaoRepository;
        this.cidadeRepository = cidadeRepository;
        this.criaturaRepository = criaturaRepository;
        this.heroiRepository = heroiRepository;
        this.combateService = combateService;
        this.progressoService = progressoService;
        this.missaoOrdemService = missaoOrdemService;
    }

    public List<MissaoResponse> listarPorCidade(Long cidadeId, Long heroiId) {
        Cidade cidade = buscarCidade(cidadeId);

        if (heroiId != null) {
            Heroi heroi = buscarHeroi(heroiId);
            progressoService.validarCidadeDesbloqueada(heroi, cidade);
        }

        return missaoRepository.findByCidadeId(cidadeId)
                .stream()
                .map(missao -> converterParaResponse(missao, heroiId))
                .toList();
    }

    public List<MissaoResponse> listarDisponiveisDoHeroi(Long heroiId) {
        Heroi heroi = buscarHeroi(heroiId);

        Cidade cidadeAtual = encontrarCidadeAtualDoHeroi(heroi);

        if (cidadeAtual == null) {
            return List.of();
        }

        return missaoRepository.findByCidadeId(cidadeAtual.getId())
                .stream()
                .map(missao -> converterParaResponse(missao, heroiId))
                .filter(MissaoResponse::isDisponivel)
                .filter(response -> !response.isBloqueada())
                .filter(response -> !response.isConcluida())
                .toList();
    }

    public MissaoResponse buscarPorId(Long missaoId, Long heroiId) {
        Missao missao = buscarMissao(missaoId);
        return converterParaResponse(missao, heroiId);
    }

    public CombateResponse iniciarCombateDaMissao(Long missaoId, IniciarMissaoRequest request) {
        Missao missao = buscarMissao(missaoId);
        Cidade cidade = buscarCidade(missao.getCidadeId());
        Heroi heroi = buscarHeroi(request.getHeroiId());

        missaoOrdemService.validarMissaoPodeSerIniciadaNaOrdem(
                heroi.getId(),
                missao
        );

        progressoService.validarCidadeDesbloqueada(heroi, cidade);
        validarNivelMissao(heroi, missao);
        progressoService.validarMissaoPodeSerIniciada(heroi.getId(), missao);

        IniciarCombateRequest combateRequest = new IniciarCombateRequest();
        combateRequest.setHeroiId(heroi.getId());
        combateRequest.setCriaturaId(missao.getCriaturaId());
        combateRequest.setCidadeId(cidade.getId());
        combateRequest.setMissaoId(missao.getId());

        return combateService.iniciar(combateRequest);
    }

    private Cidade encontrarCidadeAtualDoHeroi(Heroi heroi) {
        List<Cidade> cidades = cidadeRepository.findAllByOrderByNivelMinimoAsc();

        Cidade ultimaCidadeDesbloqueada = null;

        for (Cidade cidade : cidades) {
            boolean desbloqueada = progressoService.cidadeDesbloqueada(heroi, cidade);

            if (!desbloqueada) {
                continue;
            }

            ultimaCidadeDesbloqueada = cidade;

            ProgressoCidade progressoCidade = progressoService.buscarOuCriarProgressoCidade(
                    heroi.getId(),
                    cidade.getId()
            );

            if (!progressoCidade.isCidadeConcluida()) {
                return cidade;
            }
        }

        return ultimaCidadeDesbloqueada;
    }

    private MissaoResponse converterParaResponse(Missao missao, Long heroiId) {
        Cidade cidade = buscarCidade(missao.getCidadeId());
        Criatura criatura = buscarCriatura(missao.getCriaturaId());

        Heroi heroi = null;
        ProgressoMissao progressoMissao = null;

        if (heroiId != null) {
            heroi = buscarHeroi(heroiId);
            progressoMissao = progressoService.buscarProgressoMissao(heroiId, missao.getId());
        }

        MissaoResponse response = new MissaoResponse(missao, cidade, criatura, progressoMissao);

        aplicarDisponibilidade(response, heroi, cidade, missao, progressoMissao);

        return response;
    }

    private void aplicarDisponibilidade(
            MissaoResponse response,
            Heroi heroi,
            Cidade cidade,
            Missao missao,
            ProgressoMissao progressoMissao
    ) {
        if (heroi == null) {
            bloquear(
                    response,
                    "Informe o heroiId na URL para validar se essa missão está disponível para o herói."
            );
            return;
        }
        if (missao.isMissaoFinal()) {
    if (progressoMissao != null && progressoMissao.getStatus() == StatusProgressoMissao.CONCLUIDA) {
        response.setDisponivel(false);
        response.setBloqueada(false);
        response.setMotivoBloqueio("Missão já concluída por esse herói.");
        return;
    }

    try {
        missaoOrdemService.validarMissaoPodeSerIniciadaNaOrdem(
                heroi.getId(),
                missao
        );
    } catch (RuntimeException erro) {
        bloquear(response, erro.getMessage());
        return;
    }

    if (heroi.getNivel() < missao.getNivelRecomendado()) {
        bloquear(
                response,
                "Missão bloqueada. Seu herói está no nível "
                        + heroi.getNivel()
                        + ", mas essa missão recomenda nível "
                        + missao.getNivelRecomendado()
                        + "."
        );
        return;
    }

    response.setDisponivel(true);
    response.setBloqueada(false);
    response.setMotivoBloqueio(null);
    return;
}

        if (!progressoService.cidadeDesbloqueada(heroi, cidade)) {
            bloquear(
                    response,
                    "Cidade bloqueada. Para acessar "
                            + cidade.getNome()
                            + ", conclua a cidade anterior e alcance o nível "
                            + cidade.getNivelMinimo()
                            + "."
            );
            return;
        }

        if (heroi.getNivel() < missao.getNivelRecomendado()) {
            bloquear(
                    response,
                    "Missão bloqueada. Seu herói está no nível "
                            + heroi.getNivel()
                            + ", mas essa missão recomenda nível "
                            + missao.getNivelRecomendado()
                            + "."
            );
            return;
        }

        if (progressoMissao != null && progressoMissao.getStatus() == StatusProgressoMissao.CONCLUIDA) {
            response.setDisponivel(false);
            response.setBloqueada(false);
            response.setMotivoBloqueio("Missão já concluída por esse herói.");
            return;
        }

        try {
            missaoOrdemService.validarMissaoPodeSerIniciadaNaOrdem(
                    heroi.getId(),
                    missao
            );
        } catch (RuntimeException erro) {
            bloquear(response, erro.getMessage());
            return;
        }

        response.setDisponivel(true);
        response.setBloqueada(false);
        response.setMotivoBloqueio(null);
    }

    private void bloquear(MissaoResponse response, String motivo) {
        response.setDisponivel(false);
        response.setBloqueada(true);
        response.setMotivoBloqueio(motivo);
    }

    private void validarNivelMissao(Heroi heroi, Missao missao) {
        if (heroi.getNivel() < missao.getNivelRecomendado()) {
            throw new RuntimeException("Missão bloqueada. Seu herói está no nível "
                    + heroi.getNivel()
                    + ", mas essa missão recomenda nível "
                    + missao.getNivelRecomendado()
                    + ".");
        }
    }

    private Missao buscarMissao(Long id) {
        return missaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Missão não encontrada com ID: " + id));
    }

    private Cidade buscarCidade(Long id) {
        return cidadeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cidade não encontrada com ID: " + id));
    }

    private Criatura buscarCriatura(Long id) {
        return criaturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Criatura não encontrada com ID: " + id));
    }

    private Heroi buscarHeroi(Long id) {
        return heroiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Herói não encontrado com ID: " + id));
    }
}