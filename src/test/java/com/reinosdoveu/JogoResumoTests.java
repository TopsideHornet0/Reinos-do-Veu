package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.dto.response.JogoResumoResponse;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.service.HeroiService;
import com.reinosdoveu.service.JogoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class JogoResumoTests {

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private JogoService jogoService;

    @Test
    void deveCarregarResumoInicialDoJogoParaHeroi() {
        HeroiRequest request = new HeroiRequest();
        request.setNome("Resumo Heroico");
        request.setClasse(ClasseHeroi.MAGO);

        HeroiResponse heroi = heroiService.criar(request);

        JogoResumoResponse resumo = jogoService.buscarResumo(heroi.getId());

        assertNotNull(resumo);
        assertNotNull(resumo.getHeroi());
        assertNotNull(resumo.getCampanha());
        assertNotNull(resumo.getMissoesDisponiveis());
        assertNotNull(resumo.getHabilidades());
        assertNotNull(resumo.getMensagem());

        assertEquals("Resumo Heroico", resumo.getHeroi().getNome());
        assertEquals(ClasseHeroi.MAGO, resumo.getHeroi().getClasse());

        assertEquals("Valdoria", resumo.getCampanha().getCidadeAtualNome());

        assertFalse(resumo.getMissoesDisponiveis().isEmpty());
        assertEquals(4, resumo.getHabilidades().size());

        assertNull(resumo.getCombateEmAndamento());
    }
}