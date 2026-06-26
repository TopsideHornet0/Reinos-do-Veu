package com.reinosdoveu.service;

import com.reinosdoveu.dto.CombateResponse;
import com.reinosdoveu.dto.IniciarCombateRequest;
import com.reinosdoveu.dto.IniciarMissaoRequest;
import com.reinosdoveu.dto.MissaoResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.entity.ProgressoMissao;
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

    public MissaoService(
            MissaoRepository missaoRepository,
            CidadeRepository cidadeRepository,
            CriaturaRepository criaturaRepository,
            HeroiRepository heroiRepository,
            CombateService combateService,
            ProgressoService progressoService
    ) {
        this.missaoRepository = missaoRepository;
        this.cidadeRepository = cidadeRepository;
        this.criaturaRepository = criaturaRepository;
        this.heroiRepository = heroiRepository;
        this.combateService = combateService;
        this.progressoService = progressoService;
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

    public MissaoResponse buscarPorId(Long missaoId) {
        Missao missao = buscarMissao(missaoId);
        return converterParaResponse(missao, null);
    }

    public CombateResponse iniciarCombateDaMissao(Long missaoId, IniciarMissaoRequest request) {
        Missao missao = buscarMissao(missaoId);
        Cidade cidade = buscarCidade(missao.getCidadeId());
        Heroi heroi = buscarHeroi(request.getHeroiId());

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

    private MissaoResponse converterParaResponse(Missao missao, Long heroiId) {
        Cidade cidade = buscarCidade(missao.getCidadeId());
        Criatura criatura = buscarCriatura(missao.getCriaturaId());

        ProgressoMissao progressoMissao = null;

        if (heroiId != null) {
            progressoMissao = progressoService.buscarProgressoMissao(heroiId, missao.getId());
        }

        return new MissaoResponse(missao, cidade, criatura, progressoMissao);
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