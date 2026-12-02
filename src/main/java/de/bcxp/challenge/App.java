package de.bcxp.challenge;

import java.io.IOException;
import java.util.Map;

import de.bcxp.challenge.countries.Country;
import de.bcxp.challenge.countries.CountryChallenge;
import de.bcxp.challenge.reader.CsvReader;
import de.bcxp.challenge.reader.GermanNumberNormalizer;
import de.bcxp.challenge.reader.NormalizingTableReader;
import de.bcxp.challenge.reader.TableReader;
import de.bcxp.challenge.weather.WeatherChallenge;

/**
 * The entry class for your solution. This class is only aimed as starting point
 * and not intended as baseline for your software
 * design. Read: create your own classes and packages as appropriate.
 */
public final class App {

    private static final String WEATHER_FILE = "/de/bcxp/challenge/weather.csv";
    private static final String COUNTRIES_FILE = "/de/bcxp/challenge/countries.csv";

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

        try {
            String countryWithHighestPopulationDensity = new CountryChallenge(countriesReader())
                    .findCountryWithHighestPopulationDensity();
            System.out.printf("Country with highest population density: %s%n", countryWithHighestPopulationDensity);
        } catch (IOException | IllegalArgumentException | IllegalStateException e) {
            System.err.println("Countries Challenge failed: " + e.getMessage());
            System.exit(1);
        }
    }

    // countries.csv mixes plain and German-formatted numbers (e.g. "4.036.355,00")
    private static TableReader countriesReader() {
        GermanNumberNormalizer german = new GermanNumberNormalizer();
        return new NormalizingTableReader(new CsvReader(COUNTRIES_FILE, ';'),
                Map.of(Country.POPULATION_COLUMN, german, Country.AREA_COLUMN, german));
    }
}
