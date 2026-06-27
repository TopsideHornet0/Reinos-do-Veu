package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.dto.response.MissaoResponse;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.service.HeroiService;
import com.reinosdoveu.service.MissaoService;
import com.reinosdoveu.service.ProgressoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class MissoesDisponiveisHeroiTests {

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private MissaoService missaoService;

    @Autowired
    private ProgressoService progressoService;

    @Test
    void deveListarMissoesDisponiveisDaCidadeAtualDoHeroi() {
        HeroiResponse heroi = criarHeroi();

        List<MissaoResponse> missoesDisponiveis = missaoService.listarDisponiveisDoHeroi(heroi.getId());

        assertFalse(missoesDisponiveis.isEmpty());

        assertTrue(missoesDisponiveis.stream()
                .allMatch(MissaoResponse::isDisponivel));

        assertTrue(missoesDisponiveis.stream()
                .noneMatch(MissaoResponse::isBloqueada));

        assertTrue(missoesDisponiveis.stream()
                .allMatch(missao -> missao.getCidadeNome().equals("Valdoria")));
    }

    @Test
    void missaoConcluidaNaoDeveAparecerComoDisponivel() {
        HeroiResponse heroi = criarHeroi();

        List<MissaoResponse> missoesAntes = missaoService.listarDisponiveisDoHeroi(heroi.getId());

        assertFalse(missoesAntes.isEmpty());

        MissaoResponse primeiraMissao = missoesAntes.get(0);

        progressoService.registrarVitoriaMissao(
                heroi.getId(),
                primeiraMissao.getCidadeId(),
                primeiraMissao.getId()
        );

        List<MissaoResponse> missoesDepois = missaoService.listarDisponiveisDoHeroi(heroi.getId());

        boolean aindaAparece = missoesDepois.stream()
                .anyMatch(missao -> missao.getId().equals(primeiraMissao.getId()));

        assertFalse(aindaAparece);
    }

    private HeroiResponse criarHeroi() {
        HeroiRequest request = new HeroiRequest();
        request.setNome("Explorador de Missões");
        request.setClasse(ClasseHeroi.CAVALEIRO);

        return heroiService.criar(request);
    }
}