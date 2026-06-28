package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.dto.response.MissaoResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.CidadeRepository;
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
    private CidadeRepository cidadeRepository;

    @Autowired
    private MissaoRepository missaoRepository;

    @Autowired
    private ProgressoService progressoService;

    @Test
    void deveMostrarPrimeiraMissaoDeValdoriaDisponivelParaHeroiNovo() {
        HeroiResponse heroi = criarHeroi();
        Cidade valdoria = buscarCidade("Valdoria");

        List<MissaoResponse> missoes = missaoService.listarPorCidade(
                valdoria.getId(),
                heroi.getId()
        );

        MissaoResponse primeiraMissao = buscarMissaoResponse(missoes, "Os Sinos na Névoa");

        assertTrue(primeiraMissao.isDisponivel());
        assertFalse(primeiraMissao.isBloqueada());
        assertFalse(primeiraMissao.isConcluida());
        assertNull(primeiraMissao.getMotivoBloqueio());
    }

    @Test
    void deveMostrarSegundaMissaoDeValdoriaBloqueadaParaHeroiNovo() {
        HeroiResponse heroi = criarHeroi();
        Cidade valdoria = buscarCidade("Valdoria");

        List<MissaoResponse> missoes = missaoService.listarPorCidade(
                valdoria.getId(),
                heroi.getId()
        );

        MissaoResponse segundaMissao = buscarMissaoResponse(missoes, "A Estrada dos Mercadores");

        assertFalse(segundaMissao.isDisponivel());
        assertTrue(segundaMissao.isBloqueada());
        assertFalse(segundaMissao.isConcluida());
        assertTrue(segundaMissao.getMotivoBloqueio().contains("A próxima missão correta é"));
        assertTrue(segundaMissao.getMotivoBloqueio().contains("Os Sinos na Névoa"));
    }

    @Test
    void deveMostrarMissaoFinalBloqueadaEnquantoOitoRegioesNaoForamConcluidas() {
        HeroiResponse heroi = criarHeroi();

        Missao missaoFinal = missaoRepository.findFirstByMissaoFinalTrue()
                .orElseThrow(() -> new RuntimeException("Missão final não encontrada."));

        MissaoResponse response = missaoService.buscarPorId(
                missaoFinal.getId(),
                heroi.getId()
        );

        assertFalse(response.isDisponivel());
        assertTrue(response.isBloqueada());
        assertFalse(response.isConcluida());
        assertTrue(response.getMotivoBloqueio().contains("Malakar"));
        assertTrue(response.getMotivoBloqueio().contains("bloqueada"));
    }

    @Test
    void deveMostrarMissaoConcluidaComoNaoDisponivelENaoBloqueada() {
        HeroiResponse heroi = criarHeroi();

        Missao primeiraMissao = buscarMissao("Os Sinos na Névoa");

        progressoService.registrarVitoriaMissao(
                heroi.getId(),
                primeiraMissao.getCidadeId(),
                primeiraMissao.getId()
        );

        MissaoResponse response = missaoService.buscarPorId(
                primeiraMissao.getId(),
                heroi.getId()
        );

        assertFalse(response.isDisponivel());
        assertFalse(response.isBloqueada());
        assertTrue(response.isConcluida());
        assertEquals("Missão já concluída por esse herói.", response.getMotivoBloqueio());
    }

    private HeroiResponse criarHeroi() {
        HeroiRequest request = new HeroiRequest();
        request.setNome("Luke do Véu");
        request.setClasse(ClasseHeroi.CAVALEIRO_DO_VEU);

        return heroiService.criar(request);
    }

    private Cidade buscarCidade(String nome) {
        return cidadeRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Cidade não encontrada no teste: " + nome));
    }

    private Missao buscarMissao(String titulo) {
        return missaoRepository.findByTitulo(titulo)
                .orElseThrow(() -> new RuntimeException("Missão não encontrada no teste: " + titulo));
    }

    private MissaoResponse buscarMissaoResponse(List<MissaoResponse> missoes, String titulo) {
        return missoes.stream()
                .filter(missao -> missao.getTitulo().equals(titulo))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Missão não encontrada na resposta: " + titulo));
    }
}