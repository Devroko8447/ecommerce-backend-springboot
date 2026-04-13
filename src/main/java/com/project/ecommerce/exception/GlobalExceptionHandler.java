package com.project.ecommerce.exception;

import com.project.ecommerce.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<String>> handle(RuntimeException e) {

        return ResponseEntity.badRequest()
                .body(new ApiResponse<>(e.getMessage(), null));
    }
}