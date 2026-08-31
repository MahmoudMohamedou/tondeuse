package org.tondeuse.dto;

public record MessageErrorDTO<T>(int status, T message) {
}
