package com.reinosdoveu;

import com.reinosdoveu.entity.Habilidade;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.repository.HabilidadeRepository;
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
class HabilidadesOficiaisTests {

    @Autowired
    private HabilidadeRepository habilidadeRepository;

    @Test
    void cadaHeroiOficialDeveTerQuatroHabilidades() {
        validarQuantidadeMinima(ClasseHeroi.CAVALEIRO_DO_VEU);
        validarQuantidadeMinima(ClasseHeroi.ARQUEIRA_SOMBRIA);
        validarQuantidadeMinima(ClasseHeroi.MAGA_RUNICA);
        validarQuantidadeMinima(ClasseHeroi.BARBARO_DAS_MONTANHAS);
        validarQuantidadeMinima(ClasseHeroi.LADINO_DAS_CINZAS);
    }

    @Test
    void deveCarregarHabilidadesMarcantesDosHeroisOficiais() {
        validarHabilidadeExiste("Corte do Juramento", ClasseHeroi.CAVALEIRO_DO_VEU);
        validarHabilidadeExiste("Flecha da Lua Partida", ClasseHeroi.ARQUEIRA_SOMBRIA);
        validarHabilidadeExiste("Runa de Fogo", ClasseHeroi.MAGA_RUNICA);
        validarHabilidadeExiste("Machado Quebra-Selos", ClasseHeroi.BARBARO_DAS_MONTANHAS);
        validarHabilidadeExiste("Adagas da Noite Eterna", ClasseHeroi.LADINO_DAS_CINZAS);
    }

    private void validarQuantidadeMinima(ClasseHeroi classeHeroi) {
        List<Habilidade> habilidades = habilidadeRepository.findByClassePermitida(classeHeroi);

        assertTrue(
                habilidades.size() >= 4,
                "A classe " + classeHeroi + " deve ter pelo menos 4 habilidades."
        );
    }

    private void validarHabilidadeExiste(String nome, ClasseHeroi classeHeroi) {
        Habilidade habilidade = habilidadeRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Habilidade não encontrada: " + nome));

        assertEquals(classeHeroi, habilidade.getClassePermitida());
        assertNotNull(habilidade.getDescricao());
        assertNotNull(habilidade.getTipo());
        assertNotNull(habilidade.getElemento());
        assertTrue(habilidade.getPoder() > 0);
        assertTrue(habilidade.getChanceAcerto() > 0);
    }
}