package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.MissaoSeasonResponse;
import com.reinosdoveu.dto.response.RegiaoSeasonResponse;
import com.reinosdoveu.dto.response.SeasonMissoesResponse;
import com.reinosdoveu.dto.response.SeasonResumoResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeasonService {

    public SeasonResumoResponse buscarSeasonUm() {
        List<RegiaoSeasonResponse> regioes = List.of(
                new RegiaoSeasonResponse(
                        1,
                        "Valdoria",
                        "O Coração do Reino",
                        "Névoa, goblins, fome e medo",
                        "Cidade inicial do jogo. Centro humano e político de Véu.",
                        "A energia de Nhar’Zul surge como névoa escura, apodrece comida e torna goblins mais violentos.",
                        "O Cavaleiro Caído",
                        List.of("Goblins Saqueadores", "Saqueadores humanos", "Lobos famintos", "Cultistas iniciantes"),
                        5
                ),
                new RegiaoSeasonResponse(
                        2,
                        "Eldran",
                        "A Floresta Ancestral",
                        "Natureza corrompida, lobos sombrios e raízes negras",
                        "Floresta antiga de árvores gigantes, druidas e rios mágicos.",
                        "A corrupção reescreve a vida natural, deformando árvores, raízes e animais.",
                        "O Guardião Selvagem",
                        List.of("Lobos Sombrios", "Arqueiros corrompidos", "Raízes vivas", "Espíritos da floresta"),
                        5
                ),
                new RegiaoSeasonResponse(
                        3,
                        "Drakmor",
                        "A Fortaleza Quebrada",
                        "Guerra, soldados corrompidos e ferro negro",
                        "Região militar de muralhas, quartéis, campos de batalha e forjas.",
                        "A energia transforma soldados, armas e armaduras em instrumentos sem alma.",
                        "O General Corrompido",
                        List.of("Soldados Corrompidos", "Guardas corrompidos", "Cavaleiros sem rosto", "Ferreiros corrompidos"),
                        5
                ),
                new RegiaoSeasonResponse(
                        4,
                        "Lunária",
                        "A Cidade dos Magos",
                        "Runas, ilusões, conhecimento proibido e passado de Malakar",
                        "Cidade de torres, bibliotecas, grimórios e estudiosos do Véu.",
                        "A energia afeta a mente e a magia, quebrando runas e enlouquecendo magos.",
                        "O Arquimago Partido",
                        List.of("Livros encantados", "Sombras rúnicas", "Magos enlouquecidos", "Cópias sombrias"),
                        5
                ),
                new RegiaoSeasonResponse(
                        5,
                        "Nocthar",
                        "A Cidade Morta",
                        "Morte, necromancia, esqueletos e almas presas",
                        "Cidade abandonada de túmulos, igrejas quebradas e almas presas.",
                        "A corrupção rompe a fronteira entre vida e morte.",
                        "O Rei dos Mortos",
                        List.of("Esqueletos", "Zumbis", "Espectros", "Cultistas necromantes"),
                        5
                ),
                new RegiaoSeasonResponse(
                        6,
                        "Auralis",
                        "O Reino Submerso",
                        "Água negra, ruínas antigas, afogados e segredos do passado",
                        "Reino antigo parcialmente submerso, cheio de templos inundados e memórias esquecidas.",
                        "A energia contamina as águas, desperta mortos afogados e revela segredos antigos.",
                        "A Serpente Abissal",
                        List.of("Afogados", "Guardas submersos", "Sereias corrompidas", "Golens aquáticos"),
                        5
                ),
                new RegiaoSeasonResponse(
                        7,
                        "Solkar",
                        "O Deserto dos Ossos Cantantes",
                        "Areia, tempo, maldições antigas e memórias do passado",
                        "Deserto imenso onde o vento carrega vozes dos mortos.",
                        "A energia afeta o tempo e as lembranças, fazendo tempestades mostrarem cenas antigas.",
                        "O Profeta das Areias",
                        List.of("Escorpiões gigantes", "Espíritos fracos", "Criaturas ósseas", "Múmias guerreiras"),
                        5
                ),
                new RegiaoSeasonResponse(
                        8,
                        "Khar’Duun",
                        "As Montanhas Negras",
                        "Fogo, metal, forjas, golens e armas antigas",
                        "Região de montanhas, vulcões, minas e forjas antigas.",
                        "A energia afeta metal e fogo, fazendo forjas funcionarem sozinhas e golens ganharem consciência sombria.",
                        "O Forjador Negro",
                        List.of("Golens de Ferro Negro", "Ferreiros corrompidos", "Criaturas de pedra", "Cavaleiros de ferro negro"),
                        5
                )
        );

        return new SeasonResumoResponse(
                1,
                "Season 1",
                "O Arauto da Primeira Fenda",
                "Véu",
                "Malakar, o Arauto da Primeira Fenda",
                "Malakar",
                "A Season 1 acompanha a invasão silenciosa da energia dimensional de Nhar’Zul. Malakar espalha essa corrupção pelas oito regiões de Véu para transformar o mundo em um lugar compatível com a chegada de seu mestre dimensional.",
                8,
                40,
                8,
                1,
                regioes,
                "Após a derrota de Malakar, oito estrelas negras caem sobre Véu, anunciando a futura chegada dos 8 Cavaleiros de Nhar’Zul."
        );
    }

    public SeasonMissoesResponse listarMissoesSeasonUm() {
        List<MissaoSeasonResponse> missoes = List.of(
                criarMissao(1, "Os Sinos na Névoa", "Valdoria", 1, false, false, null, "Goblins Saqueadores", "O herói acorda em Valdoria com os sinos tocando sozinhos.", "Primeiro sinal da energia de Nhar’Zul tocando Véu."),
                criarMissao(2, "A Estrada dos Mercadores", "Valdoria", 2, false, false, null, "Goblins, saqueadores humanos e lobos famintos", "A estrada que abastece Valdoria foi bloqueada.", "Cultistas estão guiando os ataques."),
                criarMissao(3, "O Celeiro das Sombras", "Valdoria", 3, false, false, null, "Ratos gigantes, goblins contaminados e pequenas sombras", "Os celeiros começam a apodrecer por dentro.", "A corrupção tenta enfraquecer Valdoria pela fome."),
                criarMissao(4, "A Capela Abandonada", "Valdoria", 4, false, false, null, "Cultistas iniciantes e sombras do Véu", "Uma capela fora das muralhas começa a brilhar à noite.", "O herói ouve falar sobre o Arauto."),
                criarMissao(5, "O Cavaleiro Caído", "Valdoria", 5, true, false, "O Cavaleiro Caído", "Cavaleiro corrompido", "O antigo defensor de Valdoria guarda uma cripta.", "O Primeiro Selo está rachado."),

                criarMissao(6, "Uivos Entre as Árvores", "Eldran", 1, false, false, null, "Lobos Sombrios", "A floresta de Eldran está tomada por uivos.", "A vida natural está sendo deformada."),
                criarMissao(7, "A Patrulha Perdida", "Eldran", 2, false, false, null, "Lobos sombrios, arqueiros corrompidos e raízes vivas", "Uma patrulha de guardiões desapareceu na floresta.", "A floresta começou a ouvir uma voz de fora do mundo."),
                criarMissao(8, "O Rio Envenenado", "Eldran", 3, false, false, null, "Criaturas do pântano e cultistas", "O rio principal ficou escuro.", "Malakar está transformando o ambiente."),
                criarMissao(9, "A Árvore que Sussurra", "Eldran", 4, false, false, null, "Sombras, lobos corrompidos e espíritos da floresta", "Uma árvore ancestral repete o nome de Malakar.", "O nome de Malakar aparece oficialmente."),
                criarMissao(10, "O Guardião Selvagem", "Eldran", 5, true, false, "O Guardião Selvagem", "Fera espiritual corrompida", "O protetor de Eldran foi transformado em fera.", "Malakar está marcando as oito regiões."),

                criarMissao(11, "Portões em Chamas", "Drakmor", 1, false, false, null, "Soldados Corrompidos", "Drakmor está em guerra.", "Soldados estão virando armas vivas."),
                criarMissao(12, "A Prisão dos Inocentes", "Drakmor", 2, false, false, null, "Guardas corrompidos e carcereiros", "Moradores foram presos por testemunharem cultistas.", "Drakmor foi infiltrada."),
                criarMissao(13, "A Forja Rúnica", "Drakmor", 3, false, false, null, "Ferreiros corrompidos, soldados e cães de guerra", "Uma antiga forja militar foi tomada.", "Armas de ferro negro conduzem energia dimensional."),
                criarMissao(14, "A Bandeira Negra", "Drakmor", 4, false, false, null, "Capitães corrompidos e cavaleiros sem rosto", "Uma bandeira com o símbolo de Malakar é erguida.", "Drakmor virou base militar do ritual."),
                criarMissao(15, "O General Corrompido", "Drakmor", 5, true, false, "O General Corrompido", "General dominado", "O comandante de Drakmor foi corrompido.", "Mapas apontam para a Fortaleza Entre Véus."),

                criarMissao(16, "A Torre Silenciosa", "Lunária", 1, false, false, null, "Livros encantados, sombras rúnicas e magos enlouquecidos", "Lunária está silenciosa e instável.", "A energia de Nhar’Zul quebra as leis mágicas de Véu."),
                criarMissao(17, "Livros que Sangram", "Lunária", 2, false, false, null, "Runas vivas e aprendizes corrompidos", "Grimórios sangram tinta negra.", "Malakar era estudioso do Véu."),
                criarMissao(18, "Memórias de Malakar", "Lunária", 3, false, false, null, "Ilusões, cópias de magos e sombras do passado", "O herói vê Malakar antes da corrupção.", "Malakar ouviu Nhar’Zul."),
                criarMissao(19, "O Espelho das Almas", "Lunária", 4, false, false, null, "Cópias sombrias do próprio herói", "Um espelho mostra futuros possíveis.", "A corrupção seduz com poder e respostas."),
                criarMissao(20, "O Arquimago Partido", "Lunária", 5, true, false, "O Arquimago Partido", "Arquimago preso entre vida e morte", "O antigo mestre de Malakar está preso entre mundos.", "Malakar encontrou um mundo do outro lado."),

                criarMissao(21, "Ruas Sem Voz", "Nocthar", 1, false, false, null, "Esqueletos e almas fracas", "Nocthar parece vazia.", "A cidade foi drenada para alimentar a Primeira Fenda."),
                criarMissao(22, "Os Mortos Despertam", "Nocthar", 2, false, false, null, "Esqueletos, zumbis e espectros", "Os túmulos se abrem.", "A energia quebra a separação entre vida e morte."),
                criarMissao(23, "O Sino dos Túmulos", "Nocthar", 3, false, false, null, "Cultistas necromantes e cavaleiros mortos", "Um sino toca sozinho e desperta mortos.", "A morte é a porta. O Véu é a chave."),
                criarMissao(24, "A Procissão Negra", "Nocthar", 4, false, false, null, "Cultistas, espectros e guardiões mortos", "Cultistas levam almas presas até uma cripta.", "Parte da energia já foi enviada para Malakar."),
                criarMissao(25, "O Rei dos Mortos", "Nocthar", 5, true, false, "O Rei dos Mortos", "Rei antigo ressuscitado", "O antigo rei de Nocthar serve Malakar.", "Cada região transforma Véu de uma maneira diferente."),

                criarMissao(26, "Maré Negra", "Auralis", 1, false, false, null, "Afogados", "As águas próximas de Auralis ficam escuras.", "Os mortos do reino submerso estão voltando."),
                criarMissao(27, "O Templo Inundado", "Auralis", 2, false, false, null, "Guardas submersos e serpentes menores", "Um templo emerge durante a maré baixa.", "A criação do Véu esconde partes apagadas da história."),
                criarMissao(28, "Vozes Debaixo d’Água", "Auralis", 3, false, false, null, "Sereias corrompidas e espectros afogados", "Vozes chamam o herói debaixo d’água.", "A criação do Véu exigiu sacrifícios."),
                criarMissao(29, "O Cofre Afundado", "Auralis", 4, false, false, null, "Golens aquáticos e cultistas", "Um cofre mágico guarda um fragmento antigo.", "Malakar precisa estabilizar o Núcleo Dimensional."),
                criarMissao(30, "A Serpente Abissal", "Auralis", 5, true, false, "A Serpente Abissal", "Serpente antiga", "Uma criatura protege as ruínas submersas.", "Uma relíquia aponta para a Fortaleza Entre Véus."),

                criarMissao(31, "O Deserto que Sussurra", "Solkar", 1, false, false, null, "Escorpiões gigantes e espíritos fracos", "O deserto carrega vozes na areia.", "Solkar guarda memórias de uma guerra dimensional antiga."),
                criarMissao(32, "Ossos Cantantes", "Solkar", 2, false, false, null, "Esqueletos do deserto e criaturas ósseas", "Ossos gigantes começam a cantar.", "Criaturas de fora de Véu já tocaram o mundo."),
                criarMissao(33, "A Tribo Desaparecida", "Solkar", 3, false, false, null, "Guerreiros possuídos e serpentes de areia", "Uma tribo sumiu após seguir uma estrela negra.", "A tribo foi transformada."),
                criarMissao(34, "A Pirâmide Invertida", "Solkar", 4, false, false, null, "Múmias guerreiras e cultistas antigos", "Uma pirâmide surge após uma tempestade.", "O Véu foi erguido sobre uma mentira."),
                criarMissao(35, "O Profeta das Areias", "Solkar", 5, true, false, "O Profeta das Areias", "Profeta antigo enlouquecido", "Um profeta guarda a verdade de Solkar.", "A Primeira Fenda será aberta na Fortaleza Entre Véus."),

                criarMissao(36, "As Montanhas em Chamas", "Khar’Duun", 1, false, false, null, "Golens de ferro e ferreiros corrompidos", "As forjas funcionam sozinhas.", "O ferro negro estabiliza energia dimensional."),
                criarMissao(37, "Minas do Ferro Negro", "Khar’Duun", 2, false, false, null, "Criaturas de pedra e cultistas da forja", "Mineiros desapareceram nas profundezas.", "Um metal antigo pode ferir criaturas do Véu."),
                criarMissao(38, "O Coração da Forja", "Khar’Duun", 3, false, false, null, "Golens, demônios menores da forja e guardas corrompidos", "Existe uma forja viva nas montanhas.", "As armas dos heróis atingem sua forma mais poderosa."),
                criarMissao(39, "Correntes do Abismo", "Khar’Duun", 4, false, false, null, "Ferreiros escravizados e cavaleiros de ferro negro", "Malakar cria correntes para prender os selos.", "A Primeira Fenda começa a nascer."),
                criarMissao(40, "O Forjador Negro", "Khar’Duun", 5, true, false, "O Forjador Negro", "Mestre das forjas corrompido", "O mestre das forjas criou a última peça do ritual.", "O caminho para a Fortaleza Entre Véus se abre."),

                criarMissao(41, "Malakar, o Arauto da Primeira Fenda", "Fortaleza Entre Véus", 1, false, true, "Malakar", "Malakar e poderes das oito regiões", "O herói enfrenta Malakar no Núcleo Dimensional.", "Malakar cai, mas oito estrelas negras anunciam os 8 Cavaleiros de Nhar’Zul.")
        );

        return new SeasonMissoesResponse(
                1,
                "O Arauto da Primeira Fenda",
                "Véu",
                41,
                "8 regiões principais, 5 missões por região, 8 chefes regionais e 1 missão final contra Malakar.",
                missoes
        );
    }

    private MissaoSeasonResponse criarMissao(
            int numero,
            String titulo,
            String regiao,
            int ordemNaRegiao,
            boolean chefeRegional,
            boolean missaoFinal,
            String chefe,
            String inimigos,
            String descricao,
            String revelacaoHistoria
    ) {
        return new MissaoSeasonResponse(
                numero,
                titulo,
                regiao,
                ordemNaRegiao,
                chefeRegional,
                missaoFinal,
                chefe,
                inimigos,
                descricao,
                revelacaoHistoria
        );
    }
}