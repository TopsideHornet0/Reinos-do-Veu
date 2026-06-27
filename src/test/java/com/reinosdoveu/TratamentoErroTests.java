package com.reinosdoveu;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.request.IniciarCombateRequest;
import com.reinosdoveu.dto.request.UsarHabilidadeRequest;
import com.reinosdoveu.dto.response.CombateResponse;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.service.CombateService;
import com.reinosdoveu.service.HeroiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc(addFilters = false)
class TratamentoErroTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private CombateService combateService;

    @Autowired
    private CriaturaRepository criaturaRepository;

    @Test
    void deveRetornarBadRequestQuandoHeroiUsaHabilidadeDeOutraClasse() throws Exception {
        HeroiRequest heroiRequest = new HeroiRequest();
        heroiRequest.setNome("Mago Teste");
        heroiRequest.setClasse(ClasseHeroi.MAGO);

        HeroiResponse heroi = heroiService.criar(heroiRequest);

        Criatura goblin = criaturaRepository.findByNome("Goblin Saqueador")
                .orElseThrow();

        IniciarCombateRequest iniciarCombateRequest = new IniciarCombateRequest();
        iniciarCombateRequest.setHeroiId(heroi.getId());
        iniciarCombateRequest.setCriaturaId(goblin.getId());

        CombateResponse combate = combateService.iniciar(iniciarCombateRequest);

        UsarHabilidadeRequest request = new UsarHabilidadeRequest();

        // ID 1 normalmente é Golpe de Ferro, habilidade de CAVALEIRO
        request.setHabilidadeId(1L);

        mockMvc.perform(post("/api/combates/" + combate.getCombateId() + "/habilidade")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem", containsString("Essa habilidade pertence à classe")));
    }
}