package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.HeroiSeasonResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HeroiSeasonService {

    public List<HeroiSeasonResponse> listarHeroisSeasonUm() {
        return List.of(
                new HeroiSeasonResponse(
                        "CAVALEIRO_DO_VEU",
                        "Cavaleiro do Véu",
                        "Defesa, espada, escudo e resistência.",
                        "Um guerreiro protetor que resiste à corrupção e protege inocentes. Ideal para jogadores que gostam de sobreviver mais tempo em combate.",
                        "Espada do Juramento",
                        "Espada do Juramento → Lâmina do Primeiro Selo → Espada do Véu Desperto",
                        "Tanque / Defensor",
                        "Defesa",
                        "Fácil",
                        true,
                        "heroi_cavaleiro_do_veu"
                ),
                new HeroiSeasonResponse(
                        "ARQUEIRA_SOMBRIA",
                        "Arqueira Sombria",
                        "Velocidade, dano à distância, precisão e ataques críticos.",
                        "Uma combatente ágil que ataca de longe e consegue atingir criaturas ligadas ao Véu e às sombras.",
                        "Arco da Lua Partida",
                        "Arco da Lua Partida → Arco das Sombras Silenciosas → Arco do Eclipse",
                        "Dano à distância / Crítico",
                        "Agilidade",
                        "Média",
                        false,
                        "heroi_arqueira_sombria"
                ),
                new HeroiSeasonResponse(
                        "MAGA_RUNICA",
                        "Maga Rúnica",
                        "Magia, runas, dano elemental e controle de inimigos.",
                        "Uma estudiosa da magia rúnica capaz de ler símbolos antigos, revelar ilusões e enfraquecer magia dimensional.",
                        "Cajado de Lunária",
                        "Cajado de Lunária → Cajado das Runas Partidas → Cajado do Véu Arcano",
                        "Mago / Controle / Dano mágico",
                        "Inteligência",
                        "Média",
                        true,
                        "heroi_maga_runica"
                ),
                new HeroiSeasonResponse(
                        "BARBARO_DAS_MONTANHAS",
                        "Bárbaro das Montanhas",
                        "Força bruta, vida alta, machado e dano pesado.",
                        "Um guerreiro das montanhas de Khar’Duun, feito para quebrar armaduras, portões, correntes mágicas e estruturas corrompidas.",
                        "Machado de Pedra Negra",
                        "Machado de Pedra Negra → Machado Vulcânico → Machado Quebra-Selos",
                        "Dano pesado / Sobrevivência",
                        "Força",
                        "Fácil",
                        true,
                        "heroi_barbaro_das_montanhas"
                ),
                new HeroiSeasonResponse(
                        "LADINO_DAS_CINZAS",
                        "Ladino das Cinzas",
                        "Velocidade, veneno, furtividade e dano crítico.",
                        "Um assassino ágil que usa adagas e veneno rúnico para enfraquecer cultistas, magos corrompidos e criaturas rápidas.",
                        "Adagas da Cinza Fria",
                        "Adagas da Cinza Fria → Adagas do Sussurro → Adagas da Noite Eterna",
                        "Assassino / Crítico / Veneno",
                        "Agilidade",
                        "Difícil",
                        false,
                        "heroi_ladino_das_cinzas"
                )
        );
    }
}