package com.infy.utility;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.infy.exception.MovieException;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.log4j.Log4j2;

@RestControllerAdvice
@Log4j2
public class ExceptionControllerAdvice {

    @Autowired
    private Environment environment;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorMessage> handleValidationExceptions(MethodArgumentNotValidException ex) {
        log.error(ex.getMessage(), ex);
        ErrorMessage error = new ErrorMessage();
        error.setErrCode(HttpStatus.BAD_REQUEST.value());
        error.setErrMessage(
                ex.getBindingResult().getAllErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage)// lambda
                        // equivalent
                        // ->
                        // x->x.getDefaultMessage()
                        .collect(Collectors.joining(", ")));
        error.setTimeStamp(LocalDateTime.now().toString());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // Handler that handles the exception raised because of invalid data that is
    // received as
    // URI parameter (path variables, request parameters)
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorMessage> handleConstraintValidationExceptions(ConstraintViolationException ex) {
        log.error(ex.getMessage(), ex);
        ErrorMessage error = new ErrorMessage();
        error.setErrCode(HttpStatus.BAD_REQUEST.value());
        error.setErrMessage(ex.getConstraintViolations().stream().map(ConstraintViolation::getMessage)// lambda
                // equivalent ->
                // x->x.getMessage()
                .collect(Collectors.joining(", ")));
        error.setTimeStamp(LocalDateTime.now().toString());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MovieException.class)
    public ResponseEntity<ErrorMessage> handleExceptions(MovieException exception) {
        log.error(exception.getMessage(), exception);
        ErrorMessage error = new ErrorMessage();
        error.setErrCode(HttpStatus.BAD_REQUEST.value());
        error.setErrMessage(environment.getProperty(exception.getMessage()));
        error.setTimeStamp(LocalDateTime.now().toString());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMessage> handleExceptions(Exception exception) {
        log.error(exception.getMessage(), exception);
        ErrorMessage error = new ErrorMessage();
        error.setErrCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.setErrMessage("Something went Wrong!!!!!!!" + exception.getMessage());
        error.setTimeStamp(LocalDateTime.now().toString());
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
