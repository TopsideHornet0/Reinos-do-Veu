package com.reinosdoveu.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import com.reinosdoveu.dto.response.IntroducaoCenaResponse;
import com.reinosdoveu.dto.response.IntroducaoJogoResponse;

import java.util.List;

@RestController
@RequestMapping("/api/lore")
@Tag(
        name = "lore-controller",
        description = "Endpoints de história, introdução e universo do jogo."
)
public class LoreController {

    @GetMapping("/introducao")
    @Operation(
            summary = "Retorna a introdução narrativa do jogo",
            description = "Esse endpoint será usado pelo futuro front-end para exibir uma abertura animada/narrada antes do jogador iniciar a campanha."
    )
    public IntroducaoJogoResponse introducao() {
        return new IntroducaoJogoResponse(
                "Reinos do Véu",
                "Elyndor",
                "Quando o Véu se rasgou, as sombras atravessaram o mundo dos vivos.",
                "Malakar, o Bruxo Corrompido",
                "Elyndor era um reino protegido por cidades antigas, juramentos esquecidos e uma barreira mística conhecida como o Véu. Mas Malakar encontrou o Grimório Proibido e abriu uma fenda entre o mundo dos vivos e o domínio das sombras. Agora, Valdoria, Narth, Caldris, Ferrok e a Torre do Véu estão ameaçadas pela corrupção.",
                "tema_abertura_reinos_do_veu",
                List.of(
                        new IntroducaoCenaResponse(
                                1,
                                "O Reino Antes da Queda",
                                "Antes da escuridão, Elyndor era um reino de estradas vivas, muralhas iluminadas e cidades protegidas por antigos pactos. Valdoria alimentava o povo, o Bosque de Narth guardava segredos ancestrais, Caldris preservava a memória dos magos, Ferrok erguia armas de ferro negro, e a Torre do Véu vigiava o limite entre mundos.",
                                "elyndor_reino_antigo",
                                "camera_lenta_sobre_mapa",
                                "vento_suave_e_sinos_distantes",
                                12
                        ),
                        new IntroducaoCenaResponse(
                                2,
                                "O Grimório Proibido",
                                "No alto da Torre do Véu, Malakar, um antigo estudioso da magia arcana, encontrou um grimório selado por reis mortos. Em busca de poder, ele quebrou os juramentos antigos e leu as palavras que jamais deveriam ser pronunciadas.",
                                "malakar_lendo_grimorio",
                                "zoom_no_grimorio_com_luz_roxa",
                                "sussurros_sombrios",
                                12
                        ),
                        new IntroducaoCenaResponse(
                                3,
                                "O Véu Rasgado",
                                "Naquela noite, o céu se partiu como vidro. O Véu, barreira que separava Elyndor do domínio das sombras, foi rasgado. Pela fenda vieram criaturas, névoa, pragas e vozes que prometiam poder aos fracos e ruína aos corajosos.",
                                "ceu_rasgado_sobre_torre",
                                "raio_sombrio_cruzando_o_ceu",
                                "trovao_e_coros_sombrios",
                                14
                        ),
                        new IntroducaoCenaResponse(
                                4,
                                "Valdoria em Chamas",
                                "Valdoria foi a primeira a cair no medo. Goblins saquearam celeiros, estradas foram tomadas e os sinos da aldeia passaram a tocar sozinhos ao anoitecer. Os moradores aguardam alguém capaz de empunhar uma arma e reacender a esperança.",
                                "valdoria_em_chamas",
                                "fumaça_subindo_na_aldeia",
                                "fogo_distante_e_sinos",
                                12
                        ),
                        new IntroducaoCenaResponse(
                                5,
                                "As Cidades Corrompidas",
                                "No Bosque de Narth, lobos sombrios caçam sob a lua. Nas Ruínas de Caldris, aparições repetem memórias de uma cidade morta. Em Ferrok, trolls de pedra esmagam portões e minas. Cada cidade guarda uma parte do caminho até Malakar.",
                                "mapa_cidades_corrompidas",
                                "marcadores_sombrios_no_mapa",
                                "rugidos_distantes_e_vento",
                                14
                        ),
                        new IntroducaoCenaResponse(
                                6,
                                "A Torre do Véu",
                                "No fim da jornada, além das cidades feridas, ergue-se a Torre do Véu. Lá, Malakar prepara o ritual final. Se ele completar a abertura da fenda, Elyndor será consumida e o mundo dos vivos se tornará apenas uma sombra.",
                                "torre_do_veu_tempestade",
                                "camera_subindo_ate_o_topo_da_torre",
                                "musica_tensa_com_batidas_graves",
                                14
                        ),
                        new IntroducaoCenaResponse(
                                7,
                                "O Chamado do Herói",
                                "Mas enquanto houver alguém disposto a lutar, o reino ainda não caiu. Um herói surgirá entre espadas, feitiços, canções, fé e sombras. Sua jornada começa em Valdoria. Seu destino será enfrentar Malakar e decidir o futuro de Elyndor.",
                                "heroi_diante_do_mapa",
                                "luz_sobre_o_heroi",
                                "tema_heroico_crescendo",
                                16
                        )
                )
        );
    }
}