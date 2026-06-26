package com.reinosdoveu.dto;

import com.reinosdoveu.enums.ClasseHeroi;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HeroiRequest {

    @NotBlank
    private String nome;

    @NotNull
    private ClasseHeroi classe;
}