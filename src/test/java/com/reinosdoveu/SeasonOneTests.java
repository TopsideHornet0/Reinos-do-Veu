package com.reinosdoveu;

import com.reinosdoveu.dto.response.SeasonResumoResponse;
import com.reinosdoveu.service.SeasonService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SeasonOneTests {

    @Test
    void deveRetornarResumoOficialDaSeasonUm() {
        SeasonService seasonService = new SeasonService();

        SeasonResumoResponse response = seasonService.buscarSeasonUm();

        assertNotNull(response);
        assertEquals(1, response.getNumero());
        assertEquals("Season 1", response.getTitulo());
        assertEquals("O Arauto da Primeira Fenda", response.getSubtitulo());
        assertEquals("Véu", response.getMundo());
        assertEquals("Malakar, o Arauto da Primeira Fenda", response.getVilaoPrincipal());

        assertEquals(8, response.getTotalRegioes());
        assertEquals(40, response.getTotalMissoesPrincipais());
        assertEquals(8, response.getTotalChefesRegionais());
        assertEquals(1, response.getTotalMissoesFinais());

        assertNotNull(response.getRegioes());
        assertEquals(8, response.getRegioes().size());

        assertTrue(response.getRegioes().stream()
                .anyMatch(regiao -> regiao.getNome().equals("Valdoria")));

        assertTrue(response.getRegioes().stream()
                .anyMatch(regiao -> regiao.getNome().equals("Khar’Duun")));

        assertTrue(response.getGanchoProximaSeason().contains("8 Cavaleiros de Nhar’Zul"));
    }
}