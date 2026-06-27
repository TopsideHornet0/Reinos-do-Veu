package com.reinosdoveu.config;

import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.repository.MissaoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner carregarDadosIniciais(
            CriaturaRepository criaturaRepository,
            CidadeRepository cidadeRepository,
            MissaoRepository missaoRepository
    ) {
        return args -> {
            carregarCriaturas(criaturaRepository);
            carregarCidades(cidadeRepository);
            carregarMissoes(missaoRepository, cidadeRepository, criaturaRepository);
        };
    }

    private void carregarCriaturas(CriaturaRepository criaturaRepository) {
        criarCriaturaSeNaoExistir(criaturaRepository, "Goblin Saqueador", 1, 45, 10, 2, 60, 120, 30);
        criarCriaturaSeNaoExistir(criaturaRepository, "Lobo Sombrio", 2, 70, 14, 4, 65, 150, 45);
        criarCriaturaSeNaoExistir(criaturaRepository, "Aparição da Névoa", 4, 95, 18, 6, 70, 220, 70);
        criarCriaturaSeNaoExistir(criaturaRepository, "Troll de Pedra", 6, 140, 24, 10, 55, 350, 120);
        criarCriaturaSeNaoExistir(criaturaRepository, "Malakar, o Bruxo Corrompido", 8, 180, 30, 8, 75, 800, 300);
    }

    private void carregarCidades(CidadeRepository cidadeRepository) {
        criarCidadeSeNaoExistir(
                cidadeRepository,
                "Valdoria",
                "Uma aldeia simples cercada por campos e estradas perigosas. É o primeiro refúgio dos aventureiros iniciantes.",
                1,
                1
        );

        criarCidadeSeNaoExistir(
                cidadeRepository,
                "Bosque de Narth",
                "Uma floresta antiga onde os uivos ecoam mesmo quando não há vento. Criaturas sombrias caçam entre as árvores.",
                2,
                3
        );

        criarCidadeSeNaoExistir(
                cidadeRepository,
                "Ruínas de Caldris",
                "Uma cidade destruída por magia antiga. Vozes sussurram entre as pedras quebradas e a névoa nunca desaparece.",
                4,
                5
        );

        criarCidadeSeNaoExistir(
                cidadeRepository,
                "Ferrok",
                "Uma cidade murada de ferro negro. Seus portões foram selados após o surgimento de monstros nas minas.",
                6,
                7
        );

        criarCidadeSeNaoExistir(
                cidadeRepository,
                "Torre do Véu",
                "A fortaleza final onde Malakar, o Bruxo Corrompido, abriu o grimório proibido e rasgou o véu entre mundos.",
                8,
                10
        );
    }

    private void carregarMissoes(
            MissaoRepository missaoRepository,
            CidadeRepository cidadeRepository,
            CriaturaRepository criaturaRepository
    ) {
        Cidade valdoria = buscarCidade(cidadeRepository, "Valdoria");
        Cidade bosque = buscarCidade(cidadeRepository, "Bosque de Narth");
        Cidade ruinas = buscarCidade(cidadeRepository, "Ruínas de Caldris");
        Cidade ferrok = buscarCidade(cidadeRepository, "Ferrok");
        Cidade torre = buscarCidade(cidadeRepository, "Torre do Véu");

        Criatura goblin = buscarCriatura(criaturaRepository, "Goblin Saqueador");
        Criatura lobo = buscarCriatura(criaturaRepository, "Lobo Sombrio");
        Criatura aparicao = buscarCriatura(criaturaRepository, "Aparição da Névoa");
        Criatura troll = buscarCriatura(criaturaRepository, "Troll de Pedra");
        Criatura malakar = buscarCriatura(criaturaRepository, "Malakar, o Bruxo Corrompido");

        carregarMissoesValdoria(missaoRepository, valdoria, goblin);
        carregarMissoesBosque(missaoRepository, bosque, lobo);
        carregarMissoesRuinas(missaoRepository, ruinas, aparicao);
        carregarMissoesFerrok(missaoRepository, ferrok, troll);
        carregarMissoesTorre(missaoRepository, torre, malakar);
    }

    private void carregarMissoesValdoria(MissaoRepository repository, Cidade cidade, Criatura criatura) {
        criarMissaoSeNaoExistir(repository, "O Roubo na Aldeia", "Os moradores de Valdoria tiveram seus suprimentos roubados por um Goblin Saqueador.", cidade, criatura, 1, 120, 30, false);
        criarMissaoSeNaoExistir(repository, "A Ponte Quebrada", "Goblin espreita viajantes próximos à velha ponte de madeira.", cidade, criatura, 1, 100, 25, false);
        criarMissaoSeNaoExistir(repository, "Sinos ao Anoitecer", "Os sinos da capela tocaram sozinhos e atraíram saqueadores para a vila.", cidade, criatura, 1, 110, 25, false);
        criarMissaoSeNaoExistir(repository, "O Celeiro Invadido", "Criaturas pequenas abriram túneis sob o celeiro da família Roven.", cidade, criatura, 1, 115, 28, false);
        criarMissaoSeNaoExistir(repository, "Patrulha da Estrada Sul", "A estrada sul precisa ser limpa antes que os comerciantes retornem.", cidade, criatura, 1, 130, 35, false);
        criarMissaoSeNaoExistir(repository, "A Tocha Apagada", "A torre de vigia perdeu sua chama e algo se move no escuro.", cidade, criatura, 1, 125, 32, false);
        criarMissaoSeNaoExistir(repository, "O Poço dos Sussurros", "Moradores ouviram vozes vindas do poço antigo da praça.", cidade, criatura, 1, 140, 38, false);
        criarMissaoSeNaoExistir(repository, "O Primeiro Juramento", "A vila pede que você prove seu valor protegendo Valdoria ao amanhecer.", cidade, criatura, 1, 150, 45, false);
    }

    private void carregarMissoesBosque(MissaoRepository repository, Cidade cidade, Criatura criatura) {
        criarMissaoSeNaoExistir(repository, "Uivos no Bosque", "Um Lobo Sombrio foi visto rondando o Bosque de Narth.", cidade, criatura, 2, 150, 45, false);
        criarMissaoSeNaoExistir(repository, "A Trilha dos Ossos", "Uma trilha coberta de ossos leva ao coração da floresta.", cidade, criatura, 2, 160, 48, false);
        criarMissaoSeNaoExistir(repository, "Caçadores Desaparecidos", "Três caçadores entraram no bosque e não retornaram.", cidade, criatura, 2, 165, 50, false);
        criarMissaoSeNaoExistir(repository, "Lua Entre Galhos", "Sob a luz da lua, a fera parece mais forte.", cidade, criatura, 2, 170, 55, false);
        criarMissaoSeNaoExistir(repository, "A Árvore Marcada", "Símbolos antigos foram talhados em uma árvore sangrenta.", cidade, criatura, 2, 175, 58, false);
        criarMissaoSeNaoExistir(repository, "A Clareira Proibida", "Nenhum morador entra na clareira depois do pôr do sol.", cidade, criatura, 2, 180, 60, false);
        criarMissaoSeNaoExistir(repository, "Olhos na Névoa", "Pares de olhos brilham entre a névoa verde do bosque.", cidade, criatura, 2, 190, 65, false);
        criarMissaoSeNaoExistir(repository, "O Alfa Sombrio", "Uma fera maior lidera a matilha e bloqueia o caminho para Caldris.", cidade, criatura, 2, 210, 75, false);
    }

    private void carregarMissoesRuinas(MissaoRepository repository, Cidade cidade, Criatura criatura) {
        criarMissaoSeNaoExistir(repository, "Vozes nas Ruínas", "Uma Aparição da Névoa protege os restos de uma torre caída.", cidade, criatura, 4, 220, 70, false);
        criarMissaoSeNaoExistir(repository, "A Praça Sem Nome", "A praça central desapareceu dos mapas, mas ainda existe entre a névoa.", cidade, criatura, 4, 230, 72, false);
        criarMissaoSeNaoExistir(repository, "O Arquivo Queimado", "Pergaminhos queimados revelam o primeiro sinal da corrupção de Malakar.", cidade, criatura, 4, 240, 75, false);
        criarMissaoSeNaoExistir(repository, "A Escadaria Partida", "Uma escadaria leva a lugar nenhum, mas vozes chamam do alto.", cidade, criatura, 4, 250, 78, false);
        criarMissaoSeNaoExistir(repository, "O Sino Afundado", "Um sino enterrado toca quando a névoa se fecha.", cidade, criatura, 4, 260, 82, false);
        criarMissaoSeNaoExistir(repository, "Sombras de Caldris", "Sombras de antigos moradores repetem o dia da queda.", cidade, criatura, 4, 270, 85, false);
        criarMissaoSeNaoExistir(repository, "Fragmento do Grimório", "Um fragmento do grimório proibido aparece protegido por espíritos.", cidade, criatura, 4, 290, 95, false);
        criarMissaoSeNaoExistir(repository, "A Última Memória", "A última lembrança da cidade pode revelar como entrar em Ferrok.", cidade, criatura, 4, 310, 105, false);
    }

    private void carregarMissoesFerrok(MissaoRepository repository, Cidade cidade, Criatura criatura) {
        criarMissaoSeNaoExistir(repository, "O Portão de Pedra", "Um Troll de Pedra bloqueia o portão principal de Ferrok.", cidade, criatura, 6, 350, 120, false);
        criarMissaoSeNaoExistir(repository, "A Mina Selada", "Os mineiros lacraram a entrada depois de ouvir passos gigantes.", cidade, criatura, 6, 360, 125, false);
        criarMissaoSeNaoExistir(repository, "Martelos Silenciados", "As forjas pararam e nenhum ferreiro ousa reacendê-las.", cidade, criatura, 6, 370, 130, false);
        criarMissaoSeNaoExistir(repository, "A Muralha Trincada", "Algo bate contra a muralha toda noite.", cidade, criatura, 6, 380, 135, false);
        criarMissaoSeNaoExistir(repository, "O General de Ferro", "Um antigo general pede ajuda para reunir soldados contra Malakar.", cidade, criatura, 6, 390, 140, false);
        criarMissaoSeNaoExistir(repository, "Pedras que Respiram", "Estátuas antigas parecem observar quem passa.", cidade, criatura, 6, 400, 145, false);
        criarMissaoSeNaoExistir(repository, "O Coração da Mina", "No fundo da mina, uma pedra viva pulsa com energia sombria.", cidade, criatura, 6, 420, 155, false);
        criarMissaoSeNaoExistir(repository, "A Marcha para o Véu", "Com Ferrok livre, resta abrir caminho para a Torre do Véu.", cidade, criatura, 6, 450, 170, false);
    }

    private void carregarMissoesTorre(MissaoRepository repository, Cidade cidade, Criatura criatura) {
        criarMissaoSeNaoExistir(repository, "Portões da Torre do Véu", "Os portões da fortaleza estão protegidos por magia corrupta.", cidade, criatura, 8, 500, 180, false);
        criarMissaoSeNaoExistir(repository, "Escadas do Abismo", "Cada degrau mostra uma lembrança falsa criada por Malakar.", cidade, criatura, 8, 520, 190, false);
        criarMissaoSeNaoExistir(repository, "O Salão dos Ecos", "Vozes imitam aliados mortos para quebrar sua vontade.", cidade, criatura, 8, 540, 200, false);
        criarMissaoSeNaoExistir(repository, "A Biblioteca Proibida", "Livros vivos tentam proteger os segredos do grimório.", cidade, criatura, 8, 560, 210, false);
        criarMissaoSeNaoExistir(repository, "O Espelho Corrompido", "Um reflexo sombrio do herói tenta impedi-lo.", cidade, criatura, 8, 580, 220, false);
        criarMissaoSeNaoExistir(repository, "As Correntes do Véu", "Correntes mágicas prendem as almas das cidades conquistadas.", cidade, criatura, 8, 600, 230, false);
        criarMissaoSeNaoExistir(repository, "O Ritual Inacabado", "Malakar prepara o último círculo antes da abertura total do Véu.", cidade, criatura, 8, 650, 250, false);
        criarMissaoSeNaoExistir(repository, "O Bruxo do Véu", "No alto da torre, Malakar inicia o ritual final para consumir o reino.", cidade, criatura, 8, 800, 300, true);
    }

    private void criarCriaturaSeNaoExistir(
            CriaturaRepository repository,
            String nome,
            int nivelRecomendado,
            int vidaMaxima,
            int ataque,
            int defesa,
            int chanceAcerto,
            int xpRecompensa,
            int ouroRecompensa
    ) {
        if (repository.findByNome(nome).isPresent()) {
            return;
        }

        repository.save(new Criatura(
                null,
                nome,
                nivelRecomendado,
                vidaMaxima,
                ataque,
                defesa,
                chanceAcerto,
                xpRecompensa,
                ouroRecompensa
        ));
    }

    private void criarCidadeSeNaoExistir(
            CidadeRepository repository,
            String nome,
            String descricao,
            int nivelMinimo,
            int dificuldade
    ) {
        if (repository.findByNome(nome).isPresent()) {
            return;
        }

        repository.save(new Cidade(
                null,
                nome,
                descricao,
                nivelMinimo,
                dificuldade
        ));
    }

    private void criarMissaoSeNaoExistir(
            MissaoRepository repository,
            String titulo,
            String descricao,
            Cidade cidade,
            Criatura criatura,
            int nivelRecomendado,
            int xpRecompensa,
            int ouroRecompensa,
            boolean missaoFinal
    ) {
        if (repository.findByTitulo(titulo).isPresent()) {
            return;
        }

        repository.save(new Missao(
                null,
                titulo,
                descricao,
                cidade.getId(),
                criatura.getId(),
                nivelRecomendado,
                xpRecompensa,
                ouroRecompensa,
                missaoFinal,
                "Você vence a missão e fortalece a esperança nesta região.",
                "Você falha na missão, mas poderá tentar novamente."
        ));
    }

    private Cidade buscarCidade(CidadeRepository cidadeRepository, String nome) {
        return cidadeRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Cidade inicial não encontrada: " + nome));
    }

    private Criatura buscarCriatura(CriaturaRepository criaturaRepository, String nome) {
        return criaturaRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Criatura inicial não encontrada: " + nome));
    }
}