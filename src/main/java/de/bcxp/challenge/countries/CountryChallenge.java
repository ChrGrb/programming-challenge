package de.bcxp.challenge.countries;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import de.bcxp.challenge.reader.TableReader;

/**
 * Class that represents the countries challenge problem and includes a
 * function to solve it
 */
public final class CountryChallenge {

    private final TableReader reader;

    public CountryChallenge(TableReader reader) {
        this.reader = reader;
    }

    /**
     * @throws IOException              if the country data cannot be read
     * @throws IllegalArgumentException if a row is invalid
     * @throws IllegalStateException    if there are no data rows
     */
    public String findCountryWithHighestPopulationDensity() throws IOException {
        List<Country> countries = reader.readRows().stream()
                .map(Country::fromRow)
                .collect(Collectors.toList());

        return countries.stream()
                .max(Comparator.comparingDouble(Country::getPopulationDensity))
                .orElseThrow(() -> new IllegalStateException("No country data"))
                .getName();
    }
}
