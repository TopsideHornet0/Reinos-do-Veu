package com.reinosdoveu;

import com.reinosdoveu.dto.ClasseHeroiResponse;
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

        assertTrue(classes.stream().anyMatch(c -> c.getClasse() == ClasseHeroi.CAVALEIRO));
        assertTrue(classes.stream().anyMatch(c -> c.getClasse() == ClasseHeroi.LADINO));
        assertTrue(classes.stream().anyMatch(c -> c.getClasse() == ClasseHeroi.MAGO));
        assertTrue(classes.stream().anyMatch(c -> c.getClasse() == ClasseHeroi.BARDO));
        assertTrue(classes.stream().anyMatch(c -> c.getClasse() == ClasseHeroi.CLERIGO));

        assertTrue(classes.stream().anyMatch(ClasseHeroiResponse::isRecomendadoParaIniciantes));
    }
}