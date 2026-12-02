package de.bcxp.challenge.reader;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Wraps another {@link TableReader} and cleans the values of selected columns before they are returned.
 */
public final class NormalizingTableReader implements TableReader {

    private final TableReader delegate;
    private final Map<String, ValueNormalizer> normalizersByColumn;

    public NormalizingTableReader(TableReader delegate, Map<String, ValueNormalizer> normalizersByColumn) {
        this.delegate = delegate;
        this.normalizersByColumn = Map.copyOf(normalizersByColumn);
    }

    @Override
    public List<Map<String, String>> readRows() throws IOException {
        return delegate.readRows().stream()
                .map(this::normalize)
                .collect(Collectors.toList());
    }

    private Map<String, String> normalize(Map<String, String> row) {
        Map<String, String> normalized = new HashMap<>(row);
        normalizersByColumn.forEach((column, normalizer) -> {
            String value = normalized.get(column);
            if (value != null) {
                normalized.put(column, normalizer.normalize(value));
            }
        });
        return normalized;
    }
}
