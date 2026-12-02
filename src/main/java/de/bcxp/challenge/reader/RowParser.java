package de.bcxp.challenge.reader;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Reads typed values from a row returned by a {@link TableReader}.
 * Every method throws {@link IllegalArgumentException} if the column is missing or the value is invalid.
 */
public final class RowParser {

    private RowParser() {
    }

    public static String getString(Map<String, String> row, String column) {
        String value = row.get(column);
        if (value == null) {
            throw new IllegalArgumentException("Missing column " + column + " in row " + row);
        }
        return value.trim();
    }

    public static int getInt(Map<String, String> row, String column) {
        String value = getString(row, column);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw invalid(row, column, value, e);
        }
    }

    /**
     * Expects a plain number with '.' as decimal separator, e.g. {@code 1234.5}.
     * Clean other formats with a {@link ValueNormalizer} first.
     */
    public static double getDouble(Map<String, String> row, String column) {
        String value = getString(row, column);
        try {
            return new BigDecimal(value).doubleValue();
        } catch (NumberFormatException e) {
            throw invalid(row, column, value, e);
        }
    }

    private static IllegalArgumentException invalid(Map<String, String> row, String column, String value, Exception cause) {
        return new IllegalArgumentException("Invalid " + column + " value '" + value + "' in row " + row, cause);
    }
}
