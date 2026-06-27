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
class HeroiArmaInicialTests {

    @Autowired
    private HeroiService heroiService;

    @Test
    void deveCriarCavaleiroDoVeuComEspadaDoJuramento() {
        HeroiResponse heroi = criarHeroi("Aldren do Véu", ClasseHeroi.CAVALEIRO_DO_VEU);

        assertEquals("Espada do Juramento", heroi.getArmaAtual());
        assertEquals(1, heroi.getEstagioArma());
        assertTrue(heroi.getEvolucaoArma().contains("Espada do Véu Desperto"));
        assertEquals("heroi_cavaleiro_do_veu", heroi.getImagemSugerida());
    }

    @Test
    void deveCriarArqueiraSombriaComArcoDaLuaPartida() {
        HeroiResponse heroi = criarHeroi("Nyra Sombria", ClasseHeroi.ARQUEIRA_SOMBRIA);

        assertEquals("Arco da Lua Partida", heroi.getArmaAtual());
        assertEquals(1, heroi.getEstagioArma());
        assertTrue(heroi.getEvolucaoArma().contains("Arco do Eclipse"));
        assertEquals("heroi_arqueira_sombria", heroi.getImagemSugerida());
    }

    @Test
    void deveCriarMagaRunicaComCajadoDeLunaria() {
        HeroiResponse heroi = criarHeroi("Runa de Lunária", ClasseHeroi.MAGA_RUNICA);

        assertEquals("Cajado de Lunária", heroi.getArmaAtual());
        assertEquals(1, heroi.getEstagioArma());
        assertTrue(heroi.getEvolucaoArma().contains("Cajado do Véu Arcano"));
        assertEquals("heroi_maga_runica", heroi.getImagemSugerida());
    }

    @Test
    void deveCriarBarbaroComMachadoDePedraNegra() {
        HeroiResponse heroi = criarHeroi("Brak de Khar’Duun", ClasseHeroi.BARBARO_DAS_MONTANHAS);

        assertEquals("Machado de Pedra Negra", heroi.getArmaAtual());
        assertEquals(1, heroi.getEstagioArma());
        assertTrue(heroi.getEvolucaoArma().contains("Machado Quebra-Selos"));
        assertEquals("heroi_barbaro_das_montanhas", heroi.getImagemSugerida());
    }

    @Test
    void deveCriarLadinoComAdagasDaCinzaFria() {
        HeroiResponse heroi = criarHeroi("Kael das Cinzas", ClasseHeroi.LADINO_DAS_CINZAS);

        assertEquals("Adagas da Cinza Fria", heroi.getArmaAtual());
        assertEquals(1, heroi.getEstagioArma());
        assertTrue(heroi.getEvolucaoArma().contains("Adagas da Noite Eterna"));
        assertEquals("heroi_ladino_das_cinzas", heroi.getImagemSugerida());
    }

    private HeroiResponse criarHeroi(String nome, ClasseHeroi classe) {
        HeroiRequest request = new HeroiRequest();
        request.setNome(nome);
        request.setClasse(classe);

        return heroiService.criar(request);
    }
}