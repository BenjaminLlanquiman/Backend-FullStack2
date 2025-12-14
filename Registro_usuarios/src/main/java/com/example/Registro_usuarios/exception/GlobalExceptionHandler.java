package com.example.Registro_usuarios.exception;

import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
       @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleDataIntegrity(
            DataIntegrityViolationException ex) {

        String mensaje = "Dato duplicado";

        String causa = ex.getMostSpecificCause().getMessage();

        if (causa != null && causa.contains("run")) {
            mensaje = "Este RUN ya está en uso";
        }

        if (causa != null && causa.contains("correo")) {
            mensaje = "Este correo ya está en uso";
        }

        return ResponseEntity
                .status(HttpStatus.CONFLICT) // 🔥 409
                .body(Map.of("message", mensaje));
    }
    
}
