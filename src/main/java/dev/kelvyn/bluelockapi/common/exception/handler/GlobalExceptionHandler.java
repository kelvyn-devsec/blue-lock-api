package dev.kelvyn.bluelockapi.common.exception.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import dev.kelvyn.bluelockapi.common.exception.custom.NotFoundException;
import dev.kelvyn.bluelockapi.common.exception.response.NotFoundResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<NotFoundResponse> handleNotFoundException(NotFoundException ex) {
        NotFoundResponse errorResponse = NotFoundResponse.builder()
        .message(ex.getMessage())
        .httpStatusCode(HttpStatus.NOT_FOUND.value())
        .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }
}
