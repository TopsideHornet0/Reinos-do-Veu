package com.reinosdoveu.service;

import com.reinosdoveu.dto.HeroiRequest;
import com.reinosdoveu.dto.HeroiResponse;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.HeroiRepository;
import com.reinosdoveu.repository.JogadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HeroiService {

    private final HeroiRepository heroiRepository;
    private final JogadorRepository jogadorRepository;

    public HeroiService(
            HeroiRepository heroiRepository,
            JogadorRepository jogadorRepository
    ) {
        this.heroiRepository = heroiRepository;
        this.jogadorRepository = jogadorRepository;
    }

    public HeroiResponse criar(HeroiRequest request) {
        validarJogadorSeInformado(request.getJogadorId());

        Heroi heroi = new Heroi();
        heroi.setJogadorId(request.getJogadorId());
        heroi.setNome(request.getNome());
        heroi.setClasse(request.getClasse());

        heroi.setNivel(1);
        heroi.setXp(0);
        heroi.setOuro(0);

        aplicarAtributosIniciais(heroi);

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

    public List<HeroiResponse> listarPorJogador(Long jogadorId) {
        validarJogadorExistente(jogadorId);

        return heroiRepository.findByJogadorId(jogadorId)
                .stream()
                .map(this::garantirAtributosNovos)
                .map(HeroiResponse::new)
                .toList();
    }

    public HeroiResponse descansar(Long heroiId) {
        Heroi heroi = buscarEntidadePorId(heroiId);

        garantirAtributosNovos(heroi);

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

    private void validarJogadorSeInformado(Long jogadorId) {
        if (jogadorId == null) {
            return;
        }

        validarJogadorExistente(jogadorId);
    }

    private void validarJogadorExistente(Long jogadorId) {
        if (!jogadorRepository.existsById(jogadorId)) {
            throw new RuntimeException("Jogador não encontrado com ID: " + jogadorId);
        }
    }

    private Heroi garantirAtributosNovos(Heroi heroi) {
        boolean alterado = false;

        if (heroi.getVidaMaxima() <= 0) {
            heroi.setVidaMaxima(100);
            heroi.setVidaAtual(100);
            alterado = true;
        }

        if (heroi.getVidaAtual() <= 0) {
            heroi.setVidaAtual(heroi.getVidaMaxima());
            alterado = true;
        }

        if (heroi.getManaMaxima() <= 0) {
            heroi.setManaMaxima(50);
            heroi.setManaAtual(50);
            alterado = true;
        }

        if (heroi.getManaAtual() < 0) {
            heroi.setManaAtual(0);
            alterado = true;
        }

        if (heroi.getPoderMagico() <= 0) {
            heroi.setPoderMagico(5);
            alterado = true;
        }

        if (heroi.getResistenciaMagica() <= 0) {
            heroi.setResistenciaMagica(5);
            alterado = true;
        }

        if (alterado) {
            return heroiRepository.save(heroi);
        }

        return heroi;
    }

    private void aplicarAtributosIniciais(Heroi heroi) {
        ClasseHeroi classe = heroi.getClasse();

        if (classe == ClasseHeroi.CAVALEIRO) {
            heroi.setVidaMaxima(120);
            heroi.setVidaAtual(120);
            heroi.setManaMaxima(35);
            heroi.setManaAtual(35);
            heroi.setForca(18);
            heroi.setAgilidade(8);
            heroi.setInteligencia(5);
            heroi.setCarisma(6);
            heroi.setDefesa(14);
            heroi.setPoderMagico(3);
            heroi.setResistenciaMagica(8);
            return;
        }

        if (classe == ClasseHeroi.LADINO) {
            heroi.setVidaMaxima(90);
            heroi.setVidaAtual(90);
            heroi.setManaMaxima(45);
            heroi.setManaAtual(45);
            heroi.setForca(12);
            heroi.setAgilidade(18);
            heroi.setInteligencia(8);
            heroi.setCarisma(10);
            heroi.setDefesa(8);
            heroi.setPoderMagico(4);
            heroi.setResistenciaMagica(6);
            return;
        }

        if (classe == ClasseHeroi.MAGO) {
            heroi.setVidaMaxima(75);
            heroi.setVidaAtual(75);
            heroi.setManaMaxima(110);
            heroi.setManaAtual(110);
            heroi.setForca(5);
            heroi.setAgilidade(8);
            heroi.setInteligencia(20);
            heroi.setCarisma(8);
            heroi.setDefesa(5);
            heroi.setPoderMagico(22);
            heroi.setResistenciaMagica(14);
            return;
        }

        if (classe == ClasseHeroi.BARDO) {
            heroi.setVidaMaxima(85);
            heroi.setVidaAtual(85);
            heroi.setManaMaxima(85);
            heroi.setManaAtual(85);
            heroi.setForca(8);
            heroi.setAgilidade(10);
            heroi.setInteligencia(12);
            heroi.setCarisma(20);
            heroi.setDefesa(7);
            heroi.setPoderMagico(14);
            heroi.setResistenciaMagica(10);
            return;
        }

        if (classe == ClasseHeroi.CLERIGO) {
            heroi.setVidaMaxima(100);
            heroi.setVidaAtual(100);
            heroi.setManaMaxima(95);
            heroi.setManaAtual(95);
            heroi.setForca(9);
            heroi.setAgilidade(6);
            heroi.setInteligencia(14);
            heroi.setCarisma(12);
            heroi.setDefesa(10);
            heroi.setPoderMagico(18);
            heroi.setResistenciaMagica(18);
        }
    }
}