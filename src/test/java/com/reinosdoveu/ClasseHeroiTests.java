package com.reinosdoveu;

import com.reinosdoveu.dto.response.ClasseHeroiResponse;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.service.ClasseHeroiService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClasseHeroiTests {

    @Test
    void deveListarTodasAsClassesDisponiveis() {
        ClasseHeroiService service = new ClasseHeroiService();

        List<ClasseHeroiResponse> classes = service.listarClasses();

        assertEquals(5, classes.size());

assertTrue(classes.stream().anyMatch(classe -> classe.getClasse() == ClasseHeroi.CAVALEIRO_DO_VEU));
assertTrue(classes.stream().anyMatch(classe -> classe.getClasse() == ClasseHeroi.ARQUEIRA_SOMBRIA));
assertTrue(classes.stream().anyMatch(classe -> classe.getClasse() == ClasseHeroi.MAGA_RUNICA));
assertTrue(classes.stream().anyMatch(classe -> classe.getClasse() == ClasseHeroi.BARBARO_DAS_MONTANHAS));
assertTrue(classes.stream().anyMatch(classe -> classe.getClasse() == ClasseHeroi.LADINO_DAS_CINZAS));

        assertTrue(classes.stream().anyMatch(ClasseHeroiResponse::isRecomendadoParaIniciantes));
    }
}