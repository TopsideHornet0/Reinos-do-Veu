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
        if (criaturaRepository.count() == 0) {
            criaturaRepository.save(new Criatura(
                    null,
                    "Goblin Saqueador",
                    1,
                    45,
                    10,
                    2,
                    60,
                    120,
                    30
            ));

            criaturaRepository.save(new Criatura(
                    null,
                    "Lobo Sombrio",
                    2,
                    70,
                    14,
                    4,
                    65,
                    150,
                    45
            ));

            criaturaRepository.save(new Criatura(
                    null,
                    "Aparição da Névoa",
                    4,
                    95,
                    18,
                    6,
                    70,
                    220,
                    70
            ));

            criaturaRepository.save(new Criatura(
                    null,
                    "Troll de Pedra",
                    6,
                    140,
                    24,
                    10,
                    55,
                    350,
                    120
            ));

            criaturaRepository.save(new Criatura(
                    null,
                    "Malakar, o Bruxo Corrompido",
                    8,
                    180,
                    30,
                    8,
                    75,
                    800,
                    300
            ));
        }
    }

    private void carregarCidades(CidadeRepository cidadeRepository) {
        if (cidadeRepository.count() == 0) {
            cidadeRepository.save(new Cidade(
                    null,
                    "Valdoria",
                    "Uma aldeia simples cercada por campos e estradas perigosas. É o primeiro refúgio dos aventureiros iniciantes.",
                    1,
                    1
            ));

            cidadeRepository.save(new Cidade(
                    null,
                    "Bosque de Narth",
                    "Uma floresta antiga onde os uivos ecoam mesmo quando não há vento. Criaturas sombrias caçam entre as árvores.",
                    2,
                    3
            ));

            cidadeRepository.save(new Cidade(
                    null,
                    "Ruínas de Caldris",
                    "Uma cidade destruída por magia antiga. Vozes sussurram entre as pedras quebradas e a névoa nunca desaparece.",
                    4,
                    5
            ));

            cidadeRepository.save(new Cidade(
                    null,
                    "Ferrok",
                    "Uma cidade murada de ferro negro. Seus portões foram selados após o surgimento de monstros nas minas.",
                    6,
                    7
            ));

            cidadeRepository.save(new Cidade(
                    null,
                    "Torre do Véu",
                    "A fortaleza final onde Malakar, o Bruxo Corrompido, abriu o grimório proibido e rasgou o véu entre mundos.",
                    8,
                    10
            ));
        }
    }

    private void carregarMissoes(
            MissaoRepository missaoRepository,
            CidadeRepository cidadeRepository,
            CriaturaRepository criaturaRepository
    ) {
        if (missaoRepository.count() == 0) {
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

            missaoRepository.save(new Missao(
                    null,
                    "O Roubo na Aldeia",
                    "Os moradores de Valdoria tiveram seus suprimentos roubados por um Goblin Saqueador. O herói deve recuperar os mantimentos antes do anoitecer.",
                    valdoria.getId(),
                    goblin.getId(),
                    1,
                    120,
                    30,
                    false,
                    "Você recupera os suprimentos e ganha a confiança de Valdoria.",
                    "O Goblin escapa e a aldeia passa fome durante a noite."
            ));

            missaoRepository.save(new Missao(
                    null,
                    "Uivos no Bosque",
                    "Um Lobo Sombrio foi visto rondando o Bosque de Narth. Caçadores desapareceram e marcas estranhas foram encontradas nas árvores.",
                    bosque.getId(),
                    lobo.getId(),
                    2,
                    150,
                    45,
                    false,
                    "Você derrota a fera e abre um caminho seguro pelo bosque.",
                    "O Lobo Sombrio domina a trilha e impede a passagem dos viajantes."
            ));

            missaoRepository.save(new Missao(
                    null,
                    "Vozes nas Ruínas",
                    "Nas Ruínas de Caldris, uma Aparição da Névoa protege os restos de uma torre caída. Dizem que ela guarda pistas sobre Malakar.",
                    ruinas.getId(),
                    aparicao.getId(),
                    4,
                    220,
                    70,
                    false,
                    "Você dissipa a aparição e encontra fragmentos do grimório proibido.",
                    "A névoa se espalha e Caldris fica ainda mais amaldiçoada."
            ));

            missaoRepository.save(new Missao(
                    null,
                    "O Portão de Pedra",
                    "Em Ferrok, um Troll de Pedra bloqueia o portão principal. Sem derrotá-lo, nenhum exército poderá marchar contra Malakar.",
                    ferrok.getId(),
                    troll.getId(),
                    6,
                    350,
                    120,
                    false,
                    "Você derruba o Troll e os portões de Ferrok se abrem para a guerra final.",
                    "O Troll permanece de pé e Ferrok se isola do restante do reino."
            ));

            missaoRepository.save(new Missao(
                    null,
                    "O Bruxo do Véu",
                    "No alto da Torre do Véu, Malakar prepara o último ritual. Se ele concluir o feitiço, todas as cidades serão consumidas pela corrupção.",
                    torre.getId(),
                    malakar.getId(),
                    8,
                    800,
                    300,
                    true,
                    "Final bom: você derrota Malakar, rompe a maldição e as cidades do reino são libertadas.",
                    "Final ruim: Malakar conclui o ritual e o Véu engole o reino inteiro."
            ));
        }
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