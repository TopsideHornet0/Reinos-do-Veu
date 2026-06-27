package com.reinosdoveu.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import com.reinosdoveu.dto.response.GuiaApiResponse;
import com.reinosdoveu.dto.response.PassoGuiaResponse;

import java.util.List;

@RestController
@RequestMapping("/api/guia")
@Tag(
        name = "guia-controller",
        description = "Explica o fluxo correto para testar o jogo no Swagger."
)
public class GuiaController {

    @GetMapping("/fluxo-inicial")
    @Operation(
            summary = "Mostra o passo a passo inicial do jogo",
            description = "Use este endpoint primeiro. Ele explica a ordem correta para criar herói, ver campanha, listar missões, iniciar combate e usar habilidades."
    )
    public GuiaApiResponse fluxoInicial() {
        return new GuiaApiResponse(
                "Guia inicial - Reinos do Véu",
                "Este guia mostra a ordem recomendada para testar o backend do jogo no Swagger.",
                "admin",
                "admin123",
                List.of(
                        new PassoGuiaResponse(
                                1,
                                "Criar um herói",
                                "POST",
                                "/api/herois",
                                """
                                {
                                  "nome": "Luke, o Arcano",
                                  "classe": "MAGO"
                                }
                                """,
                                "Primeiro crie um herói. Guarde o id retornado, porque ele será usado nos próximos endpoints."
                        ),
                        new PassoGuiaResponse(
                                2,
                                "Ver o status da campanha",
                                "GET",
                                "/api/campanha/status?heroiId=1",
                                null,
                                "Mostra a cidade atual, progresso, próxima missão sugerida e próxima cidade."
                        ),
                        new PassoGuiaResponse(
                                3,
                                "Listar missões disponíveis do herói",
                                "GET",
                                "/api/herois/1/missoes-disponiveis",
                                null,
                                "Mostra somente as missões que o herói pode jogar agora. Esse é o endpoint ideal para o futuro front."
                        ),
                        new PassoGuiaResponse(
                                4,
                                "Ver detalhes de uma missão",
                                "GET",
                                "/api/missoes/1?heroiId=1",
                                null,
                                "Mostra se a missão está disponível, bloqueada, concluída ou se é missão final."
                        ),
                        new PassoGuiaResponse(
                                5,
                                "Iniciar combate por missão",
                                "POST",
                                "/api/missoes/1/iniciar-combate",
                                """
                                {
                                  "heroiId": 1
                                }
                                """,
                                "Esse é o fluxo correto da campanha: missão gera combate ligado à cidade e ao progresso."
                        ),
                        new PassoGuiaResponse(
                                6,
                                "Ver habilidades do herói",
                                "GET",
                                "/api/herois/1/habilidades",
                                null,
                                "Mostra as 4 habilidades disponíveis para a classe do herói."
                        ),
                        new PassoGuiaResponse(
                                7,
                                "Consultar estado atual do combate",
                                "GET",
                                "/api/combates/1",
                                null,
                                "Mostra vida, mana, criatura, turno, status e habilidades disponíveis."
                        ),
                        new PassoGuiaResponse(
                                8,
                                "Usar habilidade no combate",
                                "POST",
                                "/api/combates/1/habilidade",
                                """
                                {
                                  "habilidadeId": 9
                                }
                                """,
                                "Executa uma habilidade. Para MAGO, por exemplo, use uma habilidade da lista retornada em /api/herois/{id}/habilidades."
                        ),
                        new PassoGuiaResponse(
                                9,
                                "Descansar o herói",
                                "POST",
                                "/api/herois/1/descansar",
                                null,
                                "Recupera vida e mana do herói. Use quando o herói estiver muito ferido."
                        )
                )
        );
    }
}