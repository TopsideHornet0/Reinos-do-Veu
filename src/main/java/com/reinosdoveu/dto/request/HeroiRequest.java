package com.reinosdoveu.dto.request;

import com.reinosdoveu.enums.ClasseHeroi;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HeroiRequest {

    private Long jogadorId;

    @NotBlank(message = "O nome do herói é obrigatório.")
    @Size(min = 3, max = 40, message = "O nome do herói deve ter entre 3 e 40 caracteres.")
    private String nome;

    @NotNull(message = "A classe do herói é obrigatória. Use: CAVALEIRO_DO_VEU, ARQUEIRA_SOMBRIA, MAGA_RUNICA, BARBARO_DAS_MONTANHAS ou LADINO_DAS_CINZAS.")
    private ClasseHeroi classe;
}