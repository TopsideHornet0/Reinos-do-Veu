package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.CidadeResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.entity.ProgressoCidade;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.HeroiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CidadeService {

    private final CidadeRepository cidadeRepository;
    private final HeroiRepository heroiRepository;
    private final ProgressoService progressoService;

    public CidadeService(
            CidadeRepository cidadeRepository,
            HeroiRepository heroiRepository,
            ProgressoService progressoService
    ) {
        this.cidadeRepository = cidadeRepository;
        this.heroiRepository = heroiRepository;
        this.progressoService = progressoService;
    }

    public List<CidadeResponse> listar(Long heroiId) {
        Heroi heroi = null;

        if (heroiId != null) {
            heroi = heroiRepository.findById(heroiId)
                    .orElseThrow(() -> new RuntimeException("Herói não encontrado com ID: " + heroiId));
        }

        Heroi heroiFinal = heroi;

        return cidadeRepository.findAllByOrderByNivelMinimoAsc()
                .stream()
                .map(cidade -> {
                    if (heroiFinal == null) {
                        return new CidadeResponse(cidade, false);
                    }

                    boolean desbloqueada = progressoService.cidadeDesbloqueada(heroiFinal, cidade);
                    ProgressoCidade progressoCidade = progressoService.buscarOuCriarProgressoCidade(
                            heroiFinal.getId(),
                            cidade.getId()
                    );

                    return new CidadeResponse(cidade, desbloqueada, progressoCidade);
                })
                .toList();
    }

    public Cidade buscarEntidadePorId(Long id) {
        return cidadeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cidade não encontrada com ID: " + id));
    }
}