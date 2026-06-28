package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.MissaoRepository;
import com.reinosdoveu.service.HeroiService;
import com.reinosdoveu.service.MissaoOrdemService;
import com.reinosdoveu.service.ProgressoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class MissaoOrdemTests {

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private MissaoRepository missaoRepository;

    @Autowired
    private ProgressoService progressoService;

    @Autowired
    private MissaoOrdemService missaoOrdemService;

    @Test
    void devePermitirPrimeiraMissaoDeValdoria() {
        HeroiResponse heroi = criarHeroi();

        Missao primeiraMissao = buscarMissao("Os Sinos na Névoa");

        assertDoesNotThrow(() -> missaoOrdemService.validarMissaoPodeSerIniciadaNaOrdem(
                heroi.getId(),
                primeiraMissao
        ));
    }

    @Test
    void naoDevePermitirSegundaMissaoAntesDaPrimeira() {
        HeroiResponse heroi = criarHeroi();

        Missao segundaMissao = buscarMissao("A Estrada dos Mercadores");

        RuntimeException erro = assertThrows(
                RuntimeException.class,
                () -> missaoOrdemService.validarMissaoPodeSerIniciadaNaOrdem(
                        heroi.getId(),
                        segundaMissao
                )
        );

        assertTrue(erro.getMessage().contains("A próxima missão correta é"));
        assertTrue(erro.getMessage().contains("Os Sinos na Névoa"));
    }

    @Test
    void devePermitirSegundaMissaoDepoisDaPrimeiraConcluida() {
        HeroiResponse heroi = criarHeroi();

        concluirMissao(heroi.getId(), "Os Sinos na Névoa");

        Missao segundaMissao = buscarMissao("A Estrada dos Mercadores");

        assertDoesNotThrow(() -> missaoOrdemService.validarMissaoPodeSerIniciadaNaOrdem(
                heroi.getId(),
                segundaMissao
        ));
    }

    @Test
    void naoDevePermitirEldranAntesDeConcluirChefeDeValdoria() {
        HeroiResponse heroi = criarHeroi();

        Missao missaoEldran = buscarMissao("Uivos Entre as Árvores");

        RuntimeException erro = assertThrows(
                RuntimeException.class,
                () -> missaoOrdemService.validarMissaoPodeSerIniciadaNaOrdem(
                        heroi.getId(),
                        missaoEldran
                )
        );

        assertTrue(erro.getMessage().contains("Região bloqueada"));
        assertTrue(erro.getMessage().contains("Valdoria"));
    }

    @Test
    void devePermitirEldranDepoisDeConcluirChefeDeValdoria() {
        HeroiResponse heroi = criarHeroi();

        concluirMissao(heroi.getId(), "Os Sinos na Névoa");
        concluirMissao(heroi.getId(), "A Estrada dos Mercadores");
        concluirMissao(heroi.getId(), "O Celeiro das Sombras");
        concluirMissao(heroi.getId(), "A Capela Abandonada");
        concluirMissao(heroi.getId(), "O Cavaleiro Caído");

        Missao missaoEldran = buscarMissao("Uivos Entre as Árvores");

        assertDoesNotThrow(() -> missaoOrdemService.validarMissaoPodeSerIniciadaNaOrdem(
                heroi.getId(),
                missaoEldran
        ));
    }

    @Test
    void naoDevePermitirMissaoFinalAntesDasOitoRegioes() {
        HeroiResponse heroi = criarHeroi();

        Missao malakar = buscarMissao("Malakar, o Arauto da Primeira Fenda");

        RuntimeException erro = assertThrows(
                RuntimeException.class,
                () -> missaoOrdemService.validarMissaoPodeSerIniciadaNaOrdem(
                        heroi.getId(),
                        malakar
                )
        );

        assertTrue(erro.getMessage().contains("missão final contra Malakar ainda está bloqueada"));
    }

    private HeroiResponse criarHeroi() {
        HeroiRequest request = new HeroiRequest();
        request.setNome("Luke do Véu");
        request.setClasse(ClasseHeroi.CAVALEIRO_DO_VEU);

        return heroiService.criar(request);
    }

    private void concluirMissao(Long heroiId, String tituloMissao) {
        Missao missao = buscarMissao(tituloMissao);

        progressoService.registrarVitoriaMissao(
                heroiId,
                missao.getCidadeId(),
                missao.getId()
        );
    }

    private Missao buscarMissao(String titulo) {
        return missaoRepository.findByTitulo(titulo)
                .orElseThrow(() -> new RuntimeException("Missão não encontrada no teste: " + titulo));
    }
}