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
class MissaoListagemOrdemTests {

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
    void deveMostrarApenasPrimeiraMissaoDeValdoriaComoDisponivelParaHeroiNovo() {
        HeroiResponse heroi = criarHeroi();
        Cidade valdoria = buscarCidade("Valdoria");

        List<MissaoResponse> missoes = missaoService.listarPorCidade(valdoria.getId(), heroi.getId());

        MissaoResponse primeira = buscarMissaoResponse(missoes, "Os Sinos na Névoa");
        MissaoResponse segunda = buscarMissaoResponse(missoes, "A Estrada dos Mercadores");

        assertTrue(primeira.isDisponivel());
        assertFalse(primeira.isBloqueada());

        assertFalse(segunda.isDisponivel());
        assertTrue(segunda.isBloqueada());
        assertTrue(segunda.getMotivoBloqueio().contains("A próxima missão correta é"));
    }

    @Test
    void deveMostrarSegundaMissaoComoDisponivelDepoisDaPrimeiraConcluida() {
        HeroiResponse heroi = criarHeroi();
        Cidade valdoria = buscarCidade("Valdoria");

        concluirMissao(heroi.getId(), "Os Sinos na Névoa");

        List<MissaoResponse> missoes = missaoService.listarPorCidade(valdoria.getId(), heroi.getId());

        MissaoResponse primeira = buscarMissaoResponse(missoes, "Os Sinos na Névoa");
        MissaoResponse segunda = buscarMissaoResponse(missoes, "A Estrada dos Mercadores");
        MissaoResponse terceira = buscarMissaoResponse(missoes, "O Celeiro das Sombras");

        assertFalse(primeira.isDisponivel());
        assertFalse(primeira.isBloqueada());
        assertTrue(primeira.isConcluida());

        assertTrue(segunda.isDisponivel());
        assertFalse(segunda.isBloqueada());

        assertFalse(terceira.isDisponivel());
        assertTrue(terceira.isBloqueada());
    }

    @Test
    void listarDisponiveisDoHeroiDeveRetornarSomenteAProximaMissaoCorreta() {
        HeroiResponse heroi = criarHeroi();

        List<MissaoResponse> disponiveis = missaoService.listarDisponiveisDoHeroi(heroi.getId());

        assertEquals(1, disponiveis.size());
        assertEquals("Os Sinos na Névoa", disponiveis.get(0).getTitulo());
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