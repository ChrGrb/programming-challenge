package de.bcxp.challenge.weather;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import de.bcxp.challenge.reader.TableReader;

/**
 * Class that represents the weather challenge problem and includes a
 * function to solve it
 */
public final class WeatherChallenge {

    private final TableReader reader;

    public WeatherChallenge(TableReader reader) {
        this.reader = reader;
    }

    /**
     * @throws IOException              if the weather data cannot be read
     * @throws IllegalArgumentException if a row is invalid
     * @throws IllegalStateException    if there are no data rows
     */
    public int findDayWithSmallestTemperatureSpread() throws IOException {
        List<WeatherDay> days = reader.readRows().stream()
                .map(WeatherDay::fromRow)
                .collect(Collectors.toList());

        return days.stream()
                .min(Comparator.comparingInt(WeatherDay::getTemperatureSpread))
                .orElseThrow(() -> new IllegalStateException("No weather data"))
                .getDay();
    }
}
