package de.bcxp.challenge.reader;

/**
 * Converts German number formatting ({@code 4.036.355,00}) to the plain form {@link RowParser} expects
 * ({@code 4036355.00}): '.' separates thousands, ',' is the decimal separator.
 */
public final class GermanNumberNormalizer implements ValueNormalizer {

    @Override
    public String normalize(String value) {
        return value.replace(".", "").replace(',', '.');
    }
}
