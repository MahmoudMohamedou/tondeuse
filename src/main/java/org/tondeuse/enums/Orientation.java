package org.tondeuse.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Orientation {
    NORD('N'),
    SUD('S'),
    EST('E'),
    OUEST('W');

    private final char value;

    Orientation(char value) {
        this.value = value;
    }

    @JsonValue
    public char getValue() {
        return value;
    }

    @JsonCreator
    public static Orientation fromValue(char v) {
        System.out.printf("Desarialisation Process: %c\n", v);
        for (Orientation orientation : Orientation.values()) {
            if (orientation.getValue() == v) {
                return orientation;
            }
        }
        throw new IllegalArgumentException("No enum const Orientation for value " + v);
    }

}
