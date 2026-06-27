package com.reinosdoveu;

import com.reinosdoveu.controller.LoreController;
import com.reinosdoveu.dto.response.IntroducaoJogoResponse;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoreControllerTests {

    @Test
    void introducaoDeveRetornarLoreInicialDoJogo() {
        LoreController controller = new LoreController();

        IntroducaoJogoResponse introducao = controller.introducao();

        assertNotNull(introducao);
        assertEquals("Reinos do Véu", introducao.getTitulo());
        assertEquals("Elyndor", introducao.getNomeReino());
        assertEquals("Malakar, o Bruxo Corrompido", introducao.getVilaoPrincipal());
        assertFalse(introducao.getCenas().isEmpty());
        assertTrue(introducao.getCenas().size() >= 5);
    }
}