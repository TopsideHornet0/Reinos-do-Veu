package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.request.IniciarCombateRequest;
import com.reinosdoveu.dto.response.CombateResponse;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.service.CombateService;
import com.reinosdoveu.service.HeroiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class CombateEmAndamentoTests {

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private CombateService combateService;

    @Autowired
    private CriaturaRepository criaturaRepository;

    @Test
    void naoDevePermitirIniciarOutroCombateSeHeroiJaTemCombateEmAndamento() {
        HeroiRequest heroiRequest = new HeroiRequest();
        heroiRequest.setNome("Herói Ocupado");
        heroiRequest.setClasse(ClasseHeroi.CAVALEIRO);

        HeroiResponse heroi = heroiService.criar(heroiRequest);

        Criatura goblin = criaturaRepository.findByNome("Goblin Saqueador")
                .orElseThrow();

        IniciarCombateRequest request = new IniciarCombateRequest();
        request.setHeroiId(heroi.getId());
        request.setCriaturaId(goblin.getId());

        CombateResponse primeiroCombate = combateService.iniciar(request);

        assertNotNull(primeiroCombate.getCombateId());

        RuntimeException erro = assertThrows(
                RuntimeException.class,
                () -> combateService.iniciar(request)
        );

        assertTrue(erro.getMessage().contains("já possui um combate em andamento"));
    }
}