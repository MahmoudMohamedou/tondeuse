package org.tondeuse.enums;

public enum Orientation {
    NORD('N'),
    SUD('S'),
    EST('E'),
    OUEST('W');

    private final char value;

    Orientation(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

}
