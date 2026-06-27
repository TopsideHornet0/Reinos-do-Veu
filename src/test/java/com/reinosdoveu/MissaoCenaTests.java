package com.reinosdoveu;

import com.reinosdoveu.dto.response.MissaoCenaResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.repository.MissaoRepository;
import com.reinosdoveu.service.MissaoCenaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class MissaoCenaTests {

    @Autowired
    private MissaoCenaService missaoCenaService;

    @Autowired
    private CidadeRepository cidadeRepository;

    @Autowired
    private CriaturaRepository criaturaRepository;

    @Autowired
    private MissaoRepository missaoRepository;

    @Test
    void deveRetornarCenaDeIntroducaoDaMissao() {
        Cidade cidade = new Cidade(
                null,
                "Valdoria",
                "O Coração do Reino coberto pela névoa escura.",
                1,
                1
        );

        Cidade cidadeSalva = cidadeRepository.save(cidade);

        Criatura criatura = new Criatura(
                null,
                "Goblin Saqueador",
                1,
                30,
                8,
                2,
                70,
                25,
                10
        );

        Criatura criaturaSalva = criaturaRepository.save(criatura);

        Missao missao = new Missao();
        missao.setTitulo("Os Sinos na Névoa");
        missao.setDescricao("O herói acorda em Valdoria com os sinos tocando sozinhos.");
        missao.setCidadeId(cidadeSalva.getId());
        missao.setCriaturaId(criaturaSalva.getId());
        missao.setNivelRecomendado(1);
        missao.setXpRecompensa(50);
        missao.setOuroRecompensa(20);
        missao.setMissaoFinal(false);
        missao.setOrdemNaRegiao(1);
        missao.setChefeRegional(false);
        missao.setInimigosTexto("Goblins Saqueadores");
        missao.setTextoIntroducao("Os sinos de Valdoria tocaram sozinhos ao amanhecer.");
        missao.setTextoVitoria("A névoa recua por alguns instantes.");
        missao.setTextoDerrota("A névoa engole as ruas novamente.");
        missao.setRevelacaoHistoria("Primeiro sinal da energia de Nhar’Zul tocando Véu.");
        missao.setImagemSugerida("valdoria_sinos_nevoa");
        missao.setSomAmbiente("sinos_distantes_nevoa");

        Missao missaoSalva = missaoRepository.save(missao);

        MissaoCenaResponse response = missaoCenaService.buscarCena(
                missaoSalva.getId(),
                "INTRODUCAO"
        );

        assertNotNull(response);
        assertEquals(missaoSalva.getId(), response.getMissaoId());
        assertEquals("Os Sinos na Névoa", response.getTituloMissao());
        assertEquals("Valdoria", response.getRegiao());
        assertEquals(1, response.getOrdemNaRegiao());
        assertFalse(response.isChefeRegional());
        assertFalse(response.isMissaoFinal());
        assertEquals("INTRODUCAO", response.getTipoCena());
        assertEquals("Os sinos de Valdoria tocaram sozinhos ao amanhecer.", response.getTexto());
        assertEquals("Goblins Saqueadores", response.getInimigosTexto());
        assertEquals("Primeiro sinal da energia de Nhar’Zul tocando Véu.", response.getRevelacaoHistoria());
        assertEquals("valdoria_sinos_nevoa", response.getImagemSugerida());
        assertEquals("sinos_distantes_nevoa", response.getSomAmbiente());
        assertEquals("INICIAR_COMBATE", response.getProximaAcao());
    }

    @Test
    void deveRetornarCenaDeVitoriaDaMissao() {
        Cidade cidade = cidadeRepository.save(new Cidade(
                null,
                "Valdoria",
                "O Coração do Reino.",
                1,
                1
        ));

        Criatura criatura = criaturaRepository.save(new Criatura(
                null,
                "Goblin Saqueador",
                1,
                30,
                8,
                2,
                70,
                25,
                10
        ));

        Missao missao = new Missao();
        missao.setTitulo("Os Sinos na Névoa");
        missao.setDescricao("Primeira missão de Valdoria.");
        missao.setCidadeId(cidade.getId());
        missao.setCriaturaId(criatura.getId());
        missao.setNivelRecomendado(1);
        missao.setXpRecompensa(50);
        missao.setOuroRecompensa(20);
        missao.setTextoVitoria("O herói salva os moradores presos na praça.");

        Missao missaoSalva = missaoRepository.save(missao);

        MissaoCenaResponse response = missaoCenaService.buscarCena(
                missaoSalva.getId(),
                "VITORIA"
        );

        assertNotNull(response);
        assertEquals("VITORIA", response.getTipoCena());
        assertEquals("O herói salva os moradores presos na praça.", response.getTexto());
        assertEquals("CONTINUAR_CAMPANHA", response.getProximaAcao());
    }

    @Test
    void deveRetornarErroQuandoTipoDeCenaForInvalido() {
        Cidade cidade = cidadeRepository.save(new Cidade(
                null,
                "Valdoria",
                "O Coração do Reino.",
                1,
                1
        ));

        Criatura criatura = criaturaRepository.save(new Criatura(
                null,
                "Goblin Saqueador",
                1,
                30,
                8,
                2,
                70,
                25,
                10
        ));

        Missao missao = new Missao();
        missao.setTitulo("Os Sinos na Névoa");
        missao.setDescricao("Primeira missão de Valdoria.");
        missao.setCidadeId(cidade.getId());
        missao.setCriaturaId(criatura.getId());
        missao.setNivelRecomendado(1);
        missao.setXpRecompensa(50);
        missao.setOuroRecompensa(20);

        Missao missaoSalva = missaoRepository.save(missao);

        RuntimeException erro = assertThrows(
                RuntimeException.class,
                () -> missaoCenaService.buscarCena(missaoSalva.getId(), "CINEMATICA")
        );

        assertEquals("Tipo de cena inválido. Use: INTRODUCAO, VITORIA ou DERROTA.", erro.getMessage());
    }
}