package com.miempresa.authjwt.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        // Devuelve el mensaje de la excepción en la respuesta
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)  // o INTERNAL_SERVER_ERROR si prefieres 500
                .body(ex.getMessage());
    }

    // Puedes agregar más handlers para otras excepciones si lo deseas
}