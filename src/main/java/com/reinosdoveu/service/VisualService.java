package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.VisualItemResponse;
import com.reinosdoveu.dto.response.VisualSeasonResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisualService {

    public VisualSeasonResponse buscarVisualSeasonUm() {
        List<VisualItemResponse> itens = List.of(
                criarHeroi(
                        "Cavaleiro do Véu",
                        "Herói defensivo, resistente, focado em espada, escudo e proteção.",
                        "Guerreiro medieval com armadura de aço escurecido, capa azul-cinza rasgada, escudo com símbolo do Véu e espada longa com brilho sutil.",
                        "azul-cinza, prata escurecido, branco frio",
                        "espada, escudo, símbolo do Véu, postura protetora",
                        "nobre, sombrio, resistente",
                        "heroi_cavaleiro_do_veu"
                ),
                criarHeroi(
                        "Arqueira Sombria",
                        "Heroína rápida, precisa, focada em dano à distância e ataques críticos.",
                        "Arqueira com capuz escuro, armadura leve de couro, olhos atentos e arco feito de madeira antiga de Eldran.",
                        "preto, verde escuro, prata lunar",
                        "arco longo, flechas sombrias, capuz, folhas secas",
                        "silencioso, ágil, misterioso",
                        "heroi_arqueira_sombria"
                ),
                criarHeroi(
                        "Maga Rúnica",
                        "Heroína mágica, focada em runas, dano elemental e controle.",
                        "Jovem maga de Lunária com cabelo começando a clarear pelo uso da magia rúnica, roupas longas, cajado gravado com símbolos antigos e runas flutuando ao redor.",
                        "roxo, azul arcano, branco prateado",
                        "cajado, runas, brilho arcano, livros antigos",
                        "místico, inteligente, arcano",
                        "heroi_maga_runica"
                ),
                criarHeroi(
                        "Bárbaro das Montanhas",
                        "Herói de força bruta, vida alta, machado e dano pesado.",
                        "Guerreiro grande das montanhas de Khar’Duun, pele marcada por cinzas, ombros cobertos por peles e machado de pedra negra nas mãos.",
                        "marrom, cinza vulcânico, vermelho fogo",
                        "machado gigante, cicatrizes, pele de animal, brasas",
                        "brutal, quente, imponente",
                        "heroi_barbaro_das_montanhas"
                ),
                criarHeroi(
                        "Ladino das Cinzas",
                        "Herói veloz, furtivo, focado em veneno, crítico e interrupção de magia.",
                        "Ladino magro e rápido, roupas escuras, lenço cinza, duas adagas curvas e frascos de veneno rúnico presos ao cinto.",
                        "cinza, preto, verde venenoso",
                        "duas adagas, fumaça, veneno rúnico, máscara parcial",
                        "furtivo, perigoso, silencioso",
                        "heroi_ladino_das_cinzas"
                ),

                criarRegiao(
                        "Valdoria",
                        "Cidade inicial e coração humano de Véu.",
                        "Cidade medieval murada, ruas de pedra, tavernas, capelas, mercados vazios e névoa escura cobrindo os becos.",
                        "cinza, marrom, amarelo fraco, névoa negra",
                        "muralhas, sinos, capela, praça central, névoa",
                        "medo, fome, começo da corrupção",
                        "regiao_valdoria"
                ),
                criarRegiao(
                        "Eldran",
                        "Floresta ancestral corrompida.",
                        "Floresta de árvores gigantes com raízes negras, rios escuros, brilho verde doente e sombras entre os troncos.",
                        "verde escuro, preto, marrom, azul profundo",
                        "árvores gigantes, raízes negras, rios contaminados",
                        "natural, doente, antigo",
                        "regiao_eldran"
                ),
                criarRegiao(
                        "Drakmor",
                        "Fortaleza militar quebrada.",
                        "Fortaleza de guerra com muralhas queimadas, forjas, bandeiras negras e soldados sem alma marchando entre ruínas.",
                        "vermelho fogo, preto, ferro escuro, cinza",
                        "muralhas, forjas, bandeira negra, armas corrompidas",
                        "guerra, opressão, metal",
                        "regiao_drakmor"
                ),
                criarRegiao(
                        "Lunária",
                        "Cidade dos magos e origem do passado de Malakar.",
                        "Cidade arcana com torres altas, bibliotecas antigas, runas quebradas e livros flutuando em salas silenciosas.",
                        "roxo, azul arcano, prata, preto",
                        "torres, grimórios, runas partidas, espelhos mágicos",
                        "mágico, silencioso, proibido",
                        "regiao_lunaria"
                ),
                criarRegiao(
                        "Nocthar",
                        "Cidade morta tomada por necromancia.",
                        "Cidade abandonada com túmulos abertos, igrejas quebradas, ruas vazias e almas presas em lanternas espectrais.",
                        "preto, verde fantasmagórico, cinza, branco pálido",
                        "túmulos, sinos funerários, almas, ossos",
                        "morte, silêncio, luto",
                        "regiao_nocthar"
                ),
                criarRegiao(
                        "Auralis",
                        "Reino submerso de águas negras.",
                        "Ruínas costeiras e templos inundados, água escura, estátuas quebradas, reflexos fantasmagóricos e criaturas nas profundezas.",
                        "azul escuro, verde água, preto, dourado antigo",
                        "templo inundado, maré negra, ruínas, almas afogadas",
                        "submerso, antigo, triste",
                        "regiao_auralis"
                ),
                criarRegiao(
                        "Solkar",
                        "Deserto dos Ossos Cantantes.",
                        "Deserto vasto com pirâmides enterradas, ossos gigantes na areia, tempestades douradas e céu com estrela negra.",
                        "dourado, areia, preto, vermelho seco",
                        "ossos gigantes, pirâmide invertida, tempestade, estrela negra",
                        "antigo, seco, profético",
                        "regiao_solkar"
                ),
                criarRegiao(
                        "Khar’Duun",
                        "Montanhas negras, forjas e armas finais.",
                        "Montanhas vulcânicas, minas profundas, forjas vivas, rios de lava e golens de ferro negro.",
                        "preto, vermelho lava, laranja, metal escuro",
                        "vulcões, forjas, golens, ferro negro",
                        "quente, pesado, finalista",
                        "regiao_kharduun"
                ),

                criarChefe(
                        "O Cavaleiro Caído",
                        "Chefe regional de Valdoria.",
                        "Antigo defensor humano com armadura rachada, elmo fechado, espada tomada por névoa negra e postura de guarda diante de uma cripta.",
                        "prata quebrado, preto, azul frio",
                        "espada corrompida, cripta, névoa, armadura rachada",
                        "trágico, sombrio, guerreiro",
                        "chefe_cavaleiro_caido"
                ),
                criarChefe(
                        "O Guardião Selvagem",
                        "Chefe regional de Eldran.",
                        "Espírito protetor da floresta transformado em fera, com chifres de madeira, olhos brilhantes e raízes negras saindo do corpo.",
                        "verde escuro, preto, marrom, luz espiritual",
                        "chifres, raízes, corpo bestial, energia da floresta",
                        "selvagem, triste, corrompido",
                        "chefe_guardiao_selvagem"
                ),
                criarChefe(
                        "O General Corrompido",
                        "Chefe regional de Drakmor.",
                        "Comandante militar em armadura pesada, rosto parcialmente oculto, capa rasgada e espada de ferro negro.",
                        "preto, vermelho, ferro escuro",
                        "armadura militar, espada negra, mapas de guerra, bandeira de Malakar",
                        "militar, brutal, dominado",
                        "chefe_general_corrompido"
                ),
                criarChefe(
                        "O Arquimago Partido",
                        "Chefe regional de Lunária.",
                        "Arquimago suspenso no ar, metade vivo e metade espectral, cercado por runas quebradas e páginas flutuantes.",
                        "roxo, azul, branco pálido, preto",
                        "runas partidas, livros, corpo fragmentado, magia instável",
                        "mágico, trágico, perturbador",
                        "chefe_arquimago_partido"
                ),
                criarChefe(
                        "O Rei dos Mortos",
                        "Chefe regional de Nocthar.",
                        "Rei morto-vivo em trono quebrado, coroa de ossos, manto rasgado e almas presas girando ao redor.",
                        "preto, verde espectral, osso, cinza",
                        "coroa de ossos, trono, almas, espada antiga",
                        "real, morto, assustador",
                        "chefe_rei_dos_mortos"
                ),
                criarChefe(
                        "A Serpente Abissal",
                        "Chefe regional de Auralis.",
                        "Serpente marinha colossal coberta por escamas antigas, olhos brilhantes e ruínas submersas ao fundo.",
                        "azul escuro, verde abissal, preto",
                        "serpente gigante, água negra, ruínas, escamas luminosas",
                        "profundo, monstruoso, antigo",
                        "chefe_serpente_abissal"
                ),
                criarChefe(
                        "O Profeta das Areias",
                        "Chefe regional de Solkar.",
                        "Profeta antigo envolto em panos do deserto, olhos brilhando como estrela negra e areia girando ao redor.",
                        "areia, dourado velho, preto, vermelho seco",
                        "máscara, cajado, areia, estrela negra",
                        "profético, louco, antigo",
                        "chefe_profeta_areias"
                ),
                criarChefe(
                        "O Forjador Negro",
                        "Chefe regional de Khar’Duun.",
                        "Mestre das forjas corrompido, corpo coberto de metal negro, martelo gigante e lava refletindo nas armaduras.",
                        "preto, vermelho lava, laranja, ferro escuro",
                        "martelo, forja viva, metal negro, brasas",
                        "pesado, industrial, finalista",
                        "chefe_forjador_negro"
                ),
                criarChefe(
                        "Malakar, o Arauto da Primeira Fenda",
                        "Chefe final da Season 1.",
                        "Antigo mago de Lunária tomado pela energia dimensional, manto rasgado, runas negras, olhos violetas e mão deformada pela corrupção de Nhar’Zul.",
                        "preto, roxo dimensional, cinza, violeta",
                        "Núcleo Dimensional, grimório, fenda, runas de Nhar’Zul",
                        "ameaçador, dimensional, trágico",
                        "chefe_malakar_arauto_primeira_fenda"
                ),

                criarInimigo(
                        "Goblin Saqueador",
                        "Inimigo comum inicial de Valdoria.",
                        "Goblin pequeno, agressivo, magro, com armas improvisadas e olhos afetados pela névoa escura.",
                        "verde sujo, marrom, cinza, preto",
                        "faca enferrujada, bolsa roubada, olhos escuros",
                        "sujo, nervoso, violento",
                        "inimigo_goblin_saqueador"
                ),
                criarInimigo(
                        "Lobo Sombrio",
                        "Inimigo comum de Eldran.",
                        "Lobo deformado, pelo escuro, veias negras visíveis e olhos brilhando entre as árvores.",
                        "preto, cinza, verde escuro",
                        "presas, olhos brilhantes, névoa entre árvores",
                        "feral, sofrido, perigoso",
                        "inimigo_lobo_sombrio"
                ),
                criarInimigo(
                        "Soldado Corrompido",
                        "Inimigo comum de Drakmor.",
                        "Soldado humano sem expressão, armadura marcada por símbolos negros e espada conduzindo energia dimensional.",
                        "ferro escuro, vermelho, preto",
                        "espada, armadura militar, símbolo de Malakar",
                        "militar, vazio, ameaçador",
                        "inimigo_soldado_corrompido"
                ),
                criarInimigo(
                        "Cultista do Véu",
                        "Inimigo recorrente em várias regiões.",
                        "Humano encapuzado com máscara simples, símbolos negros pintados na pele e lâmina ritualística.",
                        "preto, roxo, vermelho escuro",
                        "capuz, máscara, símbolos, adaga ritual",
                        "fanático, sombrio, ritualístico",
                        "inimigo_cultista_do_veu"
                ),
                criarInimigo(
                        "Golem de Ferro Negro",
                        "Inimigo comum avançado de Khar’Duun.",
                        "Construto pesado de metal negro, com núcleo brilhante e braços enormes de forja.",
                        "preto, vermelho lava, ferro escuro",
                        "núcleo, metal vivo, braços pesados",
                        "pesado, artificial, ameaçador",
                        "inimigo_golem_ferro_negro"
                )
        );

        return new VisualSeasonResponse(
                1,
                "O Arauto da Primeira Fenda",
                "Dark fantasy medieval com corrupção dimensional, runas, névoa, metal negro e atmosfera de mundo adoecendo.",
                "Pintura digital sombria, visual cinematográfico, personagens em pose de splash art e cenários com forte identidade regional.",
                "Interface com pergaminho escuro, metal envelhecido, runas violetas, botões de pedra e destaque para vida, mana, missão e região.",
                "Texto em tela com imagem de fundo, som ambiente, efeito de digitação e botão continuar.",
                itens
        );
    }

    private VisualItemResponse criarHeroi(
            String nome,
            String funcaoNoJogo,
            String descricaoVisual,
            String coresPrincipais,
            String elementosMarcantes,
            String climaDaImagem,
            String imagemSugerida
    ) {
        return criarItem(
                "HERÓI",
                nome,
                funcaoNoJogo,
                descricaoVisual,
                coresPrincipais,
                elementosMarcantes,
                climaDaImagem,
                imagemSugerida
        );
    }

    private VisualItemResponse criarRegiao(
            String nome,
            String funcaoNoJogo,
            String descricaoVisual,
            String coresPrincipais,
            String elementosMarcantes,
            String climaDaImagem,
            String imagemSugerida
    ) {
        return criarItem(
                "REGIÃO",
                nome,
                funcaoNoJogo,
                descricaoVisual,
                coresPrincipais,
                elementosMarcantes,
                climaDaImagem,
                imagemSugerida
        );
    }

    private VisualItemResponse criarChefe(
            String nome,
            String funcaoNoJogo,
            String descricaoVisual,
            String coresPrincipais,
            String elementosMarcantes,
            String climaDaImagem,
            String imagemSugerida
    ) {
        return criarItem(
                "CHEFE",
                nome,
                funcaoNoJogo,
                descricaoVisual,
                coresPrincipais,
                elementosMarcantes,
                climaDaImagem,
                imagemSugerida
        );
    }

    private VisualItemResponse criarInimigo(
            String nome,
            String funcaoNoJogo,
            String descricaoVisual,
            String coresPrincipais,
            String elementosMarcantes,
            String climaDaImagem,
            String imagemSugerida
    ) {
        return criarItem(
                "INIMIGO",
                nome,
                funcaoNoJogo,
                descricaoVisual,
                coresPrincipais,
                elementosMarcantes,
                climaDaImagem,
                imagemSugerida
        );
    }

    private VisualItemResponse criarItem(
            String categoria,
            String nome,
            String funcaoNoJogo,
            String descricaoVisual,
            String coresPrincipais,
            String elementosMarcantes,
            String climaDaImagem,
            String imagemSugerida
    ) {
        return new VisualItemResponse(
                categoria,
                nome,
                funcaoNoJogo,
                descricaoVisual,
                coresPrincipais,
                elementosMarcantes,
                climaDaImagem,
                imagemSugerida
        );
    }
}