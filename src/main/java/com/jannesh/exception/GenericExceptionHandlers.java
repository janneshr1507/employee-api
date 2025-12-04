package com.jannesh.exception;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@ControllerAdvice
public class GenericExceptionHandlers {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> runtimeExceptionHandler(RuntimeException exception) {
        Map<String, Object> errorObj = new LinkedHashMap<>();
        errorObj.put("statusCode", 500);
        errorObj.put("errorMessage", "Runtime Exception");
        errorObj.put("errorInformation", exception.getMessage());
        return new ResponseEntity<>(errorObj, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<?> entityNotFoundExceptionHandler(EntityNotFoundException exception) {
        Map<String, Object> errorObj = new LinkedHashMap<>();
        errorObj.put("statusCode", 500);
        errorObj.put("errorMessage", "EntityNotFound Exception");
        errorObj.put("errorInformation", exception.getMessage());
        return new ResponseEntity<>(errorObj, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
