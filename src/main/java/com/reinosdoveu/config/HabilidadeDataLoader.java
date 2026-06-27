package com.reinosdoveu.config;

import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Habilidade;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.enums.Elemento;
import com.reinosdoveu.enums.TipoHabilidade;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.repository.HabilidadeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HabilidadeDataLoader {

    @Bean
    CommandLineRunner carregarHabilidadesIniciais(
            HabilidadeRepository habilidadeRepository,
            CriaturaRepository criaturaRepository
    ) {
        return args -> {
            carregarHabilidades(habilidadeRepository);
            configurarElementosDasCriaturas(criaturaRepository);
        };
    }

    private void carregarHabilidades(HabilidadeRepository habilidadeRepository) {
        if (habilidadeRepository.count() > 0) {
            return;
        }

        habilidadeRepository.save(new Habilidade(
                null,
                "Golpe de Ferro",
                "Um ataque físico firme com espada ou machado.",
                ClasseHeroi.CAVALEIRO,
                TipoHabilidade.ATAQUE,
                Elemento.FISICO,
                18,
                0,
                85,
                "golpe_ferro",
                "sword_hit"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Corte Pesado",
                "Um golpe poderoso, mais lento, mas com dano alto.",
                ClasseHeroi.CAVALEIRO,
                TipoHabilidade.ATAQUE,
                Elemento.FISICO,
                28,
                5,
                60,
                "corte_pesado",
                "heavy_slash"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Defesa Real",
                "Ergue o escudo e reduz o dano recebido no turno.",
                ClasseHeroi.CAVALEIRO,
                TipoHabilidade.DEFESA,
                Elemento.FISICO,
                0,
                4,
                100,
                "defesa_real",
                "shield_block"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Investida",
                "Avança contra o inimigo com força total.",
                ClasseHeroi.CAVALEIRO,
                TipoHabilidade.ATAQUE,
                Elemento.FISICO,
                24,
                6,
                70,
                "investida",
                "charge"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Ataque Furtivo",
                "Um ataque rápido mirando pontos fracos.",
                ClasseHeroi.LADINO,
                TipoHabilidade.ATAQUE,
                Elemento.FISICO,
                20,
                0,
                90,
                "ataque_furtivo",
                "dagger_hit"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Lâmina Venenosa",
                "Corta o inimigo com uma lâmina coberta de veneno.",
                ClasseHeroi.LADINO,
                TipoHabilidade.ATAQUE,
                Elemento.VENENO,
                24,
                8,
                75,
                "lamina_venenosa",
                "poison_slash"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Esquiva Rápida",
                "Evita parte do dano inimigo neste turno.",
                ClasseHeroi.LADINO,
                TipoHabilidade.DEFESA,
                Elemento.FISICO,
                0,
                5,
                100,
                "esquiva_rapida",
                "dash"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Golpe Crítico",
                "Um ataque arriscado com alto dano.",
                ClasseHeroi.LADINO,
                TipoHabilidade.ATAQUE,
                Elemento.FISICO,
                32,
                10,
                55,
                "golpe_critico",
                "critical_hit"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Bola de Fogo",
                "Lança uma esfera flamejante contra o inimigo.",
                ClasseHeroi.MAGO,
                TipoHabilidade.ATAQUE,
                Elemento.FOGO,
                30,
                15,
                80,
                "bola_de_fogo",
                "fire_cast"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Raio de Gelo",
                "Dispara um raio congelante contra o inimigo.",
                ClasseHeroi.MAGO,
                TipoHabilidade.ATAQUE,
                Elemento.GELO,
                26,
                12,
                85,
                "raio_de_gelo",
                "ice_cast"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Escudo Arcano",
                "Cria uma barreira mágica para reduzir dano recebido.",
                ClasseHeroi.MAGO,
                TipoHabilidade.DEFESA,
                Elemento.ARCANO,
                0,
                10,
                100,
                "escudo_arcano",
                "magic_shield"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Explosão Arcana",
                "Libera energia arcana instável em um ataque poderoso.",
                ClasseHeroi.MAGO,
                TipoHabilidade.ATAQUE,
                Elemento.ARCANO,
                38,
                22,
                60,
                "explosao_arcana",
                "arcane_burst"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Canção da Coragem",
                "Uma melodia que protege o herói neste turno.",
                ClasseHeroi.BARDO,
                TipoHabilidade.DEFESA,
                Elemento.LUZ,
                0,
                8,
                100,
                "cancao_coragem",
                "bard_song"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Nota Cortante",
                "Uma onda sonora afiada atinge o inimigo.",
                ClasseHeroi.BARDO,
                TipoHabilidade.ATAQUE,
                Elemento.ARCANO,
                22,
                10,
                85,
                "nota_cortante",
                "sound_slash"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Confundir Inimigo",
                "Uma melodia estranha que causa dano arcano.",
                ClasseHeroi.BARDO,
                TipoHabilidade.ATAQUE,
                Elemento.ARCANO,
                26,
                14,
                75,
                "confundir_inimigo",
                "confuse_spell"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Melodia Curativa",
                "Uma canção suave que recupera vida.",
                ClasseHeroi.BARDO,
                TipoHabilidade.CURA,
                Elemento.LUZ,
                26,
                16,
                100,
                "melodia_curativa",
                "heal_song"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Luz Sagrada",
                "Dispara luz divina contra criaturas sombrias.",
                ClasseHeroi.CLERIGO,
                TipoHabilidade.ATAQUE,
                Elemento.LUZ,
                28,
                12,
                85,
                "luz_sagrada",
                "holy_light"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Cura Divina",
                "Recupera uma boa quantidade de vida.",
                ClasseHeroi.CLERIGO,
                TipoHabilidade.CURA,
                Elemento.LUZ,
                34,
                18,
                100,
                "cura_divina",
                "divine_heal"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Barreira de Fé",
                "Reduz o dano recebido usando energia sagrada.",
                ClasseHeroi.CLERIGO,
                TipoHabilidade.DEFESA,
                Elemento.LUZ,
                0,
                10,
                100,
                "barreira_fe",
                "holy_shield"
        ));

        habilidadeRepository.save(new Habilidade(
                null,
                "Julgamento",
                "Invoca uma sentença divina contra o inimigo.",
                ClasseHeroi.CLERIGO,
                TipoHabilidade.ATAQUE,
                Elemento.LUZ,
                36,
                22,
                65,
                "julgamento",
                "judgement"
        ));
    }

    private void configurarElementosDasCriaturas(CriaturaRepository criaturaRepository) {
        configurarCriatura(criaturaRepository, "Goblin Saqueador", Elemento.FISICO, Elemento.VENENO);
        configurarCriatura(criaturaRepository, "Lobo Sombrio", Elemento.FOGO, Elemento.SOMBRA);
        configurarCriatura(criaturaRepository, "Aparição da Névoa", Elemento.LUZ, Elemento.FISICO);
        configurarCriatura(criaturaRepository, "Troll de Pedra", Elemento.GELO, Elemento.FISICO);
        configurarCriatura(criaturaRepository, "Malakar, o Bruxo Corrompido", Elemento.LUZ, Elemento.SOMBRA);
    }

    private void configurarCriatura(
            CriaturaRepository criaturaRepository,
            String nome,
            Elemento fraqueza,
            Elemento resistencia
    ) {
        criaturaRepository.findByNome(nome).ifPresent(criatura -> {
            criatura.setFraqueza(fraqueza);
            criatura.setResistencia(resistencia);
            criaturaRepository.save(criatura);
        });
    }
}