package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.request.IniciarCombateRequest;
import com.reinosdoveu.dto.request.UsarHabilidadeRequest;
import com.reinosdoveu.dto.response.CombateResponse;
import com.reinosdoveu.dto.response.HabilidadeResponse;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.service.CombateService;
import com.reinosdoveu.service.HabilidadeService;
import com.reinosdoveu.service.HeroiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class ReinosDoVeuApplicationTests {

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private HabilidadeService habilidadeService;

    @Autowired
    private CombateService combateService;

    @Autowired
    private CriaturaRepository criaturaRepository;

    @Test
    void deveCriarHeroiListarHabilidadesIniciarCombateEUsarHabilidade() {
        HeroiRequest heroiRequest = new HeroiRequest();
        heroiRequest.setNome("Arthan Valorian");
        heroiRequest.setClasse(ClasseHeroi.MAGO);

        HeroiResponse heroi = heroiService.criar(heroiRequest);

        assertNotNull(heroi.getId());
        assertEquals("Arthan Valorian", heroi.getNome());
        assertEquals(ClasseHeroi.MAGO, heroi.getClasse());
        assertTrue(heroi.getManaMaxima() > 0);
        assertTrue(heroi.getPoderMagico() > 0);

        List<HabilidadeResponse> habilidades = habilidadeService.listarPorHeroi(heroi.getId());

        assertFalse(habilidades.isEmpty());
        assertEquals(4, habilidades.size());

        HabilidadeResponse habilidade = habilidades.get(0);

        assertNotNull(habilidade.getId());
        assertNotNull(habilidade.getNome());
        assertNotNull(habilidade.getAnimacao());
        assertNotNull(habilidade.getSom());

        Criatura goblin = criaturaRepository.findByNome("Goblin Saqueador")
                .orElseThrow(() -> new RuntimeException("Goblin não encontrado no teste."));

        IniciarCombateRequest iniciarCombateRequest = new IniciarCombateRequest();
        iniciarCombateRequest.setHeroiId(heroi.getId());
        iniciarCombateRequest.setCriaturaId(goblin.getId());

        CombateResponse combateIniciado = combateService.iniciar(iniciarCombateRequest);

        assertNotNull(combateIniciado.getCombateId());
        assertEquals("Goblin Saqueador", combateIniciado.getCriatura());
        assertTrue(combateIniciado.getTurnosMaximos() >= 5);

        UsarHabilidadeRequest usarHabilidadeRequest = new UsarHabilidadeRequest();
        usarHabilidadeRequest.setHabilidadeId(habilidade.getId());

        CombateResponse resposta = combateService.usarHabilidade(
                combateIniciado.getCombateId(),
                usarHabilidadeRequest
        );

        assertNotNull(resposta.getMensagem());
        assertEquals(habilidade.getNome(), resposta.getHabilidadeUsada());
        assertEquals(habilidade.getAnimacao(), resposta.getAnimacao());
        assertEquals(habilidade.getSom(), resposta.getSom());
        assertTrue(resposta.getManaHeroi() < heroi.getManaAtual());
    }
}