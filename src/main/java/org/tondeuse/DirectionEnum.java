package org.tondeuse;

public enum DirectionEnum {
    AXE_X('X'),
    AXE_Y('Y');
    private final char value;

    DirectionEnum(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }
}
