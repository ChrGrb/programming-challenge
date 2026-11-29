package de.bcxp.challenge.weather;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WeatherChallengeTest {

    @Test
    void readsDaysFromReader() throws IOException {
        WeatherChallenge challenge = new WeatherChallenge(() -> List.of(
                Map.of("Day", "1", "MxT", "90", "MnT", "50"),
                Map.of("Day", "2", "MxT", "70", "MnT", "65")));

        assertEquals(2, challenge.findDayWithSmallestTemperatureSpread());
    }
}
