package com.reinosdoveu.service;

import com.reinosdoveu.dto.ClasseHeroiResponse;
import com.reinosdoveu.enums.ClasseHeroi;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClasseHeroiService {

    public List<ClasseHeroiResponse> listarClasses() {
        return List.of(
                new ClasseHeroiResponse(
                        ClasseHeroi.CAVALEIRO,
                        "Cavaleiro",
                        "Um guerreiro resistente, treinado para proteger o reino na linha de frente.",
                        "Combate físico, alta vida, boa defesa e ataques diretos.",
                        "Força e Defesa",
                        "Fácil",
                        true
                ),
                new ClasseHeroiResponse(
                        ClasseHeroi.LADINO,
                        "Ladino",
                        "Um combatente ágil que vence pela velocidade, precisão e veneno.",
                        "Ataques rápidos, golpes críticos e dano físico estratégico.",
                        "Agilidade",
                        "Média",
                        false
                ),
                new ClasseHeroiResponse(
                        ClasseHeroi.MAGO,
                        "Mago",
                        "Um usuário de magia arcana capaz de causar grande dano elemental.",
                        "Alto dano mágico, uso intenso de mana e exploração de fraquezas elementais.",
                        "Inteligência e Poder Mágico",
                        "Média",
                        true
                ),
                new ClasseHeroiResponse(
                        ClasseHeroi.BARDO,
                        "Bardo",
                        "Um artista místico que mistura música, magia, cura e confusão.",
                        "Suporte, cura leve, magia sonora e controle do inimigo.",
                        "Carisma",
                        "Média",
                        false
                ),
                new ClasseHeroiResponse(
                        ClasseHeroi.CLERIGO,
                        "Clérigo",
                        "Um servo da luz capaz de curar, proteger e enfrentar criaturas sombrias.",
                        "Cura, defesa mágica e dano de luz contra inimigos corrompidos.",
                        "Poder Mágico e Resistência Mágica",
                        "Fácil",
                        true
                )
        );
    }
}