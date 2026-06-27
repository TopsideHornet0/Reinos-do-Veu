package com.reinosdoveu.service;

import com.reinosdoveu.dto.request.JogadorRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.dto.response.JogadorResponse;
import com.reinosdoveu.entity.Jogador;
import com.reinosdoveu.repository.HeroiRepository;
import com.reinosdoveu.repository.JogadorRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JogadorService {

    private final JogadorRepository jogadorRepository;
    private final HeroiRepository heroiRepository;
    private final PasswordEncoder passwordEncoder;

    public JogadorService(
            JogadorRepository jogadorRepository,
            HeroiRepository heroiRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.jogadorRepository = jogadorRepository;
        this.heroiRepository = heroiRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public JogadorResponse criar(JogadorRequest request) {
        String emailNormalizado = normalizarEmail(request.getEmail());

        if (jogadorRepository.existsByEmail(emailNormalizado)) {
            throw new RuntimeException("Já existe um jogador cadastrado com o e-mail: " + emailNormalizado);
        }

        Jogador jogador = new Jogador();
        jogador.setNome(request.getNome());
        jogador.setEmail(emailNormalizado);
        jogador.setSenhaHash(passwordEncoder.encode(request.getSenha()));

        Jogador salvo = jogadorRepository.save(jogador);

        return new JogadorResponse(salvo, 0);
    }

    public List<JogadorResponse> listar() {
        return jogadorRepository.findAll()
                .stream()
                .map(jogador -> new JogadorResponse(
                        jogador,
                        heroiRepository.findByJogadorId(jogador.getId()).size()
                ))
                .toList();
    }

    public JogadorResponse buscarPorId(Long jogadorId) {
        Jogador jogador = buscarEntidadePorId(jogadorId);

        int totalHerois = heroiRepository.findByJogadorId(jogadorId).size();

        return new JogadorResponse(jogador, totalHerois);
    }

    public List<HeroiResponse> listarHeroisDoJogador(Long jogadorId) {
        buscarEntidadePorId(jogadorId);

        return heroiRepository.findByJogadorId(jogadorId)
                .stream()
                .map(HeroiResponse::new)
                .toList();
    }

    public Jogador buscarEntidadePorId(Long jogadorId) {
        return jogadorRepository.findById(jogadorId)
                .orElseThrow(() -> new RuntimeException("Jogador não encontrado com ID: " + jogadorId));
    }

    private String normalizarEmail(String email) {
        return email.trim().toLowerCase();
    }
}