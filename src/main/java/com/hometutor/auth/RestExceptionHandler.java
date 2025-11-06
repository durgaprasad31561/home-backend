package com.hometutor.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.Map;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                             .body(Map.of("error", ex.getMessage() == null ? "error" : ex.getMessage()));
    }

    // handle BadCredentialsException explicitly if you want:
    // @ExceptionHandler(BadCredentialsException.class) ...
}