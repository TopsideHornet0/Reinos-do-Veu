package com.reinosdoveu.config;

import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.enums.Elemento;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.repository.MissaoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final CidadeRepository cidadeRepository;
    private final CriaturaRepository criaturaRepository;
    private final MissaoRepository missaoRepository;

    public DataLoader(
            CidadeRepository cidadeRepository,
            CriaturaRepository criaturaRepository,
            MissaoRepository missaoRepository
    ) {
        this.cidadeRepository = cidadeRepository;
        this.criaturaRepository = criaturaRepository;
        this.missaoRepository = missaoRepository;
    }

    @Override
    public void run(String... args) {
        Cidade valdoria = criarOuAtualizarCidade(
                "Valdoria",
                "O Coração do Reino. Cidade inicial de Véu, tomada por névoa, medo, fome e os primeiros sinais da corrupção dimensional.",
                1,
                1
        );

        Cidade eldran = criarOuAtualizarCidade(
                "Eldran",
                "A Floresta Ancestral. Uma região de árvores antigas, rios mágicos, druidas e criaturas selvagens deformadas pela energia de Nhar’Zul.",
                2,
                2
        );

        Cidade drakmor = criarOuAtualizarCidade(
                "Drakmor",
                "A Fortaleza Quebrada. Região militar de muralhas, quartéis, forjas de guerra e soldados corrompidos.",
                3,
                3
        );

        Cidade lunaria = criarOuAtualizarCidade(
                "Lunária",
                "A Cidade dos Magos. Torres, bibliotecas, grimórios e memórias do passado de Malakar.",
                4,
                4
        );

        Cidade nocthar = criarOuAtualizarCidade(
                "Nocthar",
                "A Cidade Morta. Um lugar de túmulos abertos, igrejas quebradas, almas presas e necromancia dimensional.",
                5,
                5
        );

        Cidade auralis = criarOuAtualizarCidade(
                "Auralis",
                "O Reino Submerso. Ruínas antigas, águas negras, templos inundados e mortos afogados.",
                6,
                6
        );

        Cidade solkar = criarOuAtualizarCidade(
                "Solkar",
                "O Deserto dos Ossos Cantantes. Areia, tempo quebrado, maldições antigas e memórias de uma guerra dimensional.",
                7,
                7
        );

        Cidade kharduun = criarOuAtualizarCidade(
                "Khar’Duun",
                "As Montanhas Negras. Vulcões, minas, forjas antigas, golens e armas capazes de enfrentar a energia dimensional.",
                8,
                8
        );

        // Criaturas extras antigas mantidas para compatibilidade com testes e dados antigos.
        criarOuAtualizarCriatura("Aparição da Névoa", 2, 60, 12, 4, 70, 60, 20, Elemento.LUZ, Elemento.FISICO);
        criarOuAtualizarCriatura("Troll de Pedra", 4, 130, 20, 10, 60, 120, 45, Elemento.GELO, Elemento.FISICO);
        criarOuAtualizarCriatura("Malakar, o Bruxo Corrompido", 8, 260, 34, 14, 75, 400, 200, Elemento.LUZ, Elemento.SOMBRA);

        Criatura goblin = criarOuAtualizarCriatura("Goblin Saqueador", 1, 35, 8, 2, 75, 40, 15, Elemento.FISICO, Elemento.VENENO);
        Criatura saqueadorEstrada = criarOuAtualizarCriatura("Saqueador da Estrada", 1, 45, 10, 3, 70, 45, 18, Elemento.FISICO, null);
        Criatura sombraCeleiro = criarOuAtualizarCriatura("Sombra do Celeiro", 1, 50, 11, 3, 70, 50, 20, Elemento.LUZ, Elemento.SOMBRA);
        Criatura cultistaIniciante = criarOuAtualizarCriatura("Cultista Iniciante do Véu", 2, 65, 13, 4, 72, 70, 25, Elemento.LUZ, Elemento.SOMBRA);
        Criatura cavaleiroCaido = criarOuAtualizarCriatura("O Cavaleiro Caído", 2, 95, 17, 8, 72, 110, 50, Elemento.LUZ, Elemento.FISICO);

        Criatura loboSombrio = criarOuAtualizarCriatura("Lobo Sombrio", 2, 70, 16, 4, 78, 80, 30, Elemento.FOGO, Elemento.SOMBRA);
        Criatura arqueiroCorrompido = criarOuAtualizarCriatura("Arqueiro Corrompido", 2, 75, 17, 5, 76, 85, 32, Elemento.LUZ, Elemento.NATUREZA);
        Criatura criaturaPantano = criarOuAtualizarCriatura("Criatura do Pântano", 3, 90, 18, 7, 70, 100, 38, Elemento.FOGO, Elemento.NATUREZA);
        Criatura espiritoFloresta = criarOuAtualizarCriatura("Espírito da Floresta Corrompido", 3, 95, 20, 6, 74, 110, 42, Elemento.LUZ, Elemento.SOMBRA);
        Criatura guardiaoSelvagem = criarOuAtualizarCriatura("O Guardião Selvagem", 3, 140, 23, 10, 72, 160, 70, Elemento.FOGO, Elemento.NATUREZA);

        Criatura soldadoCorrompido = criarOuAtualizarCriatura("Soldado Corrompido", 3, 100, 21, 9, 74, 120, 45, Elemento.LUZ, Elemento.FISICO);
        Criatura carcereiroCorrompido = criarOuAtualizarCriatura("Carcereiro Corrompido", 3, 110, 22, 10, 72, 130, 48, Elemento.LUZ, Elemento.FISICO);
        Criatura ferreiroCorrompido = criarOuAtualizarCriatura("Ferreiro Corrompido", 4, 125, 25, 11, 70, 145, 55, Elemento.GELO, Elemento.FOGO);
        Criatura cavaleiroSemRosto = criarOuAtualizarCriatura("Cavaleiro Sem Rosto", 4, 135, 27, 12, 72, 155, 60, Elemento.LUZ, Elemento.SOMBRA);
        Criatura generalCorrompido = criarOuAtualizarCriatura("O General Corrompido", 4, 180, 30, 14, 74, 220, 90, Elemento.LUZ, Elemento.FISICO);

        Criatura sombraRunica = criarOuAtualizarCriatura("Sombra Rúnica", 4, 115, 27, 7, 75, 150, 55, Elemento.LUZ, Elemento.ARCANO);
        Criatura aprendizCorrompido = criarOuAtualizarCriatura("Aprendiz Corrompido", 4, 120, 28, 8, 74, 160, 60, Elemento.LUZ, Elemento.ARCANO);
        Criatura ilusaoMalakar = criarOuAtualizarCriatura("Ilusão de Malakar", 5, 140, 31, 9, 76, 180, 70, Elemento.LUZ, Elemento.SOMBRA);
        Criatura sombraHeroi = criarOuAtualizarCriatura("Sombra do Herói", 5, 150, 32, 10, 76, 190, 75, Elemento.LUZ, Elemento.SOMBRA);
        Criatura arquimagoPartido = criarOuAtualizarCriatura("O Arquimago Partido", 5, 210, 35, 12, 76, 260, 110, Elemento.LUZ, Elemento.ARCANO);

        Criatura esqueletoErrante = criarOuAtualizarCriatura("Esqueleto Errante", 5, 135, 30, 9, 72, 170, 65, Elemento.LUZ, Elemento.SOMBRA);
        Criatura zumbiNocthar = criarOuAtualizarCriatura("Zumbi de Nocthar", 5, 155, 31, 11, 68, 180, 70, Elemento.LUZ, Elemento.SOMBRA);
        Criatura cultistaNecromante = criarOuAtualizarCriatura("Cultista Necromante", 6, 165, 34, 10, 73, 200, 80, Elemento.LUZ, Elemento.SOMBRA);
        Criatura guardiaoMorto = criarOuAtualizarCriatura("Guardião Morto", 6, 175, 36, 13, 72, 220, 90, Elemento.LUZ, Elemento.FISICO);
        Criatura reiDosMortos = criarOuAtualizarCriatura("O Rei dos Mortos", 6, 250, 39, 15, 74, 320, 130, Elemento.LUZ, Elemento.SOMBRA);

        Criatura afogado = criarOuAtualizarCriatura("Afogado", 6, 160, 34, 11, 72, 210, 85, Elemento.LUZ, Elemento.GELO);
        Criatura guardaSubmerso = criarOuAtualizarCriatura("Guarda Submerso", 6, 175, 36, 13, 72, 225, 90, Elemento.LUZ, Elemento.GELO);
        Criatura sereiaCorrompida = criarOuAtualizarCriatura("Sereia Corrompida", 7, 185, 39, 11, 75, 240, 100, Elemento.LUZ, Elemento.SOMBRA);
        Criatura golemAquatico = criarOuAtualizarCriatura("Golem Aquático", 7, 215, 40, 16, 68, 270, 115, Elemento.GELO, Elemento.FISICO);
        Criatura serpenteAbissal = criarOuAtualizarCriatura("A Serpente Abissal", 7, 300, 44, 16, 75, 380, 150, Elemento.LUZ, Elemento.GELO);

        Criatura escorpiaoGigante = criarOuAtualizarCriatura("Escorpião Gigante", 7, 190, 40, 12, 74, 250, 100, Elemento.GELO, Elemento.VENENO);
        Criatura criaturaOssea = criarOuAtualizarCriatura("Criatura Óssea", 7, 205, 41, 14, 72, 260, 110, Elemento.LUZ, Elemento.FISICO);
        Criatura guerreiroPossuido = criarOuAtualizarCriatura("Guerreiro Possuído de Solkar", 8, 220, 43, 15, 74, 280, 120, Elemento.LUZ, Elemento.SOMBRA);
        Criatura mumiaGuerreira = criarOuAtualizarCriatura("Múmia Guerreira", 8, 230, 45, 16, 72, 300, 130, Elemento.FOGO, Elemento.SOMBRA);
        Criatura profetaAreias = criarOuAtualizarCriatura("O Profeta das Areias", 8, 340, 48, 17, 76, 450, 180, Elemento.LUZ, Elemento.ARCANO);

        Criatura golemFerro = criarOuAtualizarCriatura("Golem de Ferro", 8, 240, 45, 18, 68, 320, 140, Elemento.GELO, Elemento.FISICO);
        Criatura criaturaPedra = criarOuAtualizarCriatura("Criatura de Pedra", 8, 250, 46, 19, 68, 340, 150, Elemento.GELO, Elemento.FISICO);
        Criatura guardiaoForja = criarOuAtualizarCriatura("Guardião da Forja Viva", 8, 260, 48, 18, 70, 360, 160, Elemento.GELO, Elemento.FOGO);
        Criatura cavaleiroFerroNegro = criarOuAtualizarCriatura("Cavaleiro de Ferro Negro", 8, 280, 50, 20, 72, 380, 170, Elemento.LUZ, Elemento.FISICO);
        Criatura forjadorNegro = criarOuAtualizarCriatura("O Forjador Negro", 8, 380, 54, 22, 74, 520, 220, Elemento.GELO, Elemento.FOGO);

        Criatura malakar = criarOuAtualizarCriatura("Malakar, o Arauto da Primeira Fenda", 8, 520, 60, 24, 78, 700, 350, Elemento.LUZ, Elemento.SOMBRA);

        criarOuAtualizarMissao(
                "Os Sinos na Névoa",
                "O herói acorda em Valdoria com os sinos tocando sozinhos e a névoa escura cobrindo as ruas.",
                valdoria,
                goblin,
                1,
                50,
                20,
                false,
                1,
                false,
                "Goblins Saqueadores",
                "Os sinos de Valdoria tocaram sozinhos ao amanhecer. Nenhum sacerdote estava na torre. Entre a névoa, pequenos goblins surgem nos becos e atacam moradores indefesos.",
                "A praça é salva, mas entre as pedras molhadas pela névoa o herói encontra um símbolo negro pulsando como se estivesse vivo.",
                "A névoa engole as ruas novamente. Os moradores se trancam em casa, e os sinos continuam tocando sem mãos humanas.",
                "Primeiro sinal da energia de Nhar’Zul tocando Véu.",
                "valdoria_sinos_nevoa",
                "sinos_distantes_nevoa"
        );

        criarOuAtualizarMissao("A Estrada dos Mercadores", "A estrada que abastece Valdoria foi bloqueada por ataques estranhos.", valdoria, saqueadorEstrada, 1, 55, 25, false, 2, false, "Goblins, saqueadores humanos e lobos famintos", "Carroças queimadas bloqueiam a estrada. O cheiro de madeira queimada se mistura à fome que começa a tomar Valdoria.", "A estrada é liberada, mas os símbolos encontrados nos destroços mostram que os ataques foram guiados por cultistas.", "Os mercadores continuam desaparecidos e a fome em Valdoria cresce.", "Cultistas estão manipulando ataques contra a cidade.", "valdoria_estrada_mercadores", "vento_estrada_fogueiras");
        criarOuAtualizarMissao("O Celeiro das Sombras", "Os celeiros de Valdoria apodrecem por dentro e vozes saem do trigo.", valdoria, sombraCeleiro, 1, 60, 25, false, 3, false, "Ratos gigantes, goblins contaminados e pequenas sombras", "Dentro do celeiro, o trigo se move como se respirasse. Vozes baixas chamam o herói pelo nome.", "O celeiro é purificado, mas o herói entende que a corrupção quer vencer Valdoria pela fome.", "A comida apodrece mais rápido. Valdoria começa a perder esperança.", "A energia dimensional contamina comida e terra.", "valdoria_celeiro_sombras", "ratos_madeira_sussurros");
        criarOuAtualizarMissao("A Capela Abandonada", "Uma capela fora das muralhas começa a brilhar durante a noite.", valdoria, cultistaIniciante, 2, 75, 35, false, 4, false, "Cultistas iniciantes e sombras do Véu", "A velha capela pulsa com luz escura. Velas acendem sozinhas e cultistas murmuram sobre um Arauto.", "Os cultistas são derrotados, mas um nome ecoa na capela: o Arauto.", "A luz escura permanece acesa e mais moradores desaparecem.", "Existe alguém maior por trás da corrupção.", "valdoria_capela_abandonada", "coro_sombrio_capela");
        criarOuAtualizarMissao("O Cavaleiro Caído", "O antigo defensor de Valdoria foi corrompido e guarda uma cripta.", valdoria, cavaleiroCaido, 2, 120, 60, false, 5, true, "O Cavaleiro Caído", "A cripta se abre sob Valdoria. Diante dela, o antigo defensor da cidade ergue uma espada tomada por névoa negra.", "O Cavaleiro Caído desaparece em cinzas. O Primeiro Selo está rachado, e sua última frase ecoa: A Primeira Fenda já foi chamada.", "O Cavaleiro Caído permanece guardando a cripta, e Valdoria continua sufocada pela névoa.", "A Primeira Fenda já foi chamada.", "valdoria_cavaleiro_caido", "chefe_nevoa_espada");

        criarOuAtualizarMissao("Uivos Entre as Árvores", "Eldran está tomada por uivos e animais deformados.", eldran, loboSombrio, 2, 90, 40, false, 1, false, "Lobos Sombrios", "As árvores de Eldran rangem como ossos velhos. Lobos de olhos negros cercam a trilha.", "Os lobos recuam, mas o herói percebe que eles não atacavam por raiva. Eles estavam sofrendo.", "A floresta continua gritando durante a noite.", "A energia de Nhar’Zul está deformando a vida natural.", "eldran_uivos_arvores", "floresta_uivos");
        criarOuAtualizarMissao("A Patrulha Perdida", "Uma patrulha de guardiões entrou na floresta e não voltou.", eldran, arqueiroCorrompido, 2, 100, 45, false, 2, false, "Lobos sombrios, arqueiros corrompidos e raízes vivas", "Escudos quebrados marcam o caminho. Guardiões estão presos por raízes negras.", "Um sobrevivente diz que a floresta começou a ouvir uma voz de fora do mundo.", "As raízes fecham a trilha e a patrulha se perde para sempre.", "A floresta ouve Nhar’Zul.", "eldran_patrulha_perdida", "raizes_floresta");
        criarOuAtualizarMissao("O Rio Envenenado", "O rio principal de Eldran ficou escuro e aldeias adoecem.", eldran, criaturaPantano, 3, 110, 50, false, 3, false, "Criaturas do pântano e cultistas", "A água escura corre devagar, como sangue antigo. Na nascente, cultistas alimentam um altar dimensional.", "O altar cai, e a água começa a clarear. Mas o dano à floresta já foi feito.", "O rio escurece mais, levando doença para as aldeias.", "Malakar está transformando o ambiente, não apenas atacando pessoas.", "eldran_rio_envenenado", "agua_escura_pantano");
        criarOuAtualizarMissao("A Árvore que Sussurra", "Uma árvore ancestral repete o nome de Malakar.", eldran, espiritoFloresta, 3, 120, 55, false, 4, false, "Sombras, lobos corrompidos e espíritos da floresta", "No coração de Eldran, uma árvore ancestral sussurra um único nome: Malakar.", "A árvore mostra símbolos antigos sendo tocados por uma mão envolta em energia negra.", "A árvore se cala, mas suas raízes continuam se espalhando como veias doentes.", "O nome de Malakar aparece oficialmente.", "eldran_arvore_sussurra", "sussurros_arvore");
        criarOuAtualizarMissao("O Guardião Selvagem", "O protetor espiritual de Eldran foi transformado em fera.", eldran, guardiaoSelvagem, 3, 180, 80, false, 5, true, "O Guardião Selvagem", "O Guardião Selvagem surge entre árvores partidas, metade espírito antigo, metade fera corrompida.", "Ao cair, o guardião mostra uma visão: Malakar diante de um mapa, marcando as oito regiões de Véu.", "O guardião permanece corrompido e Eldran continua adoecendo.", "O plano de Malakar envolve todas as oito regiões.", "eldran_guardiao_selvagem", "chefe_floresta");

        criarOuAtualizarMissao("Portões em Chamas", "Drakmor está em guerra e seus soldados atacam qualquer um.", drakmor, soldadoCorrompido, 3, 130, 60, false, 1, false, "Soldados Corrompidos", "As muralhas de Drakmor queimam. Soldados marcham sem expressão, atacando até o próprio povo.", "O herói abre caminho pelos portões e vê que os soldados parecem vazios por dentro.", "Os portões continuam em chamas e ninguém consegue entrar na fortaleza.", "Soldados estão sendo transformados em armas vivas.", "drakmor_portoes_chamas", "guerra_muralhas");
        criarOuAtualizarMissao("A Prisão dos Inocentes", "Moradores foram presos após testemunharem cultistas.", drakmor, carcereiroCorrompido, 3, 140, 65, false, 2, false, "Guardas corrompidos e carcereiros", "Nas prisões de Drakmor, inocentes aguardam execução por terem visto símbolos proibidos.", "Os prisioneiros são libertados e revelam que cultistas entraram na fortaleza.", "As celas continuam cheias e os experimentos avançam.", "Drakmor foi infiltrada por servos de Malakar.", "drakmor_prisao_inocentes", "correntes_prisao");
        criarOuAtualizarMissao("A Forja Rúnica", "Uma antiga forja militar foi tomada pelos cultistas.", drakmor, ferreiroCorrompido, 4, 150, 70, false, 3, false, "Ferreiros corrompidos, soldados e cães de guerra", "Martelos batem sozinhos. O ferro negro brilha com runas que não pertencem a Véu.", "A forja é interrompida, mas armas corrompidas já foram enviadas para o exército de Malakar.", "Mais armas negras são forjadas e espalhadas pela região.", "O ferro negro conduz energia dimensional.", "drakmor_forja_runica", "forja_ferro_negro");
        criarOuAtualizarMissao("A Bandeira Negra", "Uma bandeira com o símbolo de Malakar é erguida sobre a fortaleza.", drakmor, cavaleiroSemRosto, 4, 160, 75, false, 4, false, "Capitães corrompidos e cavaleiros sem rosto", "No alto da fortaleza, uma bandeira negra substitui o estandarte de Drakmor.", "A bandeira cai em chamas, mas o herói entende que Drakmor virou base militar do ritual.", "A bandeira continua erguida e a moral dos sobreviventes desmorona.", "Malakar está formando um exército.", "drakmor_bandeira_negra", "estandarte_guerra");
        criarOuAtualizarMissao("O General Corrompido", "O comandante de Drakmor foi dominado pela energia dimensional.", drakmor, generalCorrompido, 4, 240, 100, false, 5, true, "O General Corrompido", "O General Corrompido aguarda no salão de guerra, cercado por mapas marcados com rotas proibidas.", "Ao cair, o general deixa mapas que apontam para um ponto fora dos mapas: a Fortaleza Entre Véus.", "O general mantém Drakmor sob domínio militar.", "Existe um lugar escondido entre mundos.", "drakmor_general_corrompido", "chefe_fortaleza");

        criarOuAtualizarMissao("A Torre Silenciosa", "Lunária está quieta demais e sua magia está fora de controle.", lunaria, sombraRunica, 4, 160, 80, false, 1, false, "Livros encantados, sombras rúnicas e magos enlouquecidos", "A torre principal de Lunária não emite som. Dentro dela, runas quebradas flutuam como vidro no ar.", "O herói percebe que a energia de Nhar’Zul não obedece às leis mágicas de Véu.", "A torre permanece fechada e as runas continuam se partindo.", "A magia dimensional não segue as regras de Véu.", "lunaria_torre_silenciosa", "torre_magica_silencio");
        criarOuAtualizarMissao("Livros que Sangram", "Grimórios antigos escrevem o nome de Malakar.", lunaria, aprendizCorrompido, 4, 170, 85, false, 2, false, "Runas vivas e aprendizes corrompidos", "Livros sangram tinta negra. Suas páginas escrevem o nome de Malakar repetidas vezes.", "Registros revelam que Malakar era um estudioso do Véu antes de cair.", "Os grimórios continuam sangrando e novas páginas se escrevem sozinhas.", "Malakar não nasceu monstro.", "lunaria_livros_sangram", "biblioteca_sombria");
        criarOuAtualizarMissao("Memórias de Malakar", "O herói vê Malakar antes da corrupção.", lunaria, ilusaoMalakar, 5, 190, 90, false, 3, false, "Ilusões, cópias de magos e sombras do passado", "Uma sala de memórias revela Malakar ainda humano, estudando uma energia que respondia aos seus pensamentos.", "A memória mostra a primeira vez em que Malakar ouviu a voz de Nhar’Zul.", "As memórias se quebram e atacam o herói.", "Malakar ouviu Nhar’Zul.", "lunaria_memorias_malakar", "memorias_magicas");
        criarOuAtualizarMissao("O Espelho das Almas", "Um espelho mostra futuros em que o herói vence ou se corrompe.", lunaria, sombraHeroi, 5, 200, 95, false, 4, false, "Cópias sombrias do próprio herói", "No espelho, o herói vê versões de si mesmo tomadas pela corrupção.", "O espelho quebra, mas deixa uma verdade: qualquer um pode cair se desejar poder sem limite.", "A cópia sombria vence e o espelho continua inteiro.", "A energia de Nhar’Zul seduz com promessas.", "lunaria_espelho_almas", "espelho_sussurros");
        criarOuAtualizarMissao("O Arquimago Partido", "O antigo mestre de Malakar está preso entre vida e morte.", lunaria, arquimagoPartido, 5, 290, 120, false, 5, true, "O Arquimago Partido", "O Arquimago Partido flutua entre runas destruídas, preso entre vida, morte e memória.", "Por alguns segundos, ele recupera a consciência e diz: Malakar encontrou um mundo do outro lado. E esse mundo respondeu: Nhar’Zul.", "O Arquimago continua preso e Lunária afunda em loucura.", "Nhar’Zul é revelado pela primeira vez.", "lunaria_arquimago_partido", "chefe_arcano");

        criarOuAtualizarMissao("Ruas Sem Voz", "Nocthar parece vazia, sem moradores e sem animais.", nocthar, esqueletoErrante, 5, 190, 90, false, 1, false, "Esqueletos e almas fracas", "As ruas de Nocthar não têm vozes. Apenas passos ocos ecoam entre casas abandonadas.", "O herói entende que Nocthar não foi abandonada. Ela foi drenada.", "O silêncio de Nocthar pesa como uma sentença.", "A cidade foi usada como combustível para a Primeira Fenda.", "nocthar_ruas_sem_voz", "cidade_morta_silencio");
        criarOuAtualizarMissao("Os Mortos Despertam", "Os túmulos se abrem e mortos-vivos tomam as ruas.", nocthar, zumbiNocthar, 5, 200, 95, false, 2, false, "Esqueletos, zumbis e espectros", "Túmulos se abrem um a um. Os mortos retornam sem alma, movidos por uma vontade estrangeira.", "Os mortos são derrubados, mas a fronteira entre vida e morte continua ferida.", "Mais túmulos se partem e Nocthar afunda em necromancia.", "A energia de Nhar’Zul quebra vida e morte.", "nocthar_mortos_despertam", "tumbas_abrindo");
        criarOuAtualizarMissao("O Sino dos Túmulos", "Um sino toca sozinho e desperta mais mortos.", nocthar, cultistaNecromante, 6, 220, 105, false, 3, false, "Cultistas necromantes e cavaleiros mortos", "Cada toque do sino desperta ossos sob a terra. Cultistas rezam para a morte como se ela fosse uma porta.", "O sino é destruído, revelando a frase: A morte é a porta. O Véu é a chave.", "O sino continua chamando mortos para a superfície.", "Malakar usa almas para abrir caminho entre mundos.", "nocthar_sino_tumulos", "sino_funebre");
        criarOuAtualizarMissao("A Procissão Negra", "Cultistas levam almas presas até uma cripta.", nocthar, guardiaoMorto, 6, 240, 110, false, 4, false, "Cultistas, espectros e guardiões mortos", "Uma procissão atravessa Nocthar carregando lanternas cheias de almas presas.", "A procissão é interrompida, mas parte da energia já foi enviada para Malakar.", "As almas são levadas à cripta e desaparecem em luz negra.", "A Primeira Fenda está mais próxima.", "nocthar_procissao_negra", "procissao_almas");
        criarOuAtualizarMissao("O Rei dos Mortos", "O antigo rei de Nocthar foi ressuscitado como servo de Malakar.", nocthar, reiDosMortos, 6, 360, 150, false, 5, true, "O Rei dos Mortos", "O Rei dos Mortos se levanta em seu trono quebrado, usando uma coroa feita de ossos e sombra.", "Ao cair, ele revela que cada região está sendo usada para transformar Véu de uma maneira diferente.", "O rei permanece no trono, e Nocthar continua servindo à Fenda.", "Cada região alimenta uma parte do ritual.", "nocthar_rei_dos_mortos", "chefe_necromancia");

        criarOuAtualizarMissao("Maré Negra", "As águas próximas às ruínas de Auralis ficam escuras.", auralis, afogado, 6, 230, 110, false, 1, false, "Afogados", "A maré chega negra às ruínas costeiras. Mãos mortas surgem entre as ondas.", "Os afogados recuam, mas as águas continuam carregadas de energia dimensional.", "Mais pescadores desaparecem sob a maré escura.", "Os mortos de Auralis estão voltando.", "auralis_mare_negra", "ondas_escuras");
        criarOuAtualizarMissao("O Templo Inundado", "Um templo antigo emerge durante a maré baixa.", auralis, guardaSubmerso, 6, 250, 115, false, 2, false, "Guardas submersos e serpentes menores", "O templo emerge coberto de sal e algas, revelando pinturas antigas da criação do Véu.", "O herói nota que partes da história foram apagadas das paredes.", "A maré sobe e o templo desaparece novamente.", "A criação do Véu esconde uma verdade apagada.", "auralis_templo_inundado", "templo_agua");
        criarOuAtualizarMissao("Vozes Debaixo d’Água", "Vozes chamam o herói das profundezas.", auralis, sereiaCorrompida, 7, 270, 125, false, 3, false, "Sereias corrompidas e espectros afogados", "Vozes familiares chamam o herói sob a água negra, prometendo revelar o preço do Véu.", "As almas revelam que milhares foram sacrificados para fortalecer a barreira antiga.", "As vozes arrastam mais almas para o fundo.", "O Véu foi criado com sacrifício.", "auralis_vozes_agua", "vozes_submersas");
        criarOuAtualizarMissao("O Cofre Afundado", "Um cofre mágico guarda um fragmento antigo.", auralis, golemAquatico, 7, 290, 135, false, 4, false, "Golens aquáticos e cultistas", "No fundo das ruínas, um cofre mágico pulsa com uma relíquia usada na criação do Véu.", "O fragmento é recuperado antes que cultistas o levem para Malakar.", "O fragmento é perdido nas mãos dos cultistas.", "Malakar precisa estabilizar o Núcleo Dimensional.", "auralis_cofre_afundado", "cofre_magico_agua");
        criarOuAtualizarMissao("A Serpente Abissal", "Uma criatura antiga protege as ruínas submersas.", auralis, serpenteAbissal, 7, 430, 180, false, 5, true, "A Serpente Abissal", "A Serpente Abissal emerge das ruínas, carregando nas escamas memórias do antigo reino submerso.", "A serpente cai, e uma relíquia revela o caminho para a Fortaleza Entre Véus.", "A criatura permanece guardando os segredos de Auralis.", "Uma relíquia aponta para a Fortaleza Entre Véus.", "auralis_serpente_abissal", "chefe_abissal");

        criarOuAtualizarMissao("O Deserto que Sussurra", "Solkar carrega vozes antigas na areia.", solkar, escorpiaoGigante, 7, 280, 130, false, 1, false, "Escorpiões gigantes e espíritos fracos", "O vento de Solkar carrega sussurros de mortos que lembram de uma guerra esquecida.", "O herói vê fragmentos de uma guerra antiga contra uma força dimensional.", "As vozes se tornam gritos e a tempestade fecha o caminho.", "Nhar’Zul já tentou tocar Véu antes.", "solkar_deserto_sussurra", "vento_deserto_vozes");
        criarOuAtualizarMissao("Ossos Cantantes", "Ossos gigantes enterrados começam a cantar.", solkar, criaturaOssea, 7, 300, 140, false, 2, false, "Esqueletos do deserto e criaturas ósseas", "Ossos colossais vibram sob a areia, cantando nomes esquecidos por Véu.", "Os ossos pertenciam a criaturas que vieram de fora do mundo.", "O canto aumenta e criaturas ósseas se erguem.", "Criaturas de fora de Véu já tocaram o continente.", "solkar_ossos_cantantes", "ossos_cantando");
        criarOuAtualizarMissao("A Tribo Desaparecida", "Uma tribo nômade sumiu após seguir uma estrela negra.", solkar, guerreiroPossuido, 8, 320, 150, false, 3, false, "Guerreiros possuídos e serpentes de areia", "Tendas vazias cercam uma fogueira ainda acesa. Rastros levam até uma estrela negra caída.", "A tribo não morreu. Foi transformada pela energia dimensional.", "A tribo desaparecida se junta às forças de Malakar.", "A energia de Nhar’Zul transforma povos inteiros.", "solkar_tribo_desaparecida", "tribo_deserto");
        criarOuAtualizarMissao("A Pirâmide Invertida", "Uma pirâmide enterrada aparece após uma tempestade.", solkar, mumiaGuerreira, 8, 340, 160, false, 4, false, "Múmias guerreiras e cultistas antigos", "A pirâmide parece apontar para baixo, como se tivesse caído do céu para dentro da terra.", "Nas paredes, o herói lê: O Véu foi erguido sobre uma mentira.", "A pirâmide se fecha e a verdade permanece enterrada.", "O Véu esconde segredos terríveis.", "solkar_piramide_invertida", "piramide_areia");
        criarOuAtualizarMissao("O Profeta das Areias", "Um profeta enlouquecido guarda a verdade de Solkar.", solkar, profetaAreias, 8, 520, 220, false, 5, true, "O Profeta das Areias", "O Profeta das Areias espera no olho da tempestade, cercado por visões de futuros quebrados.", "Antes de desaparecer, ele revela que Malakar abrirá a Primeira Fenda na Fortaleza Entre Véus.", "O profeta mantém a verdade presa na tempestade.", "A Fortaleza Entre Véus é revelada.", "solkar_profeta_areias", "chefe_deserto");

        criarOuAtualizarMissao("As Montanhas em Chamas", "As forjas de Khar’Duun voltaram a funcionar sozinhas.", kharduun, golemFerro, 8, 320, 160, false, 1, false, "Golens de ferro e ferreiros corrompidos", "As montanhas rugem em fogo. Forjas antigas batem sem mãos humanas.", "O herói descobre que ferro negro pode estabilizar energia dimensional.", "As forjas continuam produzindo peças para o ritual.", "O ferro negro alimenta a Primeira Fenda.", "kharduun_montanhas_chamas", "forjas_vulcao");
        criarOuAtualizarMissao("Minas do Ferro Negro", "Mineiros desapareceram nas profundezas.", kharduun, criaturaPedra, 8, 340, 170, false, 2, false, "Criaturas de pedra e cultistas da forja", "Nas minas profundas, veios de metal escuro pulsam como carne viva.", "O herói encontra metal antigo capaz de ferir criaturas ligadas ao Véu.", "As minas desabam, escondendo o metal antigo.", "As armas dos heróis podem ser fortalecidas.", "kharduun_minas_ferro_negro", "minas_metal");
        criarOuAtualizarMissao("O Coração da Forja", "No centro das montanhas existe uma forja viva.", kharduun, guardiaoForja, 8, 360, 180, false, 3, false, "Golens, demônios menores da forja e guardas corrompidos", "A Forja Viva respira fogo. Cada batida de seu coração molda metal e magia.", "As armas dos heróis atingem sua forma mais poderosa da Season 1.", "A Forja Viva rejeita o herói e permanece corrompida.", "As armas despertam para enfrentar Malakar.", "kharduun_coracao_forja", "forja_viva");
        criarOuAtualizarMissao("Correntes do Abismo", "Malakar cria correntes mágicas para prender os selos antigos.", kharduun, cavaleiroFerroNegro, 8, 380, 190, false, 4, false, "Ferreiros escravizados e cavaleiros de ferro negro", "Correntes negras descem das montanhas como serpentes de metal, prendendo selos antigos.", "As correntes são quebradas, mas a Primeira Fenda já começou a nascer.", "Os selos continuam presos, e o ritual avança.", "A Primeira Fenda começa a nascer.", "kharduun_correntes_abismo", "correntes_metal");
        criarOuAtualizarMissao("O Forjador Negro", "O mestre das forjas criou a última peça do ritual.", kharduun, forjadorNegro, 8, 620, 260, false, 5, true, "O Forjador Negro", "O Forjador Negro ergue a última peça do ritual, uma estrutura de ferro negro ligada ao Núcleo Dimensional.", "O Forjador cai, mas a energia das oito regiões já foi espalhada. O caminho para a Fortaleza Entre Véus se abre.", "A última peça chega até Malakar, fortalecendo o Núcleo Dimensional.", "A Fortaleza Entre Véus se abre.", "kharduun_forjador_negro", "chefe_forja");

        criarOuAtualizarMissao(
                "Malakar, o Arauto da Primeira Fenda",
                "Depois de libertar as oito regiões, o herói chega à Fortaleza Entre Véus para enfrentar Malakar.",
                kharduun,
                malakar,
                8,
                900,
                500,
                true,
                1,
                false,
                "Malakar e poderes corrompidos das oito regiões",
                "A Fortaleza Entre Véus flutua entre realidades. No centro, Malakar ergue o Núcleo Dimensional, alimentado pela energia roubada das oito regiões.",
                "Malakar cai de joelhos. Por um instante, parece humano novamente. Então sorri: Eu fui apenas o primeiro. O céu de Véu racha, e oito estrelas negras caem sobre o continente.",
                "Malakar permanece de pé. A Primeira Fenda cresce, e Véu se aproxima do mundo de Nhar’Zul.",
                "Malakar foi apenas o primeiro Arauto. Os 8 Cavaleiros de Nhar’Zul virão depois.",
                "fortaleza_entre_veus_malakar",
                "nucleo_dimensional_fenda"
        );
    }

    private Cidade criarOuAtualizarCidade(
            String nome,
            String descricao,
            int nivelMinimo,
            int dificuldade
    ) {
        Cidade cidade = cidadeRepository.findByNome(nome)
                .orElse(new Cidade());

        cidade.setNome(nome);
        cidade.setDescricao(descricao);
        cidade.setNivelMinimo(nivelMinimo);
        cidade.setDificuldade(dificuldade);

        return cidadeRepository.save(cidade);
    }

    private Criatura criarOuAtualizarCriatura(
            String nome,
            int nivelRecomendado,
            int vidaMaxima,
            int ataque,
            int defesa,
            int chanceAcerto,
            int xpRecompensa,
            int ouroRecompensa,
            Elemento fraqueza,
            Elemento resistencia
    ) {
        Criatura criatura = criaturaRepository.findByNome(nome)
                .orElse(new Criatura());

        criatura.setNome(nome);
        criatura.setNivelRecomendado(nivelRecomendado);
        criatura.setVidaMaxima(vidaMaxima);
        criatura.setAtaque(ataque);
        criatura.setDefesa(defesa);
        criatura.setChanceAcerto(chanceAcerto);
        criatura.setXpRecompensa(xpRecompensa);
        criatura.setOuroRecompensa(ouroRecompensa);
        criatura.setFraqueza(fraqueza);
        criatura.setResistencia(resistencia);

        return criaturaRepository.save(criatura);
    }

    private Missao criarOuAtualizarMissao(
            String titulo,
            String descricao,
            Cidade cidade,
            Criatura criatura,
            int nivelRecomendado,
            int xpRecompensa,
            int ouroRecompensa,
            boolean missaoFinal,
            int ordemNaRegiao,
            boolean chefeRegional,
            String inimigosTexto,
            String textoIntroducao,
            String textoVitoria,
            String textoDerrota,
            String revelacaoHistoria,
            String imagemSugerida,
            String somAmbiente
    ) {
        Missao missao = missaoRepository.findByTitulo(titulo)
                .orElse(new Missao());

        missao.setTitulo(titulo);
        missao.setDescricao(descricao);
        missao.setCidadeId(cidade.getId());
        missao.setCriaturaId(criatura.getId());
        missao.setNivelRecomendado(nivelRecomendado);
        missao.setXpRecompensa(xpRecompensa);
        missao.setOuroRecompensa(ouroRecompensa);
        missao.setMissaoFinal(missaoFinal);
        missao.setOrdemNaRegiao(ordemNaRegiao);
        missao.setChefeRegional(chefeRegional);
        missao.setInimigosTexto(inimigosTexto);
        missao.setTextoIntroducao(textoIntroducao);
        missao.setTextoVitoria(textoVitoria);
        missao.setTextoDerrota(textoDerrota);
        missao.setRevelacaoHistoria(revelacaoHistoria);
        missao.setImagemSugerida(imagemSugerida);
        missao.setSomAmbiente(somAmbiente);
        missao.setFinalBom(textoVitoria);
        missao.setFinalRuim(textoDerrota);

        return missaoRepository.save(missao);
    }
}