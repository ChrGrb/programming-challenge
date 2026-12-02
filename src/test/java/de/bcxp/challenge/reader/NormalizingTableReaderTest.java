package de.bcxp.challenge.reader;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NormalizingTableReaderTest {

    @Test
    void normalizesOnlyConfiguredColumns() throws IOException {
        TableReader delegate = () -> List.of(Map.of("Population", "4.036.355,00", "HDI", "0.851"));

        List<Map<String, String>> rows = new NormalizingTableReader(delegate,
                Map.of("Population", new GermanNumberNormalizer())).readRows();

        assertEquals(List.of(Map.of("Population", "4036355.00", "HDI", "0.851")), rows);
    }
}
