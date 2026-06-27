package com.reinosdoveu;

import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.MissaoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
class DataLoaderMissoesTests {

    @Autowired
    private CidadeRepository cidadeRepository;

    @Autowired
    private MissaoRepository missaoRepository;

    @Test
    void cadaCidadeDeveTerOitoMissoes() {
        validarQuantidadeMissoes("Valdoria");
        validarQuantidadeMissoes("Bosque de Narth");
        validarQuantidadeMissoes("Ruínas de Caldris");
        validarQuantidadeMissoes("Ferrok");
        validarQuantidadeMissoes("Torre do Véu");
    }

    private void validarQuantidadeMissoes(String nomeCidade) {
        Cidade cidade = cidadeRepository.findByNome(nomeCidade)
                .orElseThrow(() -> new RuntimeException("Cidade não encontrada no teste: " + nomeCidade));

        int quantidade = missaoRepository.findByCidadeId(cidade.getId()).size();

        assertEquals(
                8,
                quantidade,
                "A cidade " + nomeCidade + " deveria ter 8 missões."
        );
    }
}