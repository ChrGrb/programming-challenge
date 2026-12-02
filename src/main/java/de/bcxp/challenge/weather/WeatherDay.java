package de.bcxp.challenge.weather;

import static de.bcxp.challenge.reader.RowParser.getInt;

import java.util.Map;

/**
 * This class represents one item from the {@code weather.csv} file with all
 * parameters that are required for the weather challenge
 */
public final class WeatherDay {

    private static final String DAY_COLUMN = "Day";
    private static final String MAX_TEMP_COLUMN = "MxT";
    private static final String MIN_TEMP_COLUMN = "MnT";

    private final int day;
    private final int maxTemp;
    private final int minTemp;

    public WeatherDay(int day, int maxTemp, int minTemp) {
        this.day = day;
        this.maxTemp = maxTemp;
        this.minTemp = minTemp;
    }

    /**
     * Maps one row (column name to raw value) to a {@code WeatherDay}.
     *
     * @throws IllegalArgumentException if a column is missing or not an integer
     */
    public static WeatherDay fromRow(Map<String, String> row) {
        return new WeatherDay(
                getInt(row, DAY_COLUMN),
                getInt(row, MAX_TEMP_COLUMN),
                getInt(row, MIN_TEMP_COLUMN));
    }

    public int getDay() {
        return day;
    }

    public int getMaxTemp() {
        return maxTemp;
    }

    public int getMinTemp() {
        return minTemp;
    }

    // Gets the difference between min and max temperature for the given day
    public int getTemperatureSpread() {
        return maxTemp - minTemp;
    }

    @Override
    public String toString() {
        return "WeatherDay{day=" + day + ", maxTemp=" + maxTemp + ", minTemp=" + minTemp + '}';
    }
}
