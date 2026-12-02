package de.bcxp.challenge.reader;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GermanNumberNormalizerTest {

    private final GermanNumberNormalizer normalizer = new GermanNumberNormalizer();

    @Test
    void convertsThousandsPointAndDecimalComma() {
        assertEquals("1234.5", normalizer.normalize("1.234,5"));
        assertEquals("4036355.00", normalizer.normalize("4.036.355,00"));
    }

    @Test
    void convertsDecimalComma() {
        assertEquals("0.922", normalizer.normalize("0,922"));
    }

    @Test
    void keepsPlainNumber() {
        assertEquals("8926000", normalizer.normalize("8926000"));
    }
}
