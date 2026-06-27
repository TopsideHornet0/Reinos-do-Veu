package com.reinosdoveu;

import org.junit.jupiter.api.Test;

import com.reinosdoveu.dto.response.GuiaApiResponse;

import static org.junit.jupiter.api.Assertions.*;

class GuiaApiTests {

    @Test
    void guiaDeveTerPassosIniciaisDoJogo() {
        var controller = new com.reinosdoveu.controller.GuiaController();

        GuiaApiResponse guia = controller.fluxoInicial();

        assertNotNull(guia);
        assertEquals("Guia inicial - Reinos do Véu", guia.getTitulo());
        assertFalse(guia.getPassos().isEmpty());
        assertTrue(guia.getPassos().size() >= 8);

        boolean temCriacaoHeroi = guia.getPassos()
                .stream()
                .anyMatch(passo -> passo.getEndpoint().equals("/api/herois"));

        boolean temMissoesDisponiveis = guia.getPassos()
                .stream()
                .anyMatch(passo -> passo.getEndpoint().equals("/api/herois/1/missoes-disponiveis"));

        boolean temCombate = guia.getPassos()
                .stream()
                .anyMatch(passo -> passo.getEndpoint().equals("/api/combates/1/habilidade"));

        assertTrue(temCriacaoHeroi);
        assertTrue(temMissoesDisponiveis);
        assertTrue(temCombate);
    }
}