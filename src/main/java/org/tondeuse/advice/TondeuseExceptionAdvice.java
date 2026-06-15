package org.tondeuse.advice;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import jakarta.persistence.EntityNotFoundException;
import org.tondeuse.dto.MessageErrorDTO;

import java.util.stream.Collectors;


@RestControllerAdvice
public class TondeuseExceptionAdvice {
    private final static Logger logger = LoggerFactory.getLogger(TondeuseExceptionAdvice.class);

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public MessageErrorDTO handleMissMatchException(MethodArgumentTypeMismatchException ex) {
        logger.error("an error occurred", ex);
        String errorMessage = "Error " + HttpStatus.BAD_REQUEST + ". [Property " +
                ex.getPropertyName() + ", " +
                "value " + ex.getValue() + "] cannot be converted. Required type: " +
                ex.getRequiredType().getSimpleName();
        return new MessageErrorDTO(HttpStatus.BAD_REQUEST, errorMessage);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public MessageErrorDTO handleEntityNotFoundException(EntityNotFoundException ex) {
        logger.error("an error occurred", ex);
        return new MessageErrorDTO(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public  MessageErrorDTO handleConstraintViolationException(ConstraintViolationException ex) {
        logger.error("an error occurred", ex);
        String messages = ex.getConstraintViolations().stream().map(ConstraintViolation::getMessage).collect(Collectors.joining(","));
        return new MessageErrorDTO(HttpStatus.BAD_REQUEST, messages);
    }

    @ExceptionHandler(Exception.class)
    public MessageErrorDTO handleException(Exception ex) {
        logger.error("an error occurred", ex);
        return new MessageErrorDTO(HttpStatus.INTERNAL_SERVER_ERROR, "Error on server side, please check logs for more details.");
    }

}

