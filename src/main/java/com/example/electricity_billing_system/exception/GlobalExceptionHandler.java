package com.example.electricity_billing_system.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidation(MethodArgumentNotValidException ex) {
        if (ex.getBindingResult().hasErrors() && ex.getBindingResult().getFieldError() != null) {
            return ResponseEntity
                    .badRequest()
                    .body(ex.getBindingResult().getFieldError().getDefaultMessage());
        } else {
            return ResponseEntity.badRequest().body("Validation error");
        }
    }
}
