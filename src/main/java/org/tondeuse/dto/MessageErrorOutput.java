package org.tondeuse.dto;

public record MessageErrorOutput<T>(int status, T message) {
}
