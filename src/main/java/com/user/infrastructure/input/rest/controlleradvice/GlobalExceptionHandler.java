package com.user.infrastructure.input.rest.controlleradvice;

import com.user.domain.helper.exceptions.DateConflictException;
import com.user.domain.helper.exceptions.DuplicateBootcampsException;
import com.user.infrastructure.helper.exceptions.UserNotFoundException;
import com.user.infrastructure.input.rest.dto.response.ExceptionResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DateConflictException.class)
    public ResponseEntity<ExceptionResponseDTO> handlerDateConflictException(DateConflictException exception) {
        ExceptionResponseDTO response = ExceptionResponseDTO.builder()
                .message(exception.getMessage())
                .statusCode(exception.getStatusCode())
                .details(exception.getDetails())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    @ExceptionHandler(DuplicateBootcampsException.class)
    public ResponseEntity<ExceptionResponseDTO> handlerDuplicateBootcampsException(DuplicateBootcampsException exception) {
        ExceptionResponseDTO response = ExceptionResponseDTO.builder()
                .message(exception.getMessage())
                .statusCode(exception.getStatusCode())
                .details(exception.getDetails())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(response);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ExceptionResponseDTO> handlerUserNotFoundException(UserNotFoundException exception) {
        ExceptionResponseDTO response = ExceptionResponseDTO.builder()
                .message(exception.getMessage())
                .statusCode(exception.getStatusCode())
                .details(exception.getDetails())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

}
