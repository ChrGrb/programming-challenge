package de.bcxp.challenge.reader;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CsvReaderTest {

    @Test
    void readsRowsByColumnName() throws IOException {
        List<Map<String, String>> rows = new CsvReader("/de/bcxp/challenge/weather.csv", ',').readRows();

        assertEquals(30, rows.size());
        assertEquals("1", rows.get(0).get("Day"));
        assertEquals("88", rows.get(0).get("MxT"));
    }

    @Test
    void missingResourceThrows() {
        assertThrows(IOException.class, () -> new CsvReader("/does-not-exist.csv", ',').readRows());
    }
}
