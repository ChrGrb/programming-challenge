package de.bcxp.challenge.reader;

import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RowParserTest {

    private static double parse(String value) {
        return RowParser.getDouble(Map.of("N", value), "N");
    }

    @Test
    void readsPlainNumber() {
        assertEquals(8926000, parse("8926000"));
    }

    @Test
    void readsDecimalPoint() {
        assertEquals(1.5, parse("1.5"));
    }

    @Test
    void rejectsTextAfterNumber() {
        assertThrows(IllegalArgumentException.class, () -> parse("12abc"));
    }
}
