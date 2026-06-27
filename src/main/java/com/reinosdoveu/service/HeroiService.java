package com.reinosdoveu.service;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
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
        aplicarArmaInicial(heroi);

        Heroi salvo = heroiRepository.save(heroi);

        return new HeroiResponse(salvo);
    }

    public List<HeroiResponse> listar() {
        return heroiRepository.findAll()
                .stream()
                .map(this::garantirAtributosNovos)
                .map(this::garantirArmaInicial)
                .map(HeroiResponse::new)
                .toList();
    }

    public List<HeroiResponse> listarPorJogador(Long jogadorId) {
        validarJogadorExistente(jogadorId);

        return heroiRepository.findByJogadorId(jogadorId)
                .stream()
                .map(this::garantirAtributosNovos)
                .map(this::garantirArmaInicial)
                .map(HeroiResponse::new)
                .toList();
    }

    public HeroiResponse descansar(Long heroiId) {
        Heroi heroi = buscarEntidadePorId(heroiId);

        garantirAtributosNovos(heroi);
        garantirArmaInicial(heroi);

        heroi.setVidaAtual(heroi.getVidaMaxima());
        heroi.setManaAtual(heroi.getManaMaxima());

        Heroi salvo = heroiRepository.save(heroi);

        return new HeroiResponse(salvo);
    }

    public Heroi buscarEntidadePorId(Long id) {
        Heroi heroi = heroiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Herói não encontrado com ID: " + id));

        heroi = garantirAtributosNovos(heroi);
        heroi = garantirArmaInicial(heroi);

        return heroi;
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

    private Heroi garantirArmaInicial(Heroi heroi) {
        if (heroi.getArmaAtual() != null && !heroi.getArmaAtual().isBlank()) {
            return heroi;
        }

        aplicarArmaInicial(heroi);

        return heroiRepository.save(heroi);
    }

    private void aplicarAtributosIniciais(Heroi heroi) {
        ClasseHeroi classe = heroi.getClasse();

        if (classe == ClasseHeroi.CAVALEIRO_DO_VEU || classe == ClasseHeroi.CAVALEIRO) {
            heroi.setVidaMaxima(130);
            heroi.setVidaAtual(130);
            heroi.setManaMaxima(40);
            heroi.setManaAtual(40);
            heroi.setForca(16);
            heroi.setAgilidade(8);
            heroi.setInteligencia(6);
            heroi.setCarisma(8);
            heroi.setDefesa(18);
            heroi.setPoderMagico(4);
            heroi.setResistenciaMagica(12);
            return;
        }

        if (classe == ClasseHeroi.ARQUEIRA_SOMBRIA) {
            heroi.setVidaMaxima(90);
            heroi.setVidaAtual(90);
            heroi.setManaMaxima(60);
            heroi.setManaAtual(60);
            heroi.setForca(10);
            heroi.setAgilidade(20);
            heroi.setInteligencia(9);
            heroi.setCarisma(8);
            heroi.setDefesa(8);
            heroi.setPoderMagico(6);
            heroi.setResistenciaMagica(8);
            return;
        }

        if (classe == ClasseHeroi.MAGA_RUNICA || classe == ClasseHeroi.MAGO) {
            heroi.setVidaMaxima(75);
            heroi.setVidaAtual(75);
            heroi.setManaMaxima(120);
            heroi.setManaAtual(120);
            heroi.setForca(5);
            heroi.setAgilidade(8);
            heroi.setInteligencia(22);
            heroi.setCarisma(9);
            heroi.setDefesa(5);
            heroi.setPoderMagico(24);
            heroi.setResistenciaMagica(16);
            return;
        }

        if (classe == ClasseHeroi.BARBARO_DAS_MONTANHAS) {
            heroi.setVidaMaxima(150);
            heroi.setVidaAtual(150);
            heroi.setManaMaxima(35);
            heroi.setManaAtual(35);
            heroi.setForca(24);
            heroi.setAgilidade(7);
            heroi.setInteligencia(5);
            heroi.setCarisma(6);
            heroi.setDefesa(12);
            heroi.setPoderMagico(2);
            heroi.setResistenciaMagica(9);
            return;
        }

        if (classe == ClasseHeroi.LADINO_DAS_CINZAS || classe == ClasseHeroi.LADINO) {
            heroi.setVidaMaxima(85);
            heroi.setVidaAtual(85);
            heroi.setManaMaxima(55);
            heroi.setManaAtual(55);
            heroi.setForca(11);
            heroi.setAgilidade(22);
            heroi.setInteligencia(9);
            heroi.setCarisma(10);
            heroi.setDefesa(7);
            heroi.setPoderMagico(5);
            heroi.setResistenciaMagica(7);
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
            return;
        }

        aplicarAtributosPadrao(heroi);
    }

    private void aplicarArmaInicial(Heroi heroi) {
        ClasseHeroi classe = heroi.getClasse();

        heroi.setEstagioArma(1);

        if (classe == ClasseHeroi.CAVALEIRO_DO_VEU || classe == ClasseHeroi.CAVALEIRO) {
            heroi.setArmaAtual("Espada do Juramento");
            heroi.setEvolucaoArma("Espada do Juramento → Lâmina do Primeiro Selo → Espada do Véu Desperto");
            heroi.setImagemSugerida("heroi_cavaleiro_do_veu");
            return;
        }

        if (classe == ClasseHeroi.ARQUEIRA_SOMBRIA) {
            heroi.setArmaAtual("Arco da Lua Partida");
            heroi.setEvolucaoArma("Arco da Lua Partida → Arco das Sombras Silenciosas → Arco do Eclipse");
            heroi.setImagemSugerida("heroi_arqueira_sombria");
            return;
        }

        if (classe == ClasseHeroi.MAGA_RUNICA || classe == ClasseHeroi.MAGO) {
            heroi.setArmaAtual("Cajado de Lunária");
            heroi.setEvolucaoArma("Cajado de Lunária → Cajado das Runas Partidas → Cajado do Véu Arcano");
            heroi.setImagemSugerida("heroi_maga_runica");
            return;
        }

        if (classe == ClasseHeroi.BARBARO_DAS_MONTANHAS) {
            heroi.setArmaAtual("Machado de Pedra Negra");
            heroi.setEvolucaoArma("Machado de Pedra Negra → Machado Vulcânico → Machado Quebra-Selos");
            heroi.setImagemSugerida("heroi_barbaro_das_montanhas");
            return;
        }

        if (classe == ClasseHeroi.LADINO_DAS_CINZAS || classe == ClasseHeroi.LADINO) {
            heroi.setArmaAtual("Adagas da Cinza Fria");
            heroi.setEvolucaoArma("Adagas da Cinza Fria → Adagas do Sussurro → Adagas da Noite Eterna");
            heroi.setImagemSugerida("heroi_ladino_das_cinzas");
            return;
        }

        if (classe == ClasseHeroi.BARDO) {
            heroi.setArmaAtual("Alaúde da Coragem");
            heroi.setEvolucaoArma("Alaúde da Coragem");
            heroi.setImagemSugerida("heroi_bardo");
            return;
        }

        if (classe == ClasseHeroi.CLERIGO) {
            heroi.setArmaAtual("Símbolo Sagrado");
            heroi.setEvolucaoArma("Símbolo Sagrado");
            heroi.setImagemSugerida("heroi_clerigo");
            return;
        }

        heroi.setArmaAtual("Arma Inicial");
        heroi.setEvolucaoArma("Arma Inicial");
        heroi.setImagemSugerida("heroi_generico");
    }

    private void aplicarAtributosPadrao(Heroi heroi) {
        heroi.setVidaMaxima(100);
        heroi.setVidaAtual(100);
        heroi.setManaMaxima(50);
        heroi.setManaAtual(50);
        heroi.setForca(10);
        heroi.setAgilidade(10);
        heroi.setInteligencia(10);
        heroi.setCarisma(10);
        heroi.setDefesa(10);
        heroi.setPoderMagico(5);
        heroi.setResistenciaMagica(5);
    }
}