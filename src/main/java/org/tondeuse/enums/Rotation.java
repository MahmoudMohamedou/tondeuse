package org.tondeuse.enums;

public enum Rotation {
    A_DROITE('D'),
    A_GAUCHE('G');

    private final char value;

    Rotation(char value) {
        this.value = value;
    }

    public static Rotation fromValue(char value) {
        for (Rotation rotation : Rotation.values()) {
            if (rotation.value == value) {
                return rotation;
            }
        }
        throw new IllegalArgumentException("Invalid value");
    }
}
