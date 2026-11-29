package de.bcxp.challenge.weather;

import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WeatherDayTest {

    @Test
    void mapsRow() {
        WeatherDay day = WeatherDay.fromRow(Map.of("Day", "1", "MxT", "88", "MnT", "59", "AvT", "74"));

        assertEquals(1, day.getDay());
        assertEquals(88, day.getMaxTemp());
        assertEquals(59, day.getMinTemp());
        assertEquals(29, day.getTemperatureSpread());
    }

    @Test
    void rejectsMissingColumn() {
        assertThrows(IllegalArgumentException.class, () -> WeatherDay.fromRow(Map.of("Day", "1", "MxT", "88")));
    }
}
