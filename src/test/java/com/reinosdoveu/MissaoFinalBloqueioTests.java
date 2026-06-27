package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.repository.MissaoRepository;
import com.reinosdoveu.service.HeroiService;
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
class MissaoFinalBloqueioTests {

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private ProgressoService progressoService;

    @Autowired
    private CidadeRepository cidadeRepository;

    @Autowired
    private CriaturaRepository criaturaRepository;

    @Autowired
    private MissaoRepository missaoRepository;

    @Test
    void missaoFinalDeveFicarBloqueadaAteCidadeSerConcluida() {
        HeroiResponse heroi = criarHeroi();

        Cidade valdoria = cidadeRepository.findByNome("Valdoria")
                .orElseThrow();

        Criatura goblin = criaturaRepository.findByNome("Goblin Saqueador")
                .orElseThrow();

        Missao missaoFinal = criarMissaoFinalDeTeste(valdoria, goblin);

        RuntimeException erro = assertThrows(
                RuntimeException.class,
                () -> progressoService.validarMissaoPodeSerIniciada(heroi.getId(), missaoFinal)
        );

        assertTrue(erro.getMessage().contains("Missão final bloqueada"));

        List<Missao> missoesValdoria = missaoRepository.findByCidadeId(valdoria.getId())
                .stream()
                .filter(missao -> !missao.isMissaoFinal())
                .limit(5)
                .toList();

        for (Missao missao : missoesValdoria) {
            progressoService.registrarVitoriaMissao(
                    heroi.getId(),
                    valdoria.getId(),
                    missao.getId()
            );
        }

        assertDoesNotThrow(() -> progressoService.validarMissaoPodeSerIniciada(
                heroi.getId(),
                missaoFinal
        ));
    }

    private HeroiResponse criarHeroi() {
        HeroiRequest request = new HeroiRequest();
        request.setNome("Guardião do Véu");
        request.setClasse(ClasseHeroi.CAVALEIRO);

        return heroiService.criar(request);
    }

    private Missao criarMissaoFinalDeTeste(Cidade cidade, Criatura criatura) {
        Missao missao = new Missao();

        missao.setTitulo("Teste - Desafio Final de Valdoria");
        missao.setDescricao("Missão final criada apenas para teste automático.");
        missao.setCidadeId(cidade.getId());
        missao.setCriaturaId(criatura.getId());
        missao.setNivelRecomendado(1);
        missao.setXpRecompensa(200);
        missao.setOuroRecompensa(50);
        missao.setMissaoFinal(true);
        missao.setFinalBom("Você venceu o desafio final de teste.");
        missao.setFinalRuim("Você falhou no desafio final de teste.");

        return missaoRepository.save(missao);
    }
}