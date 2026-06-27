package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.request.IniciarCombateRequest;
import com.reinosdoveu.dto.response.CombateEstadoResponse;
import com.reinosdoveu.dto.response.CombateResponse;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.enums.StatusCombate;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.service.CombateService;
import com.reinosdoveu.service.HeroiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class CombateEstadoTests {

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private CombateService combateService;

    @Autowired
    private CriaturaRepository criaturaRepository;

    @Test
    void deveBuscarEstadoAtualDoCombateComHabilidadesDisponiveis() {
        HeroiRequest heroiRequest = new HeroiRequest();
        heroiRequest.setNome("Mago do Estado");
        heroiRequest.setClasse(ClasseHeroi.MAGO);

        HeroiResponse heroi = heroiService.criar(heroiRequest);

        Criatura goblin = criaturaRepository.findByNome("Goblin Saqueador")
                .orElseThrow();

        IniciarCombateRequest iniciarCombateRequest = new IniciarCombateRequest();
        iniciarCombateRequest.setHeroiId(heroi.getId());
        iniciarCombateRequest.setCriaturaId(goblin.getId());

        CombateResponse combate = combateService.iniciar(iniciarCombateRequest);

        CombateEstadoResponse estado = combateService.buscarEstado(combate.getCombateId());

        assertEquals(combate.getCombateId(), estado.getCombateId());
        assertEquals(heroi.getId(), estado.getHeroiId());
        assertEquals("Mago do Estado", estado.getNomeHeroi());
        assertEquals(ClasseHeroi.MAGO, estado.getClasseHeroi());

        assertEquals("Goblin Saqueador", estado.getNomeCriatura());

        assertEquals(StatusCombate.EM_ANDAMENTO, estado.getStatus());

        assertTrue(estado.getVidaAtualHeroi() > 0);
        assertTrue(estado.getVidaAtualCriatura() > 0);

        assertEquals(4, estado.getHabilidadesDisponiveis().size());

        boolean temBolaDeFogo = estado.getHabilidadesDisponiveis()
                .stream()
                .anyMatch(habilidade -> habilidade.getNome().equals("Bola de Fogo"));

        assertTrue(temBolaDeFogo);
        assertTrue(estado.getMensagem().contains("Combate em andamento"));
    }
}