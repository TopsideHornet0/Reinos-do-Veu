package com.reinosdoveu.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JogadorRequest {

    @NotBlank(message = "O nome do jogador é obrigatório.")
    @Size(min = 3, max = 60, message = "O nome do jogador deve ter entre 3 e 60 caracteres.")
    private String nome;

    @NotBlank(message = "O e-mail do jogador é obrigatório.")
    @Email(message = "Informe um e-mail válido.")
    private String email;

    @NotBlank(message = "A senha é obrigatória.")
    @Size(min = 6, max = 100, message = "A senha deve ter entre 6 e 100 caracteres.")
    private String senha;
}