package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.dto.response.MissaoResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.repository.MissaoRepository;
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
class MissaoDisponibilidadeTests {

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private MissaoService missaoService;

    @Autowired
    private ProgressoService progressoService;

    @Autowired
    private CidadeRepository cidadeRepository;

    @Autowired
    private CriaturaRepository criaturaRepository;

    @Autowired
    private MissaoRepository missaoRepository;

    @Test
    void deveMostrarMissaoFinalBloqueadaEnquantoCidadeNaoFoiConcluida() {
        HeroiResponse heroi = criarHeroi();

        Cidade valdoria = cidadeRepository.findByNome("Valdoria")
                .orElseThrow();

        Criatura goblin = criaturaRepository.findByNome("Goblin Saqueador")
                .orElseThrow();

        Missao missaoFinal = criarMissaoFinalDeTeste(valdoria, goblin);

        MissaoResponse responseBloqueada = missaoService.buscarPorId(
                missaoFinal.getId(),
                heroi.getId()
        );

        assertFalse(responseBloqueada.isDisponivel());
        assertTrue(responseBloqueada.isBloqueada());
        assertTrue(responseBloqueada.getMotivoBloqueio().contains("Missão final bloqueada"));

        List<Missao> missoesComuns = missaoRepository.findByCidadeId(valdoria.getId())
                .stream()
                .filter(missao -> !missao.isMissaoFinal())
                .limit(5)
                .toList();

        for (Missao missao : missoesComuns) {
            progressoService.registrarVitoriaMissao(
                    heroi.getId(),
                    valdoria.getId(),
                    missao.getId()
            );
        }

        MissaoResponse responseLiberada = missaoService.buscarPorId(
                missaoFinal.getId(),
                heroi.getId()
        );

        assertTrue(responseLiberada.isDisponivel());
        assertFalse(responseLiberada.isBloqueada());
        assertNull(responseLiberada.getMotivoBloqueio());
    }

    private HeroiResponse criarHeroi() {
        HeroiRequest request = new HeroiRequest();
        request.setNome("Guardião de Valdoria");
        request.setClasse(ClasseHeroi.CAVALEIRO);

        return heroiService.criar(request);
    }

    private Missao criarMissaoFinalDeTeste(Cidade cidade, Criatura criatura) {
        Missao missao = new Missao();

        missao.setTitulo("Teste - Boss de Valdoria");
        missao.setDescricao("Missão final criada apenas para teste automático.");
        missao.setCidadeId(cidade.getId());
        missao.setCriaturaId(criatura.getId());
        missao.setNivelRecomendado(1);
        missao.setXpRecompensa(200);
        missao.setOuroRecompensa(50);
        missao.setMissaoFinal(true);
        missao.setFinalBom("Você venceu o boss de teste.");
        missao.setFinalRuim("Você perdeu para o boss de teste.");

        return missaoRepository.save(missao);
    }
}