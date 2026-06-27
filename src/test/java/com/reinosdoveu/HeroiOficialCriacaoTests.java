package com.reinosdoveu;

import com.reinosdoveu.dto.request.HeroiRequest;
import com.reinosdoveu.dto.response.HeroiResponse;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.service.HeroiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class HeroiOficialCriacaoTests {

    @Autowired
    private HeroiService heroiService;

    @Test
    void deveCriarCavaleiroDoVeuComAtributosOficiais() {
        HeroiResponse heroi = criarHeroi("Aldren do Véu", ClasseHeroi.CAVALEIRO_DO_VEU);

        assertEquals(ClasseHeroi.CAVALEIRO_DO_VEU, heroi.getClasse());
        assertEquals(130, heroi.getVidaMaxima());
        assertEquals(40, heroi.getManaMaxima());
        assertEquals(16, heroi.getForca());
        assertEquals(18, heroi.getDefesa());
    }

    @Test
    void deveCriarArqueiraSombriaComAtributosOficiais() {
        HeroiResponse heroi = criarHeroi("Nyra Sombria", ClasseHeroi.ARQUEIRA_SOMBRIA);

        assertEquals(ClasseHeroi.ARQUEIRA_SOMBRIA, heroi.getClasse());
        assertEquals(90, heroi.getVidaMaxima());
        assertEquals(60, heroi.getManaMaxima());
        assertEquals(20, heroi.getAgilidade());
        assertEquals(8, heroi.getDefesa());
    }

    @Test
    void deveCriarMagaRunicaComAtributosOficiais() {
        HeroiResponse heroi = criarHeroi("Runa de Lunária", ClasseHeroi.MAGA_RUNICA);

        assertEquals(ClasseHeroi.MAGA_RUNICA, heroi.getClasse());
        assertEquals(75, heroi.getVidaMaxima());
        assertEquals(120, heroi.getManaMaxima());
        assertEquals(22, heroi.getInteligencia());
        assertEquals(24, heroi.getPoderMagico());
    }

    @Test
    void deveCriarBarbaroDasMontanhasComAtributosOficiais() {
        HeroiResponse heroi = criarHeroi("Brak de Khar’Duun", ClasseHeroi.BARBARO_DAS_MONTANHAS);

        assertEquals(ClasseHeroi.BARBARO_DAS_MONTANHAS, heroi.getClasse());
        assertEquals(150, heroi.getVidaMaxima());
        assertEquals(35, heroi.getManaMaxima());
        assertEquals(24, heroi.getForca());
        assertEquals(12, heroi.getDefesa());
    }

    @Test
    void deveCriarLadinoDasCinzasComAtributosOficiais() {
        HeroiResponse heroi = criarHeroi("Kael das Cinzas", ClasseHeroi.LADINO_DAS_CINZAS);

        assertEquals(ClasseHeroi.LADINO_DAS_CINZAS, heroi.getClasse());
        assertEquals(85, heroi.getVidaMaxima());
        assertEquals(55, heroi.getManaMaxima());
        assertEquals(22, heroi.getAgilidade());
        assertEquals(7, heroi.getDefesa());
    }

    private HeroiResponse criarHeroi(String nome, ClasseHeroi classe) {
        HeroiRequest request = new HeroiRequest();
        request.setNome(nome);
        request.setClasse(classe);

        return heroiService.criar(request);
    }
}