package de.bcxp.challenge.countries;

import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CountryTest {

    @Test
    void mapsRow() {
        Country country = Country.fromRow(Map.of("Name", "Malta", "Population", "516100", "Area (km²)", "316"));

        assertEquals("Malta", country.getName());
        assertEquals(516100, country.getPopulation());
        assertEquals(316, country.getArea());
        assertEquals(516100.0 / 316, country.getPopulationDensity());
    }

    @Test
    void rejectsInvalidNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> Country.fromRow(Map.of("Name", "X", "Population", "12abc", "Area (km²)", "1")));
    }

    @Test
    void rejectsMissingColumn() {
        assertThrows(IllegalArgumentException.class,
                () -> Country.fromRow(Map.of("Name", "X", "Population", "1")));
    }

    @Test
    void rejectsZeroArea() {
        assertThrows(IllegalArgumentException.class,
                () -> Country.fromRow(Map.of("Name", "X", "Population", "1", "Area (km²)", "0")));
    }
}
