package org.tondeuse.exception;

import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import jakarta.persistence.EntityNotFoundException;
import org.tondeuse.dto.MessageErrorOutput;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
public class GlobalException {
    private final static Logger logger = LoggerFactory.getLogger(GlobalException.class);

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public MessageErrorOutput<?> handleMissMatchException(MethodArgumentTypeMismatchException ex) {
        logger.error("an error occurred", ex);
        String errorMessage = "Error " + HttpStatus.BAD_REQUEST + ". [Property " +
                ex.getPropertyName() + ", " +
                "value " + ex.getValue() + "] cannot be converted. Required type: " +
                ex.getRequiredType().getSimpleName();
        return new MessageErrorOutput<>(HttpStatus.BAD_REQUEST.value(), errorMessage);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public MessageErrorOutput<?> handleEntityNotFoundException(EntityNotFoundException ex) {
        logger.error("an error occurred", ex);
        return new MessageErrorOutput<>(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ObjectNode handleConstraintViolationException(ConstraintViolationException ex) {
        logger.error("an error occurred", ex);
        Map<String, String> errorMessages = new HashMap<>();
        ex.getConstraintViolations().forEach(constraint -> {
            String fieldName = "";
            for (var node : constraint.getPropertyPath()) {
                fieldName = node.getName();
            }
            errorMessages.put(fieldName, constraint.getMessage());
        });
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode errorNode = mapper.createObjectNode();
        errorNode.set("errors", mapper.convertValue(errorMessages, JsonNode.class));
        errorNode.put("status", HttpStatus.BAD_REQUEST.value());
        return errorNode;
    }

    @ExceptionHandler(Exception.class)
    public MessageErrorOutput<?> handleException(Exception ex) {
        logger.error("an error occurred", ex);
        return new MessageErrorOutput<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error on server side, please check logs for more details.");
    }

}

