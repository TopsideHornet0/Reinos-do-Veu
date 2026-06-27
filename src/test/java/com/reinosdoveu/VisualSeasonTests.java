package com.reinosdoveu;

import com.reinosdoveu.dto.response.VisualSeasonResponse;
import com.reinosdoveu.service.VisualService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VisualSeasonTests {

    @Test
    void deveRetornarBibliaVisualDaSeasonUm() {
        VisualService service = new VisualService();

        VisualSeasonResponse response = service.buscarVisualSeasonUm();

        assertNotNull(response);
        assertEquals(1, response.getSeason());
        assertEquals("O Arauto da Primeira Fenda", response.getTitulo());
        assertNotNull(response.getDirecaoVisual());
        assertNotNull(response.getEstiloGeral());
        assertNotNull(response.getInterfaceDoJogo());
        assertNotNull(response.getFormatoDasCenas());

        assertFalse(response.getItensVisuais().isEmpty());

        assertTrue(response.getItensVisuais().stream()
                .anyMatch(item -> item.getNome().equals("Cavaleiro do Véu")));

        assertTrue(response.getItensVisuais().stream()
                .anyMatch(item -> item.getNome().equals("Valdoria")));

        assertTrue(response.getItensVisuais().stream()
                .anyMatch(item -> item.getNome().equals("Malakar, o Arauto da Primeira Fenda")));

        assertTrue(response.getItensVisuais().stream()
                .anyMatch(item -> item.getCategoria().equals("HERÓI")));

        assertTrue(response.getItensVisuais().stream()
                .anyMatch(item -> item.getCategoria().equals("REGIÃO")));

        assertTrue(response.getItensVisuais().stream()
                .anyMatch(item -> item.getCategoria().equals("CHEFE")));

        assertTrue(response.getItensVisuais().stream()
                .anyMatch(item -> item.getCategoria().equals("INIMIGO")));
    }
}