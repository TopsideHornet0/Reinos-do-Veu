package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.CampanhaStatusResponse;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.HeroiRepository;
import com.reinosdoveu.repository.MissaoRepository;
import com.reinosdoveu.service.CampanhaService;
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
class CampanhaStatusTests {

    @Autowired
    private HeroiService heroiService;

    @Autowired
    private HeroiRepository heroiRepository;

    @Autowired
    private CampanhaService campanhaService;

    @Autowired
    private ProgressoService progressoService;

    @Autowired
    private CidadeRepository cidadeRepository;

    @Autowired
    private MissaoRepository missaoRepository;

    @Test
    void deveMostrarStatusInicialDaCampanhaEmValdoria() {
        HeroiResponse heroi = criarHeroi("Iniciante de Elyndor", ClasseHeroi.MAGO);

        CampanhaStatusResponse status = campanhaService.buscarStatus(heroi.getId());

        assertNotNull(status);
        assertEquals(heroi.getId(), status.getHeroiId());
        assertEquals("Iniciante de Elyndor", status.getNomeHeroi());
        assertEquals("Valdoria", status.getCidadeAtualNome());

        assertEquals(0, status.getMissoesVencidas());
        assertEquals(5, status.getMissoesNecessarias());
        assertFalse(status.isCidadeConcluida());
        assertFalse(status.isCampanhaFinalizada());

        assertNotNull(status.getProximaMissaoId());
        assertNotNull(status.getProximaMissaoTitulo());
        assertNotNull(status.getMensagem());
    }

    @Test
    void deveAvancarParaBosqueDeNarthQuandoValdoriaForConcluida() {
        HeroiResponse heroi = criarHeroi("Guardião de Valdoria", ClasseHeroi.CAVALEIRO);

        Cidade valdoria = cidadeRepository.findByNome("Valdoria")
                .orElseThrow();

        List<Missao> missoesValdoria = missaoRepository.findByCidadeId(valdoria.getId())
                .stream()
                .filter(missao -> !missao.isMissaoFinal())
                .limit(5)
                .toList();

        assertEquals(5, missoesValdoria.size());

        for (Missao missao : missoesValdoria) {
            progressoService.registrarVitoriaMissao(
                    heroi.getId(),
                    valdoria.getId(),
                    missao.getId()
            );
        }

        /*
         * Como este teste registra vitórias direto pelo ProgressoService,
         * ele não passa pelo CombateService.
         *
         * No jogo real, o CombateService daria XP e o herói subiria de nível.
         * Aqui simulamos esse avanço para liberar a próxima cidade.
         */
        Heroi heroiEntidade = heroiRepository.findById(heroi.getId())
                .orElseThrow();

        heroiEntidade.setNivel(8);
        heroiEntidade.setXp(1800);
        heroiRepository.save(heroiEntidade);

        CampanhaStatusResponse status = campanhaService.buscarStatus(heroi.getId());

        assertNotNull(status);
        assertEquals("Eldran", status.getCidadeAtualNome());

        assertEquals(0, status.getMissoesVencidas());
        assertEquals(5, status.getMissoesNecessarias());
        assertFalse(status.isCidadeConcluida());
        assertFalse(status.isCampanhaFinalizada());

        assertNotNull(status.getProximaMissaoId());
        assertNotNull(status.getProximaMissaoTitulo());
        assertNotNull(status.getMensagem());
    }

    private HeroiResponse criarHeroi(String nome, ClasseHeroi classe) {
        HeroiRequest request = new HeroiRequest();
        request.setNome(nome);
        request.setClasse(classe);

        return heroiService.criar(request);
    }
}