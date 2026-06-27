package com.reinosdoveu.service;

import com.reinosdoveu.dto.request.LoginRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.dto.response.JogadorResponse;
import com.reinosdoveu.dto.response.LoginResponse;
import com.reinosdoveu.entity.Jogador;
import com.reinosdoveu.repository.HeroiRepository;
import com.reinosdoveu.repository.JogadorRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutenticacaoService {

    private final JogadorRepository jogadorRepository;
    private final HeroiRepository heroiRepository;
    private final PasswordEncoder passwordEncoder;

    public AutenticacaoService(
            JogadorRepository jogadorRepository,
            HeroiRepository heroiRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.jogadorRepository = jogadorRepository;
        this.heroiRepository = heroiRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResponse login(LoginRequest request) {
        String emailNormalizado = normalizarEmail(request.getEmail());

        Jogador jogador = jogadorRepository.findByEmail(emailNormalizado)
                .orElseThrow(() -> new RuntimeException("E-mail ou senha inválidos."));

        boolean senhaCorreta = passwordEncoder.matches(
                request.getSenha(),
                jogador.getSenhaHash()
        );

        if (!senhaCorreta) {
            throw new RuntimeException("E-mail ou senha inválidos.");
        }

        List<HeroiResponse> herois = heroiRepository.findByJogadorId(jogador.getId())
                .stream()
                .map(HeroiResponse::new)
                .toList();

        JogadorResponse jogadorResponse = new JogadorResponse(
                jogador,
                herois.size()
        );

        String mensagem;

        if (herois.isEmpty()) {
            mensagem = "Login realizado. Nenhum herói encontrado. Crie seu primeiro herói para iniciar a jornada.";
        } else {
            mensagem = "Login realizado. Escolha um herói para continuar sua jornada.";
        }

        return new LoginResponse(
                true,
                jogadorResponse,
                herois,
                mensagem
        );
    }

    private String normalizarEmail(String email) {
        return email.trim().toLowerCase();
    }
}