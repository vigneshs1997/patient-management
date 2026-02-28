package org.pm.stack.patientservice.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.View;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private final View error;

    public GlobalExceptionHandler(View error) {
        this.error = error;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException exception){
       Map<String,String> errors = new HashMap<>();
       exception.getBindingResult().getFieldErrors() //FieldErrors means each field error
               .forEach(error->errors.put(error.getField(), error.getDefaultMessage()));
       return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handleEmailAlreadyExistsException(EmailAlreadyExistsException ex) {
        log.warn("Email address already exists: {}",ex.getMessage());
       Map<String, String> errors = new HashMap<>();
       errors.put("message", "Email address already exists");
       return ResponseEntity.badRequest().body(errors);
    }
    @ExceptionHandler(PatientNotFoundExcepton.class)
    public ResponseEntity<Map<String,String>> handlePatientNotFoundExcepton(PatientNotFoundExcepton ex){
       log.warn("Patient not found: {}",ex.getMessage());
       Map<String,String> errors = new HashMap<>();
       errors.put("message","Patient not found");
       return ResponseEntity.badRequest().body(errors);
    }
}
