package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.ClasseHeroiResponse;
import com.reinosdoveu.enums.ClasseHeroi;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClasseHeroiService {

    public List<ClasseHeroiResponse> listarClasses() {
        return List.of(
                new ClasseHeroiResponse(
                        ClasseHeroi.CAVALEIRO_DO_VEU,
                        "Cavaleiro do Véu",
                        "Guerreiro protetor que usa espada e escudo para resistir à corrupção dimensional.",
                        "Defesa alta, boa vida e combate direto.",
                        "Defesa",
                        "Fácil",
                        true
                ),
                new ClasseHeroiResponse(
                        ClasseHeroi.ARQUEIRA_SOMBRIA,
                        "Arqueira Sombria",
                        "Combatente ágil que ataca de longe com precisão e dano crítico.",
                        "Velocidade, dano à distância e ataques críticos.",
                        "Agilidade",
                        "Média",
                        false
                ),
                new ClasseHeroiResponse(
                        ClasseHeroi.MAGA_RUNICA,
                        "Maga Rúnica",
                        "Usuária de runas antigas capaz de causar dano mágico e controlar inimigos.",
                        "Magia, runas, dano elemental e controle.",
                        "Inteligência",
                        "Média",
                        true
                ),
                new ClasseHeroiResponse(
                        ClasseHeroi.BARBARO_DAS_MONTANHAS,
                        "Bárbaro das Montanhas",
                        "Guerreiro brutal de Khar’Duun, focado em força, vida alta e machado.",
                        "Força bruta, muita vida e dano pesado.",
                        "Força",
                        "Fácil",
                        true
                ),
                new ClasseHeroiResponse(
                        ClasseHeroi.LADINO_DAS_CINZAS,
                        "Ladino das Cinzas",
                        "Assassino veloz que usa adagas, veneno rúnico e ataques críticos.",
                        "Furtividade, veneno, velocidade e crítico.",
                        "Agilidade",
                        "Difícil",
                        false
                )
        );
    }
}