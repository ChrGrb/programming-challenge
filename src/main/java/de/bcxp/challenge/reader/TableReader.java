package de.bcxp.challenge.reader;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Source of tabular data, independent of its format (CSV, JSON, web service, ...).
 * Each row maps a column name to its raw value.
 */
public interface TableReader {

    /**
     * @throws IOException if the source cannot be read
     */
    List<Map<String, String>> readRows() throws IOException;
}
