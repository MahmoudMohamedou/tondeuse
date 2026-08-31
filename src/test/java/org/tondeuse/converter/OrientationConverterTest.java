package org.tondeuse.converter;

import org.junit.jupiter.api.Test;
import org.tondeuse.enums.Orientation;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class OrientationConverterTest {

    private OrientationConverter orientationConverter = new OrientationConverter();

    @Test
    void convert_to_database_column_doit_echoue_si_orientation_est_null() {
        assertThrows(OrientationEstNull.class, () -> {
            orientationConverter.convertToDatabaseColumn(null);
        });
    }

    @Test
    void convert_to_database_column_doit_reussir() {
        assertThat(orientationConverter.convertToDatabaseColumn(Orientation.NORD)).isEqualTo("NORD");
    }

    @Test
    void convert_to_database_attribute_doit_echoue_si_orientation_est_null() {
        assertThrows(OrientationEstNull.class, () -> {
            orientationConverter.convertToEntityAttribute(null);
        });
    }

    @Test
    void convert_to_database_attribute_doit_reussir() {
        assertThat(orientationConverter.convertToEntityAttribute(Orientation.NORD.name())).isEqualTo(Orientation.NORD);
    }
}