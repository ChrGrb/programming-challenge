package de.bcxp.challenge.countries;

import static de.bcxp.challenge.reader.RowParser.getDouble;
import static de.bcxp.challenge.reader.RowParser.getString;

import java.util.Map;

/**
 * This class represents one item from the {@code countries.csv} file with all
 * parameters that are required for the countries challenge
 */
public final class Country {

    private static final String NAME_COLUMN = "Name";
    public static final String POPULATION_COLUMN = "Population";
    public static final String AREA_COLUMN = "Area (km²)";

    private final String name;
    private final double population;
    private final double area;

    public Country(String name, double population, double area) {
        if (area <= 0) {
            throw new IllegalArgumentException("Area of " + name + " must be positive but was " + area);
        }
        this.name = name;
        this.population = population;
        this.area = area;
    }

    /**
     * Maps one row (column name to raw value) to a {@code Country}.
     *
     * @throws IllegalArgumentException if a column is missing, not a number or the area is not positive
     */
    public static Country fromRow(Map<String, String> row) {
        return new Country(
                getString(row, NAME_COLUMN),
                getDouble(row, POPULATION_COLUMN),
                getDouble(row, AREA_COLUMN));
    }

    public String getName() {
        return name;
    }

    public double getPopulation() {
        return population;
    }

    public double getArea() {
        return area;
    }

    // Gets the number of people per square kilometre
    public double getPopulationDensity() {
        return population / area;
    }

    @Override
    public String toString() {
        return "Country{name=" + name + ", population=" + population + ", area=" + area + '}';
    }
}
