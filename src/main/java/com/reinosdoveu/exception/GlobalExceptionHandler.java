package com.reinosdoveu.exception;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.reinosdoveu.enums.ClasseHeroi;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErroResponse> tratarRuntimeException(
            RuntimeException exception,
            HttpServletRequest request
    ) {
        ErroResponse erro = new ErroResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                exception.getMessage(),
                request.getRequestURI(),
                null
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> tratarValidacao(
            MethodArgumentNotValidException exception,
            HttpServletRequest request
    ) {
        Map<String, String> campos = new HashMap<>();

        exception.getBindingResult().getFieldErrors().forEach(fieldError -> {
            adicionarErroDeCampoComPrioridade(campos, fieldError);
        });

        ErroResponse erro = new ErroResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                "Existem campos inválidos na requisição.",
                request.getRequestURI(),
                campos
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResponse> tratarJsonInvalido(
            HttpMessageNotReadableException exception,
            HttpServletRequest request
    ) {
        String mensagem = "O corpo da requisição está inválido. Verifique o JSON enviado.";

        Throwable causa = exception.getCause();

        if (causa instanceof InvalidFormatException invalidFormatException) {
            Class<?> tipoAlvo = invalidFormatException.getTargetType();

            if (tipoAlvo == ClasseHeroi.class) {
                mensagem = "Classe de herói inválida. Use uma destas opções: CAVALEIRO, LADINO, MAGO, BARDO ou CLERIGO.";
            }
        }

        ErroResponse erro = new ErroResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                mensagem,
                request.getRequestURI(),
                null
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> tratarErroGenerico(
            Exception exception,
            HttpServletRequest request
    ) {
        ErroResponse erro = new ErroResponse(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                "Ocorreu um erro interno inesperado.",
                request.getRequestURI(),
                null
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }

    private void adicionarErroDeCampoComPrioridade(
            Map<String, String> campos,
            FieldError fieldError
    ) {
        String nomeCampo = fieldError.getField();
        String mensagemNova = fieldError.getDefaultMessage();
        String codigoErro = fieldError.getCode();

        String mensagemAtual = campos.get(nomeCampo);

        if (mensagemAtual == null) {
            campos.put(nomeCampo, mensagemNova);
            return;
        }

        if (erroDeObrigatoriedade(codigoErro)) {
            campos.put(nomeCampo, mensagemNova);
        }
    }

    private boolean erroDeObrigatoriedade(String codigoErro) {
        return "NotBlank".equals(codigoErro)
                || "NotNull".equals(codigoErro)
                || "NotEmpty".equals(codigoErro);
    }
}