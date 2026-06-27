package com.reinosdoveu;

import com.reinosdoveu.dto.response.HeroiSeasonResponse;
import com.reinosdoveu.service.HeroiSeasonService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HeroiSeasonTests {

    @Test
    void deveRetornarCincoHeroisOficiaisDaSeasonUm() {
        HeroiSeasonService service = new HeroiSeasonService();

        List<HeroiSeasonResponse> herois = service.listarHeroisSeasonUm();

        assertNotNull(herois);
        assertEquals(5, herois.size());

        assertTrue(herois.stream()
                .anyMatch(heroi -> heroi.getNome().equals("Cavaleiro do Véu")));

        assertTrue(herois.stream()
                .anyMatch(heroi -> heroi.getNome().equals("Arqueira Sombria")));

        assertTrue(herois.stream()
                .anyMatch(heroi -> heroi.getNome().equals("Maga Rúnica")));

        assertTrue(herois.stream()
                .anyMatch(heroi -> heroi.getNome().equals("Bárbaro das Montanhas")));

        assertTrue(herois.stream()
                .anyMatch(heroi -> heroi.getNome().equals("Ladino das Cinzas")));
    }

    @Test
    void deveRetornarArmasIniciaisDosHerois() {
        HeroiSeasonService service = new HeroiSeasonService();

        List<HeroiSeasonResponse> herois = service.listarHeroisSeasonUm();

        assertTrue(herois.stream()
                .anyMatch(heroi -> heroi.getArmaInicial().equals("Espada do Juramento")));

        assertTrue(herois.stream()
                .anyMatch(heroi -> heroi.getArmaInicial().equals("Arco da Lua Partida")));

        assertTrue(herois.stream()
                .anyMatch(heroi -> heroi.getArmaInicial().equals("Cajado de Lunária")));

        assertTrue(herois.stream()
                .anyMatch(heroi -> heroi.getArmaInicial().equals("Machado de Pedra Negra")));

        assertTrue(herois.stream()
                .anyMatch(heroi -> heroi.getArmaInicial().equals("Adagas da Cinza Fria")));
    }
}