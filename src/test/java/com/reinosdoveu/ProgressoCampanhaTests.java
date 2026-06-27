package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.dto.response.ProgressoResultadoResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.entity.ProgressoMissao;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.enums.StatusProgressoMissao;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.repository.MissaoRepository;
import com.reinosdoveu.repository.ProgressoMissaoRepository;
import com.reinosdoveu.service.HeroiService;
import com.reinosdoveu.service.ProgressoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ProgressoCampanhaTests {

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

    @Autowired
    private ProgressoMissaoRepository progressoMissaoRepository;

    @Test
    void deveRegistrarVitoriaEAtualizarProgressoDaCidade() {
        HeroiResponse heroi = criarHeroi("Tharion, o Iniciante");

        Cidade valdoria = buscarCidade("Valdoria");
        Criatura goblin = buscarCriatura("Goblin Saqueador");

        Missao missao = criarMissaoTeste(
                "Teste - A Primeira Vitória",
                valdoria,
                goblin
        );

        ProgressoResultadoResponse resultado = progressoService.registrarVitoriaMissao(
                heroi.getId(),
                valdoria.getId(),
                missao.getId()
        );

        assertEquals(1, resultado.getMissoesVencidas());
        assertEquals(5, resultado.getMissoesNecessarias());
        assertFalse(resultado.isCidadeConcluida());
        assertNull(resultado.getProximaCidadeLiberada());

        ProgressoMissao progressoMissao = progressoMissaoRepository
                .findByHeroiIdAndMissaoId(heroi.getId(), missao.getId())
                .orElseThrow();

        assertEquals(StatusProgressoMissao.CONCLUIDA, progressoMissao.getStatus());
        assertEquals(1, progressoMissao.getTentativas());
        assertEquals(1, progressoMissao.getVitorias());
        assertEquals(0, progressoMissao.getDerrotas());
    }

    @Test
    void deveResetarMissaoQuandoHeroiPerde() {
        HeroiResponse heroi = criarHeroi("Darian, o Derrotado");

        Cidade valdoria = buscarCidade("Valdoria");
        Criatura goblin = buscarCriatura("Goblin Saqueador");

        Missao missao = criarMissaoTeste(
                "Teste - Missão Perdida",
                valdoria,
                goblin
        );

        ProgressoResultadoResponse resultado = progressoService.registrarDerrotaMissao(
                heroi.getId(),
                valdoria.getId(),
                missao.getId()
        );

        assertEquals(0, resultado.getMissoesVencidas());
        assertEquals(5, resultado.getMissoesNecessarias());
        assertFalse(resultado.isCidadeConcluida());
        assertTrue(resultado.getMensagemProgresso().contains("resetada"));

        ProgressoMissao progressoMissao = progressoMissaoRepository
                .findByHeroiIdAndMissaoId(heroi.getId(), missao.getId())
                .orElseThrow();

        assertEquals(StatusProgressoMissao.DISPONIVEL, progressoMissao.getStatus());
        assertEquals(1, progressoMissao.getTentativas());
        assertEquals(0, progressoMissao.getVitorias());
        assertEquals(1, progressoMissao.getDerrotas());
    }

    @Test
    void deveConcluirCidadeELiberarProximaCidadeAposCincoVitorias() {
        HeroiResponse heroi = criarHeroi("Eldric, o Conquistador");

        Cidade valdoria = buscarCidade("Valdoria");
        Cidade bosque = buscarCidade("Eldran");
        Criatura goblin = buscarCriatura("Goblin Saqueador");

        List<Missao> missoes = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            missoes.add(criarMissaoTeste(
                    "Teste - Vitória " + i,
                    valdoria,
                    goblin
            ));
        }

        ProgressoResultadoResponse ultimoResultado = null;

        for (Missao missao : missoes) {
            ultimoResultado = progressoService.registrarVitoriaMissao(
                    heroi.getId(),
                    valdoria.getId(),
                    missao.getId()
            );
        }

        assertNotNull(ultimoResultado);
        assertEquals(5, ultimoResultado.getMissoesVencidas());
        assertEquals(5, ultimoResultado.getMissoesNecessarias());
        assertTrue(ultimoResultado.isCidadeConcluida());
        assertEquals(bosque.getId(), ultimoResultado.getProximaCidadeId());
        assertEquals("Eldran", ultimoResultado.getProximaCidadeLiberada());
    }

    @Test
    void naoDeveContarDuasVezesAMesmaMissaoConcluida() {
        HeroiResponse heroi = criarHeroi("Kael, o Repetidor");

        Cidade valdoria = buscarCidade("Valdoria");
        Criatura goblin = buscarCriatura("Goblin Saqueador");

        Missao missao = criarMissaoTeste(
                "Teste - Missão Repetida",
                valdoria,
                goblin
        );

        ProgressoResultadoResponse primeiraVitoria = progressoService.registrarVitoriaMissao(
                heroi.getId(),
                valdoria.getId(),
                missao.getId()
        );

        ProgressoResultadoResponse segundaVitoria = progressoService.registrarVitoriaMissao(
                heroi.getId(),
                valdoria.getId(),
                missao.getId()
        );

        assertEquals(1, primeiraVitoria.getMissoesVencidas());
        assertEquals(1, segundaVitoria.getMissoesVencidas());
        assertTrue(segundaVitoria.getMensagemProgresso().contains("já estava concluída"));
    }

    private HeroiResponse criarHeroi(String nome) {
        HeroiRequest request = new HeroiRequest();
        request.setNome(nome);
        request.setClasse(ClasseHeroi.CAVALEIRO);

        return heroiService.criar(request);
    }

    private Cidade buscarCidade(String nome) {
        return cidadeRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Cidade não encontrada no teste: " + nome));
    }

    private Criatura buscarCriatura(String nome) {
        return criaturaRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Criatura não encontrada no teste: " + nome));
    }

    private Missao criarMissaoTeste(String titulo, Cidade cidade, Criatura criatura) {
        Missao missao = new Missao();

        missao.setTitulo(titulo);
        missao.setDescricao("Missão criada apenas para teste automático.");
        missao.setCidadeId(cidade.getId());
        missao.setCriaturaId(criatura.getId());
        missao.setNivelRecomendado(1);
        missao.setXpRecompensa(100);
        missao.setOuroRecompensa(25);
        missao.setMissaoFinal(false);
        missao.setFinalBom("Final bom do teste.");
        missao.setFinalRuim("Final ruim do teste.");

        return missaoRepository.save(missao);
    }
}