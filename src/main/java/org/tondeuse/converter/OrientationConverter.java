package org.tondeuse.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.tondeuse.enums.Orientation;

@Converter(autoApply = true) // autoApply = true means JPA will use this automatically everywhere it sees Status
public class OrientationConverter implements AttributeConverter<Orientation, Character> {

    @Override
    public Character  convertToDatabaseColumn(Orientation orientation) {
        if (orientation == null) return null;
        return orientation.getValue();
    }

    @Override
    public Orientation convertToEntityAttribute(Character character) {
        if (character == null) return null;
        return Orientation.fromValue(character);
    }
}
