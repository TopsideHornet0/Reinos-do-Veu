package com.reinosdoveu;

import com.reinosdoveu.dto.response.SeasonMissoesResponse;
import com.reinosdoveu.service.SeasonService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SeasonOneMissoesTests {

    @Test
    void deveRetornarAsQuarentaEUmaMissoesDaSeasonUm() {
        SeasonService service = new SeasonService();

        SeasonMissoesResponse response = service.listarMissoesSeasonUm();

        assertNotNull(response);
        assertEquals(1, response.getSeason());
        assertEquals("O Arauto da Primeira Fenda", response.getTituloSeason());
        assertEquals("Véu", response.getMundo());
        assertEquals(41, response.getTotalMissoes());
        assertEquals(41, response.getMissoes().size());

        assertEquals("Os Sinos na Névoa", response.getMissoes().get(0).getTitulo());
        assertEquals("Valdoria", response.getMissoes().get(0).getRegiao());

        assertEquals("Malakar, o Arauto da Primeira Fenda", response.getMissoes().get(40).getTitulo());
        assertTrue(response.getMissoes().get(40).isMissaoFinal());

        long chefesRegionais = response.getMissoes()
                .stream()
                .filter(missao -> missao.isChefeRegional())
                .count();

        assertEquals(8, chefesRegionais);
    }
}