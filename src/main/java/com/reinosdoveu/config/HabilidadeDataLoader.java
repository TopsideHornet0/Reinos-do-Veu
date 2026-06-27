package com.reinosdoveu.config;

import com.reinosdoveu.entity.Habilidade;
import com.reinosdoveu.enums.ClasseHeroi;
import com.reinosdoveu.enums.Elemento;
import com.reinosdoveu.enums.TipoHabilidade;
import com.reinosdoveu.repository.HabilidadeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HabilidadeDataLoader implements CommandLineRunner {

    private final HabilidadeRepository habilidadeRepository;

    public HabilidadeDataLoader(HabilidadeRepository habilidadeRepository) {
        this.habilidadeRepository = habilidadeRepository;
    }

    @Override
    public void run(String... args) {
        carregarHabilidadesOficiaisSeasonUm();
        carregarHabilidadesAntigasParaCompatibilidade();
    }

    private void carregarHabilidadesOficiaisSeasonUm() {
        // Cavaleiro do Véu
        criarOuAtualizarHabilidade(
                "Corte do Juramento",
                "Um golpe firme com a Espada do Juramento, canalizando coragem contra a corrupção.",
                ClasseHeroi.CAVALEIRO_DO_VEU,
                TipoHabilidade.ATAQUE,
                Elemento.FISICO,
                22,
                8,
                85,
                "anim_cavaleiro_corte_juramento",
                "som_espada_juramento"
        );

        criarOuAtualizarHabilidade(
                "Muralha do Véu",
                "O Cavaleiro ergue o escudo e reduz o dano do próximo ataque inimigo.",
                ClasseHeroi.CAVALEIRO_DO_VEU,
                TipoHabilidade.DEFESA,
                Elemento.LUZ,
                16,
                10,
                100,
                "anim_cavaleiro_muralha_veu",
                "som_escudo_veu"
        );

        criarOuAtualizarHabilidade(
                "Lâmina do Primeiro Selo",
                "A espada brilha com energia do Primeiro Selo, ferindo criaturas ligadas à Fenda.",
                ClasseHeroi.CAVALEIRO_DO_VEU,
                TipoHabilidade.ATAQUE,
                Elemento.LUZ,
                30,
                18,
                78,
                "anim_cavaleiro_lamina_primeiro_selo",
                "som_luz_cortante"
        );

        criarOuAtualizarHabilidade(
                "Guardião de Valdoria",
                "O Cavaleiro recupera parte da vida ao resistir à corrupção.",
                ClasseHeroi.CAVALEIRO_DO_VEU,
                TipoHabilidade.CURA,
                Elemento.LUZ,
                24,
                16,
                100,
                "anim_cavaleiro_guardiao_valdoria",
                "som_cura_luz"
        );

        // Arqueira Sombria
        criarOuAtualizarHabilidade(
                "Flecha da Lua Partida",
                "Uma flecha rápida feita para atravessar sombras e criaturas do Véu.",
                ClasseHeroi.ARQUEIRA_SOMBRIA,
                TipoHabilidade.ATAQUE,
                Elemento.SOMBRA,
                24,
                10,
                88,
                "anim_arqueira_flecha_lua_partida",
                "som_flecha_sombria"
        );

        criarOuAtualizarHabilidade(
                "Disparo Preciso",
                "Um tiro calculado contra o ponto fraco do inimigo.",
                ClasseHeroi.ARQUEIRA_SOMBRIA,
                TipoHabilidade.ATAQUE,
                Elemento.FISICO,
                28,
                14,
                82,
                "anim_arqueira_disparo_preciso",
                "som_arco_preciso"
        );

        criarOuAtualizarHabilidade(
                "Passo Silencioso",
                "A Arqueira some entre as sombras e reduz o dano recebido.",
                ClasseHeroi.ARQUEIRA_SOMBRIA,
                TipoHabilidade.DEFESA,
                Elemento.SOMBRA,
                15,
                12,
                100,
                "anim_arqueira_passo_silencioso",
                "som_sombra_movimento"
        );

        criarOuAtualizarHabilidade(
                "Flecha do Eclipse",
                "Uma flecha carregada com energia lunar capaz de ferir corpos corrompidos.",
                ClasseHeroi.ARQUEIRA_SOMBRIA,
                TipoHabilidade.ATAQUE,
                Elemento.LUZ,
                34,
                22,
                76,
                "anim_arqueira_flecha_eclipse",
                "som_eclipse"
        );

        // Maga Rúnica
        criarOuAtualizarHabilidade(
                "Runa de Fogo",
                "A Maga desenha uma runa flamejante que explode sobre o inimigo.",
                ClasseHeroi.MAGA_RUNICA,
                TipoHabilidade.ATAQUE,
                Elemento.FOGO,
                30,
                18,
                82,
                "anim_maga_runa_fogo",
                "som_runa_fogo"
        );

        criarOuAtualizarHabilidade(
                "Selo de Gelo",
                "Um selo congelante prende o inimigo e causa dano elemental.",
                ClasseHeroi.MAGA_RUNICA,
                TipoHabilidade.ATAQUE,
                Elemento.GELO,
                28,
                16,
                84,
                "anim_maga_selo_gelo",
                "som_gelo_runico"
        );

        criarOuAtualizarHabilidade(
                "Barreira Rúnica",
                "Runas flutuam ao redor da Maga, reduzindo o dano recebido.",
                ClasseHeroi.MAGA_RUNICA,
                TipoHabilidade.DEFESA,
                Elemento.ARCANO,
                18,
                14,
                100,
                "anim_maga_barreira_runica",
                "som_barreira_arcana"
        );

        criarOuAtualizarHabilidade(
                "Pulso do Véu Arcano",
                "Uma onda arcana desestabiliza energia dimensional.",
                ClasseHeroi.MAGA_RUNICA,
                TipoHabilidade.ATAQUE,
                Elemento.ARCANO,
                38,
                26,
                76,
                "anim_maga_pulso_veu_arcano",
                "som_pulso_arcano"
        );

        // Bárbaro das Montanhas
        criarOuAtualizarHabilidade(
                "Golpe de Pedra Negra",
                "Um ataque brutal com o Machado de Pedra Negra.",
                ClasseHeroi.BARBARO_DAS_MONTANHAS,
                TipoHabilidade.ATAQUE,
                Elemento.FISICO,
                34,
                8,
                78,
                "anim_barbaro_golpe_pedra_negra",
                "som_machado_pesado"
        );

        criarOuAtualizarHabilidade(
                "Fúria Vulcânica",
                "O Bárbaro canaliza a força das montanhas em um golpe flamejante.",
                ClasseHeroi.BARBARO_DAS_MONTANHAS,
                TipoHabilidade.ATAQUE,
                Elemento.FOGO,
                40,
                18,
                72,
                "anim_barbaro_furia_vulcanica",
                "som_furia_vulcao"
        );

        criarOuAtualizarHabilidade(
                "Rugido das Montanhas",
                "O Bárbaro resiste ao próximo ataque com força bruta.",
                ClasseHeroi.BARBARO_DAS_MONTANHAS,
                TipoHabilidade.DEFESA,
                Elemento.FISICO,
                20,
                10,
                100,
                "anim_barbaro_rugido_montanhas",
                "som_rugido_montanha"
        );

        criarOuAtualizarHabilidade(
                "Machado Quebra-Selos",
                "Um golpe devastador capaz de romper estruturas corrompidas.",
                ClasseHeroi.BARBARO_DAS_MONTANHAS,
                TipoHabilidade.ATAQUE,
                Elemento.FISICO,
                48,
                24,
                68,
                "anim_barbaro_machado_quebra_selos",
                "som_quebra_selo"
        );

        // Ladino das Cinzas
        criarOuAtualizarHabilidade(
                "Corte da Cinza Fria",
                "Um corte rápido com as adagas da antiga ordem das cinzas.",
                ClasseHeroi.LADINO_DAS_CINZAS,
                TipoHabilidade.ATAQUE,
                Elemento.FISICO,
                24,
                8,
                90,
                "anim_ladino_corte_cinza_fria",
                "som_adaga_rapida"
        );

        criarOuAtualizarHabilidade(
                "Veneno Rúnico",
                "As adagas aplicam veneno rúnico capaz de enfraquecer criaturas e cultistas.",
                ClasseHeroi.LADINO_DAS_CINZAS,
                TipoHabilidade.ATAQUE,
                Elemento.VENENO,
                30,
                14,
                84,
                "anim_ladino_veneno_runico",
                "som_veneno"
        );

        criarOuAtualizarHabilidade(
                "Sombra Entre Véus",
                "O Ladino desaparece em fumaça e reduz o dano recebido.",
                ClasseHeroi.LADINO_DAS_CINZAS,
                TipoHabilidade.DEFESA,
                Elemento.SOMBRA,
                14,
                12,
                100,
                "anim_ladino_sombra_entre_veus",
                "som_fumaca_sombra"
        );

        criarOuAtualizarHabilidade(
                "Adagas da Noite Eterna",
                "Um ataque crítico com duas adagas envolvidas por sombra dimensional.",
                ClasseHeroi.LADINO_DAS_CINZAS,
                TipoHabilidade.ATAQUE,
                Elemento.SOMBRA,
                38,
                22,
                76,
                "anim_ladino_adagas_noite_eterna",
                "som_adagas_sombra"
        );
    }

    private void carregarHabilidadesAntigasParaCompatibilidade() {
        criarOuAtualizarHabilidade("Golpe de Ferro", "Ataque físico básico do cavaleiro.", ClasseHeroi.CAVALEIRO, TipoHabilidade.ATAQUE, Elemento.FISICO, 18, 5, 85, "anim_golpe_ferro", "som_espada");
        criarOuAtualizarHabilidade("Corte Pesado", "Ataque forte do cavaleiro.", ClasseHeroi.CAVALEIRO, TipoHabilidade.ATAQUE, Elemento.FISICO, 28, 12, 70, "anim_corte_pesado", "som_espada_pesada");
        criarOuAtualizarHabilidade("Defesa Real", "Reduz o dano recebido.", ClasseHeroi.CAVALEIRO, TipoHabilidade.DEFESA, Elemento.FISICO, 15, 8, 100, "anim_defesa_real", "som_escudo");
        criarOuAtualizarHabilidade("Investida", "Ataque rápido com espada e escudo.", ClasseHeroi.CAVALEIRO, TipoHabilidade.ATAQUE, Elemento.FISICO, 22, 9, 80, "anim_investida", "som_investida");

        criarOuAtualizarHabilidade("Ataque Furtivo", "Ataque rápido do ladino.", ClasseHeroi.LADINO, TipoHabilidade.ATAQUE, Elemento.FISICO, 22, 7, 90, "anim_ataque_furtivo", "som_adaga");
        criarOuAtualizarHabilidade("Lâmina Venenosa", "Ataque com veneno.", ClasseHeroi.LADINO, TipoHabilidade.ATAQUE, Elemento.VENENO, 26, 10, 82, "anim_lamina_venenosa", "som_veneno");
        criarOuAtualizarHabilidade("Esquiva Rápida", "Reduz dano recebido.", ClasseHeroi.LADINO, TipoHabilidade.DEFESA, Elemento.FISICO, 12, 6, 100, "anim_esquiva_rapida", "som_esquiva");
        criarOuAtualizarHabilidade("Golpe Crítico", "Ataque de alto dano.", ClasseHeroi.LADINO, TipoHabilidade.ATAQUE, Elemento.FISICO, 34, 16, 65, "anim_golpe_critico", "som_critico");

        criarOuAtualizarHabilidade("Bola de Fogo", "Magia ofensiva de fogo.", ClasseHeroi.MAGO, TipoHabilidade.ATAQUE, Elemento.FOGO, 32, 18, 82, "anim_bola_fogo", "som_fogo");
        criarOuAtualizarHabilidade("Raio de Gelo", "Magia ofensiva de gelo.", ClasseHeroi.MAGO, TipoHabilidade.ATAQUE, Elemento.GELO, 28, 15, 85, "anim_raio_gelo", "som_gelo");
        criarOuAtualizarHabilidade("Escudo Arcano", "Reduz dano recebido.", ClasseHeroi.MAGO, TipoHabilidade.DEFESA, Elemento.ARCANO, 14, 12, 100, "anim_escudo_arcano", "som_arcano");
        criarOuAtualizarHabilidade("Explosão Arcana", "Ataque mágico poderoso.", ClasseHeroi.MAGO, TipoHabilidade.ATAQUE, Elemento.ARCANO, 42, 28, 70, "anim_explosao_arcana", "som_explosao_arcana");

        criarOuAtualizarHabilidade("Canção da Coragem", "Inspira o herói em combate.", ClasseHeroi.BARDO, TipoHabilidade.DEFESA, Elemento.LUZ, 14, 10, 100, "anim_cancao_coragem", "som_musica");
        criarOuAtualizarHabilidade("Nota Cortante", "Ataque musical cortante.", ClasseHeroi.BARDO, TipoHabilidade.ATAQUE, Elemento.ARCANO, 24, 12, 84, "anim_nota_cortante", "som_nota");
        criarOuAtualizarHabilidade("Confundir Inimigo", "Magia musical defensiva.", ClasseHeroi.BARDO, TipoHabilidade.DEFESA, Elemento.ARCANO, 12, 10, 100, "anim_confundir", "som_confusao");
        criarOuAtualizarHabilidade("Melodia Curativa", "Recupera vida.", ClasseHeroi.BARDO, TipoHabilidade.CURA, Elemento.LUZ, 26, 18, 100, "anim_melodia_curativa", "som_cura");

        criarOuAtualizarHabilidade("Luz Sagrada", "Ataque de luz.", ClasseHeroi.CLERIGO, TipoHabilidade.ATAQUE, Elemento.LUZ, 28, 16, 84, "anim_luz_sagrada", "som_luz");
        criarOuAtualizarHabilidade("Cura Divina", "Recupera vida.", ClasseHeroi.CLERIGO, TipoHabilidade.CURA, Elemento.LUZ, 34, 22, 100, "anim_cura_divina", "som_cura_divina");
        criarOuAtualizarHabilidade("Barreira de Fé", "Reduz dano recebido.", ClasseHeroi.CLERIGO, TipoHabilidade.DEFESA, Elemento.LUZ, 18, 14, 100, "anim_barreira_fe", "som_barreira");
        criarOuAtualizarHabilidade("Julgamento", "Ataque sagrado poderoso.", ClasseHeroi.CLERIGO, TipoHabilidade.ATAQUE, Elemento.LUZ, 38, 26, 75, "anim_julgamento", "som_julgamento");
    }

    private void criarOuAtualizarHabilidade(
            String nome,
            String descricao,
            ClasseHeroi classePermitida,
            TipoHabilidade tipo,
            Elemento elemento,
            int poder,
            int custoMana,
            int chanceAcerto,
            String animacao,
            String som
    ) {
        Habilidade habilidade = habilidadeRepository.findByNome(nome)
                .orElse(new Habilidade());

        habilidade.setNome(nome);
        habilidade.setDescricao(descricao);
        habilidade.setClassePermitida(classePermitida);
        habilidade.setTipo(tipo);
        habilidade.setElemento(elemento);
        habilidade.setPoder(poder);
        habilidade.setCustoMana(custoMana);
        habilidade.setChanceAcerto(chanceAcerto);
        habilidade.setAnimacao(animacao);
        habilidade.setSom(som);

        habilidadeRepository.save(habilidade);
    }
}