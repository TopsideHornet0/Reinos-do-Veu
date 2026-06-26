package com.reinosdoveu.service;

import com.reinosdoveu.dto.HeroiRequest;
import com.reinosdoveu.dto.HeroiResponse;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.HeroiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HeroiService {

    private final HeroiRepository heroiRepository;

    public HeroiService(HeroiRepository heroiRepository) {
        this.heroiRepository = heroiRepository;
    }

    public HeroiResponse criar(HeroiRequest request) {
        Heroi heroi = new Heroi();

        heroi.setNome(request.getNome());
        heroi.setClasse(request.getClasse());
        heroi.setNivel(1);
        heroi.setXp(0);
        heroi.setOuro(0);

        aplicarAtributosIniciais(heroi, request.getClasse());

        Heroi salvo = heroiRepository.save(heroi);

        return new HeroiResponse(salvo);
    }

    public List<HeroiResponse> listar() {
        return heroiRepository.findAll()
                .stream()
                .map(HeroiResponse::new)
                .toList();
    }

    public HeroiResponse descansar(Long heroiId) {
        Heroi heroi = buscarEntidadePorId(heroiId);

        heroi.setVidaAtual(heroi.getVidaMaxima());

        Heroi salvo = heroiRepository.save(heroi);

        return new HeroiResponse(salvo);
    }

    public Heroi buscarEntidadePorId(Long id) {
        return heroiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Herói não encontrado com ID: " + id));
    }

    private void aplicarAtributosIniciais(Heroi heroi, ClasseHeroi classe) {
        switch (classe) {
            case CAVALEIRO -> {
                heroi.setVidaMaxima(110);
                heroi.setVidaAtual(110);
                heroi.setForca(14);
                heroi.setAgilidade(6);
                heroi.setInteligencia(4);
                heroi.setCarisma(5);
                heroi.setDefesa(7);
            }
            case LADINO -> {
                heroi.setVidaMaxima(90);
                heroi.setVidaAtual(90);
                heroi.setForca(8);
                heroi.setAgilidade(14);
                heroi.setInteligencia(6);
                heroi.setCarisma(7);
                heroi.setDefesa(5);
            }
            case MAGO -> {
                heroi.setVidaMaxima(80);
                heroi.setVidaAtual(80);
                heroi.setForca(4);
                heroi.setAgilidade(6);
                heroi.setInteligencia(15);
                heroi.setCarisma(7);
                heroi.setDefesa(3);
            }
            case BARDO -> {
                heroi.setVidaMaxima(85);
                heroi.setVidaAtual(85);
                heroi.setForca(6);
                heroi.setAgilidade(8);
                heroi.setInteligencia(8);
                heroi.setCarisma(15);
                heroi.setDefesa(4);
            }
            case CLERIGO -> {
                heroi.setVidaMaxima(100);
                heroi.setVidaAtual(100);
                heroi.setForca(8);
                heroi.setAgilidade(5);
                heroi.setInteligencia(10);
                heroi.setCarisma(9);
                heroi.setDefesa(6);
            }
        }
    }
}