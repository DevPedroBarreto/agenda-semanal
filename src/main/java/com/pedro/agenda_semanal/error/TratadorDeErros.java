package com.pedro.agenda_semanal.error;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class TratadorDeErros {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErroResponse> regraDeNegocio(IllegalArgumentException e) {
        ErroResponse corpo = new ErroResponse(400, e.getMessage(), List.of());
        return ResponseEntity.badRequest().body(corpo);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> validacao(MethodArgumentNotValidException e) {
        List<String> detalhes = e.getBindingResult().getFieldErrors().stream()
                .map(campo -> campo.getField() + ": " + campo.getDefaultMessage())
                .toList();

        ErroResponse corpo = new ErroResponse(400, "Dados inválidos", detalhes);
        return ResponseEntity.badRequest().body(corpo);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResponse> jsonInvalido(HttpMessageNotReadableException e) {
        ErroResponse corpo = new ErroResponse(400, "JSON inválido. Confira os campos e os formatos.", List.of());
        return ResponseEntity.badRequest().body(corpo);
    }

}
