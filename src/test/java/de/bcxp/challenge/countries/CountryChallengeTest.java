package de.bcxp.challenge.countries;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import de.bcxp.challenge.reader.CsvReader;
import de.bcxp.challenge.reader.GermanNumberNormalizer;
import de.bcxp.challenge.reader.NormalizingTableReader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CountryChallengeTest {

    @Test
    void findsCountryWithHighestPopulationDensity() throws IOException {
        CountryChallenge challenge = new CountryChallenge(() -> List.of(
                Map.of("Name", "Austria", "Population", "8926000", "Area (km²)", "83855"),
                Map.of("Name", "Malta", "Population", "516100", "Area (km²)", "316"),
                Map.of("Name", "Belgium", "Population", "11566041", "Area (km²)", "30528")));

        assertEquals("Malta", challenge.findCountryWithHighestPopulationDensity());
    }

    @Test
    void solvesRealFileWithGermanFormattedNumbers() throws IOException {
        GermanNumberNormalizer german = new GermanNumberNormalizer();
        CountryChallenge challenge = new CountryChallenge(new NormalizingTableReader(
                new CsvReader("/de/bcxp/challenge/countries.csv", ';'),
                Map.of(Country.POPULATION_COLUMN, german, Country.AREA_COLUMN, german)));

        assertEquals("Malta", challenge.findCountryWithHighestPopulationDensity());
    }

    @Test
    void noCountriesThrow() {
        assertThrows(IllegalStateException.class,
                () -> new CountryChallenge(List::of).findCountryWithHighestPopulationDensity());
    }
}
