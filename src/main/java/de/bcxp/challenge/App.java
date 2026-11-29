package de.bcxp.challenge;

import java.io.IOException;

import de.bcxp.challenge.reader.CsvReader;
import de.bcxp.challenge.weather.WeatherChallenge;

/**
 * The entry class for your solution. This class is only aimed as starting point
 * and not intended as baseline for your software
 * design. Read: create your own classes and packages as appropriate.
 */
public final class App {

    private static final String WEATHER_FILE = "/de/bcxp/challenge/weather.csv";

    /**
     * This is the main entry method of your program.
     * 
     * @param args The CLI arguments passed
     */
    public static void main(String... args) {
        try {
            int dayWithSmallestTempSpread = new WeatherChallenge(new CsvReader(WEATHER_FILE, ','))
                    .findDayWithSmallestTemperatureSpread();
            System.out.printf("Day with smallest temperature spread: %s%n", dayWithSmallestTempSpread);
        } catch (IOException | IllegalArgumentException | IllegalStateException e) {
            System.err.println("Weather Challenge failed: " + e.getMessage());
            System.exit(1);
        }

        String countryWithHighestPopulationDensity = "Some country"; // Your population density analysis function call …
        System.out.printf("Country with highest population density: %s%n", countryWithHighestPopulationDensity);
    }
}
