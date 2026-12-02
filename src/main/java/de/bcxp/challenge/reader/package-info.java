/**
 * Format-independent access to tabular data.
 * {@link de.bcxp.challenge.reader.TableReader} returns rows as column-to-value maps,
 * {@link de.bcxp.challenge.reader.CsvReader} reads them from CSV files,
 * {@link de.bcxp.challenge.reader.NormalizingTableReader} cleans values before conversion and
 * {@link de.bcxp.challenge.reader.RowParser} converts them to typed values.
 */
package de.bcxp.challenge.reader;
