package de.bcxp.challenge.reader;

/**
 * Cleans a raw value after it was read and before it is converted, e.g. to unify number formats.
 */
@FunctionalInterface
public interface ValueNormalizer {

    String normalize(String value);
}
