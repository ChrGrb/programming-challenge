package de.bcxp.challenge.reader;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

/**
 * Reads a CSV file with a header row from the classpath
 * 
 * Uses Apacke Commons CSV pacakge to avoid implementation overhead
 * and practically duplicate code
 */
public final class CsvReader implements TableReader {

    private final String resource;
    private final CSVFormat format;

    /**
     * @param resource  absolute classpath location, e.g.
     *                  {@code /de/bcxp/challenge/weather.csv}
     * @param delimiter column separator, e.g. {@code ','} or {@code ';'}
     */
    public CsvReader(String resource, char delimiter) {
        this.resource = resource;
        this.format = CSVFormat.DEFAULT.builder()
                .setDelimiter(delimiter)
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();
    }

    /**
     * @throws IOException if the resource is missing or cannot be read
     */
    public List<Map<String, String>> readRows() throws IOException {
        try (InputStream in = CsvReader.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IOException(resource + " not found on classpath");
            }
            List<Map<String, String>> rows = new ArrayList<>();
            for (CSVRecord record : format.parse(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                rows.add(record.toMap());
            }
            return rows;
        }
    }
}
