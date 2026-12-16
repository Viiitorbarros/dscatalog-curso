package com.vitorbarros.dscatalog.exeptions;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class ResourceExeptionHendler {

   @ExceptionHandler(ResourceNotFoundException.class)
   public ResponseEntity<StandardException> entityNotFound(ResourceNotFoundException e , HttpServletRequest request){
    HttpStatus status = HttpStatus.NOT_FOUND;

    StandardException err = new StandardException();

    err.setTimestamp(Instant.now());
    err.setStatus(status.value());
    err.setError("Não encontrado");
    err.setMenssagem(e.getMessage());
    err.setPath(request.getRequestURI());

    return ResponseEntity.status(status).body(err);
   }


    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<StandardException> databaseException(DatabaseException e , HttpServletRequest request){
        HttpStatus status = HttpStatus.BAD_REQUEST;

        StandardException err = new StandardException();

        err.setTimestamp(Instant.now());
        err.setStatus(status.value());
        err.setError("Error de integridade");
        err.setMenssagem(e.getMessage());
        err.setPath(request.getRequestURI());

        return ResponseEntity.status(status).body(err);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ValidationError> constraintViolationException(ConstraintViolationException e, HttpServletRequest request){

        HttpStatus status = HttpStatus.BAD_REQUEST;

        ValidationError err = new ValidationError();

        err.setTimestamp(Instant.now());
        err.setStatus(status.value());
        err.setError("Constraint violation");
        err.setMenssagem(e.getMessage());
        err.setPath(request.getRequestURI());

        for(ConstraintViolation f : e.getConstraintViolations() ) {
            err.addError(f.getPropertyPath().toString(), f.getMessage());
        }

        return ResponseEntity.status(status).body(err);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationError> methodArgumentNotValidException(MethodArgumentNotValidException e, HttpServletRequest request){

        HttpStatus status = HttpStatus.BAD_REQUEST;

        ValidationError err = new ValidationError();

        err.setTimestamp(Instant.now());
        err.setStatus(status.value());
        err.setError("Data Integrity Violation");
        err.setMenssagem(e.getMessage());
        err.setPath(request.getRequestURI());

        for(FieldError f : e.getBindingResult().getFieldErrors() ) {
            err.addError(f.getField(), f.getDefaultMessage());
        }
        return ResponseEntity.status(status).body(err);

    }


 }
