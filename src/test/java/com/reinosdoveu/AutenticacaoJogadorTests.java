package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.request.JogadorRequest;
import com.reinosdoveu.dto.request.LoginRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.dto.response.JogadorResponse;
import com.reinosdoveu.dto.response.LoginResponse;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.service.AutenticacaoService;
import com.reinosdoveu.service.HeroiService;
import com.reinosdoveu.service.JogadorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class AutenticacaoJogadorTests {

    @Autowired
    private JogadorService jogadorService;

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private AutenticacaoService autenticacaoService;

    @Test
    void deveFazerLoginDoJogadorERetornarHerois() {
        JogadorResponse jogador = criarJogador();

        HeroiResponse heroi = criarHeroi(jogador.getId());

        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail("LOGIN.TESTE@REINOSDOVEU.COM");
        loginRequest.setSenha("123456");

        LoginResponse response = autenticacaoService.login(loginRequest);

        assertTrue(response.isAutenticado());
        assertNotNull(response.getJogador());
        assertEquals(jogador.getId(), response.getJogador().getId());
        assertEquals("login.teste@reinosdoveu.com", response.getJogador().getEmail());

        assertNotNull(response.getHerois());
        assertEquals(1, response.getHerois().size());
        assertEquals(heroi.getId(), response.getHerois().get(0).getId());

        assertNotNull(response.getMensagem());
        assertTrue(response.getMensagem().contains("Login realizado"));
    }

    @Test
    void naoDeveFazerLoginComSenhaErrada() {
        criarJogador();

        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail("login.teste@reinosdoveu.com");
        loginRequest.setSenha("senhaerrada");

        RuntimeException erro = assertThrows(
                RuntimeException.class,
                () -> autenticacaoService.login(loginRequest)
        );

        assertEquals("E-mail ou senha inválidos.", erro.getMessage());
    }

    private JogadorResponse criarJogador() {
        JogadorRequest jogadorRequest = new JogadorRequest();
        jogadorRequest.setNome("Login Teste");
        jogadorRequest.setEmail("login.teste@reinosdoveu.com");
        jogadorRequest.setSenha("123456");

        return jogadorService.criar(jogadorRequest);
    }

    private HeroiResponse criarHeroi(Long jogadorId) {
        HeroiRequest heroiRequest = new HeroiRequest();
        heroiRequest.setJogadorId(jogadorId);
        heroiRequest.setNome("Herói do Login");
        heroiRequest.setClasse(ClasseHeroi.MAGO);

        return heroiService.criar(heroiRequest);
    }
}