package com.reinosdoveu;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
class CriacaoHeroiValidacaoTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveRetornarErroAmigavelQuandoClasseForInvalida() throws Exception {
        String body = """
                {
                  "nome": "Teste",
                  "classe": "GUERREIRO"
                }
                """;

        mockMvc.perform(post("/api/herois")
                        .header("Authorization", basicAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem", containsString("Classe de herói inválida")))
                .andExpect(jsonPath("$.mensagem", containsString("CAVALEIRO")))
                .andExpect(jsonPath("$.mensagem", containsString("MAGO")));
    }

    @Test
    void deveRetornarErroQuandoNomeForVazio() throws Exception {
        String body = """
                {
                  "nome": "",
                  "classe": "MAGO"
                }
                """;

        mockMvc.perform(post("/api/herois")
                        .header("Authorization", basicAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem").value("Existem campos inválidos na requisição."))
                .andExpect(jsonPath("$.campos.nome", containsString("O nome do herói é obrigatório")));
    }

    private String basicAuthHeader() {
        String usuarioSenha = "admin:admin123";

        String encoded = Base64.getEncoder()
                .encodeToString(usuarioSenha.getBytes(StandardCharsets.UTF_8));

        return "Basic " + encoded;
    }
}