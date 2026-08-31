package org.tondeuse.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.tondeuse.enums.Orientation;

import java.util.Objects;

@Converter(autoApply = true) // autoApply = true means JPA will use this automatically everywhere it sees Status
public class OrientationConverter implements AttributeConverter<Orientation, String> {

    @Override
    public String  convertToDatabaseColumn(Orientation orientation) {
        if (orientation == null) throw new OrientationEstNull("L'orientation ne peut pas être null");
        return orientation.name();
    }

    @Override
    public Orientation convertToEntityAttribute(String orientation) {
        if (Objects.isNull(orientation)) throw new OrientationEstNull("L'orientation ne peut pas être null");
        return Orientation.fromValue(orientation.charAt(0));
    }
}
