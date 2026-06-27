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
                .map(this::garantirAtributosNovos)
                .map(HeroiResponse::new)
                .toList();
    }

    public HeroiResponse descansar(Long heroiId) {
        Heroi heroi = buscarEntidadePorId(heroiId);

        heroi.setVidaAtual(heroi.getVidaMaxima());
        heroi.setManaAtual(heroi.getManaMaxima());

        Heroi salvo = heroiRepository.save(heroi);

        return new HeroiResponse(salvo);
    }

    public Heroi buscarEntidadePorId(Long id) {
        Heroi heroi = heroiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Herói não encontrado com ID: " + id));

        return garantirAtributosNovos(heroi);
    }

    private Heroi garantirAtributosNovos(Heroi heroi) {
        if (heroi.getManaMaxima() == 0) {
            aplicarAtributosIniciais(heroi, heroi.getClasse());
            return heroiRepository.save(heroi);
        }

        return heroi;
    }

    private void aplicarAtributosIniciais(Heroi heroi, ClasseHeroi classe) {
        switch (classe) {
            case CAVALEIRO -> {
                heroi.setVidaMaxima(120);
                heroi.setVidaAtual(120);
                heroi.setManaMaxima(30);
                heroi.setManaAtual(30);
                heroi.setForca(16);
                heroi.setAgilidade(6);
                heroi.setInteligencia(4);
                heroi.setCarisma(5);
                heroi.setDefesa(9);
                heroi.setPoderMagico(2);
                heroi.setResistenciaMagica(5);
            }
            case LADINO -> {
                heroi.setVidaMaxima(95);
                heroi.setVidaAtual(95);
                heroi.setManaMaxima(35);
                heroi.setManaAtual(35);
                heroi.setForca(9);
                heroi.setAgilidade(16);
                heroi.setInteligencia(6);
                heroi.setCarisma(7);
                heroi.setDefesa(5);
                heroi.setPoderMagico(4);
                heroi.setResistenciaMagica(4);
            }
            case MAGO -> {
                heroi.setVidaMaxima(80);
                heroi.setVidaAtual(80);
                heroi.setManaMaxima(100);
                heroi.setManaAtual(100);
                heroi.setForca(4);
                heroi.setAgilidade(6);
                heroi.setInteligencia(16);
                heroi.setCarisma(7);
                heroi.setDefesa(3);
                heroi.setPoderMagico(18);
                heroi.setResistenciaMagica(8);
            }
            case BARDO -> {
                heroi.setVidaMaxima(90);
                heroi.setVidaAtual(90);
                heroi.setManaMaxima(70);
                heroi.setManaAtual(70);
                heroi.setForca(6);
                heroi.setAgilidade(8);
                heroi.setInteligencia(8);
                heroi.setCarisma(17);
                heroi.setDefesa(4);
                heroi.setPoderMagico(10);
                heroi.setResistenciaMagica(6);
            }
            case CLERIGO -> {
                heroi.setVidaMaxima(105);
                heroi.setVidaAtual(105);
                heroi.setManaMaxima(85);
                heroi.setManaAtual(85);
                heroi.setForca(8);
                heroi.setAgilidade(5);
                heroi.setInteligencia(11);
                heroi.setCarisma(9);
                heroi.setDefesa(7);
                heroi.setPoderMagico(13);
                heroi.setResistenciaMagica(11);
            }
        }
    }
}