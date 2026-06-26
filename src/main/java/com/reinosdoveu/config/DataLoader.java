package com.reinosdoveu.config;

import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.repository.CriaturaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner carregarCriaturasIniciais(CriaturaRepository criaturaRepository) {
        return args -> {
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
        };
    }
}