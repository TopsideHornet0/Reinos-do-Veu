package com.reinosdoveu.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
public class ErroResponse {

    private LocalDateTime timestamp;

    private int status;

    private String erro;

    private String mensagem;

    private String caminho;

    private Map<String, String> campos;
}