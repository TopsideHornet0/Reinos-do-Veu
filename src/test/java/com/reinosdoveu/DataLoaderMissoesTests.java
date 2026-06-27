package com.reinosdoveu;

import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.MissaoRepository;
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
class DataLoaderMissoesTests {

    @Autowired
    private CidadeRepository cidadeRepository;

    @Autowired
    private MissaoRepository missaoRepository;

    @Test
    void deveCarregarOitoRegioesOficiaisDaSeasonUm() {
        validarRegiaoExiste("Valdoria");
        validarRegiaoExiste("Eldran");
        validarRegiaoExiste("Drakmor");
        validarRegiaoExiste("Lunária");
        validarRegiaoExiste("Nocthar");
        validarRegiaoExiste("Auralis");
        validarRegiaoExiste("Solkar");
        validarRegiaoExiste("Khar’Duun");
    }

    @Test
    void cadaRegiaoOficialDeveTerCincoMissoesPrincipais() {
        validarCincoMissoesPrincipais("Valdoria");
        validarCincoMissoesPrincipais("Eldran");
        validarCincoMissoesPrincipais("Drakmor");
        validarCincoMissoesPrincipais("Lunária");
        validarCincoMissoesPrincipais("Nocthar");
        validarCincoMissoesPrincipais("Auralis");
        validarCincoMissoesPrincipais("Solkar");
        validarCincoMissoesPrincipais("Khar’Duun");
    }

    @Test
    void cadaRegiaoOficialDeveTerUmChefeRegional() {
        validarUmChefeRegional("Valdoria");
        validarUmChefeRegional("Eldran");
        validarUmChefeRegional("Drakmor");
        validarUmChefeRegional("Lunária");
        validarUmChefeRegional("Nocthar");
        validarUmChefeRegional("Auralis");
        validarUmChefeRegional("Solkar");
        validarUmChefeRegional("Khar’Duun");
    }

    @Test
    void deveCarregarMissaoFinalContraMalakar() {
        Missao missaoFinal = missaoRepository.findFirstByMissaoFinalTrue()
                .orElseThrow(() -> new RuntimeException("Missão final não encontrada."));

        assertEquals("Malakar, o Arauto da Primeira Fenda", missaoFinal.getTitulo());
        assertTrue(missaoFinal.isMissaoFinal());
        assertFalse(missaoFinal.isChefeRegional());
        assertEquals(1, missaoFinal.getOrdemNaRegiao());
        assertNotNull(missaoFinal.getTextoIntroducao());
        assertNotNull(missaoFinal.getTextoVitoria());
        assertNotNull(missaoFinal.getTextoDerrota());
        assertNotNull(missaoFinal.getRevelacaoHistoria());
    }

    @Test
    void deveCarregarQuarentaEUmaMissoesDaSeasonUm() {
        List<Missao> missoes = missaoRepository.findAll();

        assertEquals(41, missoes.size());

        long missoesFinais = missoes.stream()
                .filter(Missao::isMissaoFinal)
                .count();

        long chefesRegionais = missoes.stream()
                .filter(Missao::isChefeRegional)
                .count();

        assertEquals(1, missoesFinais);
        assertEquals(8, chefesRegionais);
    }

    private void validarRegiaoExiste(String nomeRegiao) {
        Cidade cidade = cidadeRepository.findByNome(nomeRegiao)
                .orElseThrow(() -> new RuntimeException("Região não encontrada no teste: " + nomeRegiao));

        assertNotNull(cidade.getId());
        assertEquals(nomeRegiao, cidade.getNome());
    }

    private void validarCincoMissoesPrincipais(String nomeRegiao) {
        Cidade cidade = buscarRegiao(nomeRegiao);

        List<Missao> missoesPrincipais = missaoRepository.findByCidadeId(cidade.getId())
                .stream()
                .filter(missao -> !missao.isMissaoFinal())
                .toList();

        assertEquals(
                5,
                missoesPrincipais.size(),
                "A região " + nomeRegiao + " deve ter 5 missões principais."
        );

        assertTrue(missoesPrincipais.stream().anyMatch(missao -> missao.getOrdemNaRegiao() == 1));
        assertTrue(missoesPrincipais.stream().anyMatch(missao -> missao.getOrdemNaRegiao() == 2));
        assertTrue(missoesPrincipais.stream().anyMatch(missao -> missao.getOrdemNaRegiao() == 3));
        assertTrue(missoesPrincipais.stream().anyMatch(missao -> missao.getOrdemNaRegiao() == 4));
        assertTrue(missoesPrincipais.stream().anyMatch(missao -> missao.getOrdemNaRegiao() == 5));
    }

    private void validarUmChefeRegional(String nomeRegiao) {
        Cidade cidade = buscarRegiao(nomeRegiao);

        long chefesRegionais = missaoRepository.findByCidadeId(cidade.getId())
                .stream()
                .filter(Missao::isChefeRegional)
                .count();

        assertEquals(
                1,
                chefesRegionais,
                "A região " + nomeRegiao + " deve ter exatamente 1 chefe regional."
        );
    }

    private Cidade buscarRegiao(String nomeRegiao) {
        return cidadeRepository.findByNome(nomeRegiao)
                .orElseThrow(() -> new RuntimeException("Região não encontrada no teste: " + nomeRegiao));
    }
}