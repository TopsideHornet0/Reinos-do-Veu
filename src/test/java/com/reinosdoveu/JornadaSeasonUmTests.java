package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.CampanhaFluxoResponse;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.MissaoRepository;
import com.reinosdoveu.service.CampanhaFluxoService;
import com.reinosdoveu.service.HeroiService;
import com.reinosdoveu.service.MissaoOrdemService;
import com.reinosdoveu.service.ProgressoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class JornadaSeasonUmTests {

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private CidadeRepository cidadeRepository;

    @Autowired
    private MissaoRepository missaoRepository;

    @Autowired
    private ProgressoService progressoService;

    @Autowired
    private CampanhaFluxoService campanhaFluxoService;

    @Autowired
    private MissaoOrdemService missaoOrdemService;

    @Test
    void deveCompletarJornadaDaSeasonUmAteDerrotarMalakar() {
        HeroiResponse heroi = criarHeroi();

        CampanhaFluxoResponse fluxoInicial = campanhaFluxoService.buscarFluxo(heroi.getId());

        assertFalse(fluxoInicial.isCampanhaFinalizada());
        assertFalse(fluxoInicial.isMissaoFinalDisponivel());
        assertEquals("Valdoria", fluxoInicial.getProximaRegiao());
        assertEquals("Os Sinos na Névoa", fluxoInicial.getProximaMissaoTitulo());

        List<Cidade> regioes = cidadeRepository.findAllByOrderByNivelMinimoAsc();

        assertEquals(8, regioes.size());

        for (Cidade regiao : regioes) {
            List<Missao> missoesDaRegiao = missaoRepository.findByCidadeId(regiao.getId())
                    .stream()
                    .filter(missao -> !missao.isMissaoFinal())
                    .sorted(Comparator.comparingInt(Missao::getOrdemNaRegiao))
                    .toList();

            assertEquals(
                    5,
                    missoesDaRegiao.size(),
                    "A região " + regiao.getNome() + " deve ter 5 missões principais."
            );

            for (Missao missao : missoesDaRegiao) {
                CampanhaFluxoResponse fluxoAntesDaMissao = campanhaFluxoService.buscarFluxo(heroi.getId());

                assertEquals(regiao.getNome(), fluxoAntesDaMissao.getProximaRegiao());
                assertEquals(missao.getTitulo(), fluxoAntesDaMissao.getProximaMissaoTitulo());

                assertDoesNotThrow(() -> missaoOrdemService.validarMissaoPodeSerIniciadaNaOrdem(
                        heroi.getId(),
                        missao
                ));

                progressoService.registrarVitoriaMissao(
                        heroi.getId(),
                        missao.getCidadeId(),
                        missao.getId()
                );
            }

            CampanhaFluxoResponse fluxoDepoisDaRegiao = campanhaFluxoService.buscarFluxo(heroi.getId());

            assertTrue(fluxoDepoisDaRegiao.getRegioes().stream()
                    .anyMatch(regiaoProgresso -> regiaoProgresso.getNome().equals(regiao.getNome())
                            && regiaoProgresso.isConcluida()
                            && regiaoProgresso.isChefeRegionalConcluido()));
        }

        CampanhaFluxoResponse fluxoAntesDeMalakar = campanhaFluxoService.buscarFluxo(heroi.getId());

        assertFalse(fluxoAntesDeMalakar.isCampanhaFinalizada());
        assertTrue(fluxoAntesDeMalakar.isMissaoFinalDisponivel());
        assertEquals("Fortaleza Entre Véus", fluxoAntesDeMalakar.getProximaRegiao());
        assertEquals("Malakar, o Arauto da Primeira Fenda", fluxoAntesDeMalakar.getProximaMissaoTitulo());

        Missao malakar = missaoRepository.findFirstByMissaoFinalTrue()
                .orElseThrow(() -> new RuntimeException("Missão final contra Malakar não encontrada."));

        assertDoesNotThrow(() -> missaoOrdemService.validarMissaoPodeSerIniciadaNaOrdem(
                heroi.getId(),
                malakar
        ));

        progressoService.registrarVitoriaMissao(
                heroi.getId(),
                malakar.getCidadeId(),
                malakar.getId()
        );

        CampanhaFluxoResponse fluxoFinal = campanhaFluxoService.buscarFluxo(heroi.getId());

        assertTrue(fluxoFinal.isCampanhaFinalizada());
        assertFalse(fluxoFinal.isMissaoFinalDisponivel());
        assertNull(fluxoFinal.getProximaMissaoId());
        assertNull(fluxoFinal.getProximaMissaoTitulo());
        assertTrue(fluxoFinal.getMensagem().contains("Season 1 finalizada"));
    }

    private HeroiResponse criarHeroi() {
        HeroiRequest request = new HeroiRequest();
        request.setNome("Luke do Véu");
        request.setClasse(ClasseHeroi.CAVALEIRO_DO_VEU);

        return heroiService.criar(request);
    }
}