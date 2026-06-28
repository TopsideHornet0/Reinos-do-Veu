package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.CampanhaFluxoResponse;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.MissaoRepository;
import com.reinosdoveu.service.CampanhaFluxoService;
import com.reinosdoveu.service.HeroiService;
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
class CampanhaFluxoTests {

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private CampanhaFluxoService campanhaFluxoService;

    @Autowired
    private ProgressoService progressoService;

    @Autowired
    private MissaoRepository missaoRepository;

    @Test
    void deveComecarEmValdoriaNaPrimeiraMissao() {
        HeroiResponse heroi = criarHeroi();

        CampanhaFluxoResponse fluxo = campanhaFluxoService.buscarFluxo(heroi.getId());

        assertNotNull(fluxo);
        assertEquals(heroi.getId(), fluxo.getHeroiId());
        assertFalse(fluxo.isCampanhaFinalizada());
        assertFalse(fluxo.isMissaoFinalDisponivel());

        assertEquals("Valdoria", fluxo.getProximaRegiao());
        assertEquals("Os Sinos na Névoa", fluxo.getProximaMissaoTitulo());

        assertEquals(8, fluxo.getRegioes().size());

        assertTrue(fluxo.getRegioes().stream()
                .anyMatch(regiao -> regiao.getNome().equals("Valdoria")
                        && regiao.isDesbloqueada()
                        && regiao.isAtual()));

        assertTrue(fluxo.getRegioes().stream()
                .anyMatch(regiao -> regiao.getNome().equals("Eldran")
                        && !regiao.isDesbloqueada()));
    }

    @Test
    void deveAvancarParaSegundaMissaoDeValdoriaDepoisDaPrimeiraVitoria() {
        HeroiResponse heroi = criarHeroi();

        Missao primeiraMissao = buscarMissao("Os Sinos na Névoa");

        progressoService.registrarVitoriaMissao(
                heroi.getId(),
                primeiraMissao.getCidadeId(),
                primeiraMissao.getId()
        );

        CampanhaFluxoResponse fluxo = campanhaFluxoService.buscarFluxo(heroi.getId());

        assertEquals("Valdoria", fluxo.getProximaRegiao());
        assertEquals("A Estrada dos Mercadores", fluxo.getProximaMissaoTitulo());
    }

    @Test
    void deveLiberarEldranDepoisDeConcluirChefeRegionalDeValdoria() {
        HeroiResponse heroi = criarHeroi();

        concluirMissao(heroi.getId(), "Os Sinos na Névoa");
        concluirMissao(heroi.getId(), "A Estrada dos Mercadores");
        concluirMissao(heroi.getId(), "O Celeiro das Sombras");
        concluirMissao(heroi.getId(), "A Capela Abandonada");
        concluirMissao(heroi.getId(), "O Cavaleiro Caído");

        CampanhaFluxoResponse fluxo = campanhaFluxoService.buscarFluxo(heroi.getId());

        assertEquals("Eldran", fluxo.getProximaRegiao());
        assertEquals("Uivos Entre as Árvores", fluxo.getProximaMissaoTitulo());

        assertTrue(fluxo.getRegioes().stream()
                .anyMatch(regiao -> regiao.getNome().equals("Valdoria")
                        && regiao.isConcluida()));

        assertTrue(fluxo.getRegioes().stream()
                .anyMatch(regiao -> regiao.getNome().equals("Eldran")
                        && regiao.isDesbloqueada()
                        && regiao.isAtual()));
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