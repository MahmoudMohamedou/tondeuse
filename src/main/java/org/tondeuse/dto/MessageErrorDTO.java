package org.tondeuse.dto;

import org.springframework.http.HttpStatus;

public record MessageErrorDTO(HttpStatus status, String message) {
}
