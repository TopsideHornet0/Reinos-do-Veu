package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.HabilidadeResponse;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.repository.HabilidadeRepository;
import com.reinosdoveu.repository.HeroiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabilidadeService {

    private final HabilidadeRepository habilidadeRepository;
    private final HeroiRepository heroiRepository;

    public HabilidadeService(
            HabilidadeRepository habilidadeRepository,
            HeroiRepository heroiRepository
    ) {
        this.habilidadeRepository = habilidadeRepository;
        this.heroiRepository = heroiRepository;
    }

    public List<HabilidadeResponse> listarPorHeroi(Long heroiId) {
        Heroi heroi = heroiRepository.findById(heroiId)
                .orElseThrow(() -> new RuntimeException("Herói não encontrado com ID: " + heroiId));

        return habilidadeRepository.findByClassePermitida(heroi.getClasse())
                .stream()
                .map(HabilidadeResponse::new)
                .toList();
    }
}