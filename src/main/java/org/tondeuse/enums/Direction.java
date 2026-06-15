package org.tondeuse.enums;

public enum Direction {
    AXE_X('X'),
    AXE_Y('Y');
    private final char value;

    Direction(char value) {
        this.value = value;
    }
}
