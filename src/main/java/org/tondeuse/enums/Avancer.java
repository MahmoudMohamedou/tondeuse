package org.tondeuse.enums;

public enum Avancer {
    AVANCER_VERS_EST("EA"),
    AVANCER_VERS_OUEST("WA"),
    AVANCER_VERS_NORD("NA"),
    AVANCER_VERS_SUD("SA");
    private final String value;

    Avancer(String value) {
        this.value = value;
    }

    public static Avancer fromValue(String value) {
        for (Avancer avancer : Avancer.values()) {
            if (avancer.value.equals(value)) {
                return avancer;
            }
        }

        throw new IllegalArgumentException("Invalid value");
    }
}
