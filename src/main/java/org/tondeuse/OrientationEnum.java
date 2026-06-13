package org.tondeuse;

public enum OrientationEnum {
    NORD('N'),
    SUD('S'),
    EST('E'),
    OUEST('W');

    private final char value;

    OrientationEnum(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

}
