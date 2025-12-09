package com.example.RideBooking.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler  {

    // handle not found error
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleNotFound(NotFoundException exp){
        return buildResponse(exp.getMessage(),"NOT_FOUND",HttpStatus.NOT_FOUND);
    }
    // handle bad request error
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Map<String,Object>> handleBadRequest(BadRequestException exp){
        return buildResponse(exp.getMessage(),"BAD_REQUEST",HttpStatus.BAD_REQUEST);
    }

    // handle validation error
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleValidationException(MethodArgumentNotValidException exp){
        String errorMsg = exp.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        return buildResponse(errorMsg,"VALIDATION_ERROR",HttpStatus.BAD_REQUEST);
    }

    // Helper Method to build JSON structure
    private ResponseEntity<Map<String, Object>> buildResponse(String message, String errorType, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        response.put("error", errorType);
        response.put("message", message);
        response.put("timestamp", LocalDateTime.now());
        return new ResponseEntity<>(response, status);
    }
}
