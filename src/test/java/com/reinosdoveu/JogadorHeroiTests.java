package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.request.JogadorRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.dto.response.JogadorResponse;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.service.HeroiService;
import com.reinosdoveu.service.JogadorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class JogadorHeroiTests {

    @Autowired
    private JogadorService jogadorService;

    @Autowired
    private HeroiService heroiService;

    @Test
    void deveCriarJogadorEVincularHeroiAoJogador() {
        JogadorRequest jogadorRequest = new JogadorRequest();
        jogadorRequest.setNome("João Testador");
        jogadorRequest.setEmail("joao.teste@reinosdoveu.com");
        jogadorRequest.setSenha("123456");

        JogadorResponse jogador = jogadorService.criar(jogadorRequest);

        assertNotNull(jogador.getId());
        assertEquals("João Testador", jogador.getNome());
        assertEquals("joao.teste@reinosdoveu.com", jogador.getEmail());
        assertEquals(0, jogador.getTotalHerois());

        HeroiRequest heroiRequest = new HeroiRequest();
        heroiRequest.setJogadorId(jogador.getId());
        heroiRequest.setNome("Luke, o Arcano");
        heroiRequest.setClasse(ClasseHeroi.MAGO);

        HeroiResponse heroi = heroiService.criar(heroiRequest);

        assertNotNull(heroi.getId());
        assertEquals(jogador.getId(), heroi.getJogadorId());
        assertEquals("Luke, o Arcano", heroi.getNome());
        assertEquals(ClasseHeroi.MAGO, heroi.getClasse());

        List<HeroiResponse> heroisDoJogador = jogadorService.listarHeroisDoJogador(jogador.getId());

        assertEquals(1, heroisDoJogador.size());
        assertEquals(heroi.getId(), heroisDoJogador.get(0).getId());

        JogadorResponse jogadorAtualizado = jogadorService.buscarPorId(jogador.getId());

        assertEquals(1, jogadorAtualizado.getTotalHerois());
    }

    @Test
    void naoDeveCriarHeroiParaJogadorInexistente() {
        HeroiRequest heroiRequest = new HeroiRequest();
        heroiRequest.setJogadorId(999999L);
        heroiRequest.setNome("Herói Perdido");
        heroiRequest.setClasse(ClasseHeroi.CAVALEIRO);

        RuntimeException erro = assertThrows(
                RuntimeException.class,
                () -> heroiService.criar(heroiRequest)
        );

        assertTrue(erro.getMessage().contains("Jogador não encontrado"));
    }
}