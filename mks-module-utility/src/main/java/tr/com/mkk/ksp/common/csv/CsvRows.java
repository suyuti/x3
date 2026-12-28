package tr.com.mkk.ksp.common.csv;

import java.math.BigDecimal;

public class CsvRows {

	private BigDecimal rowCount;
	private StringBuilder csvRowsBuffer;

	public CsvRows() {
		rowCount = BigDecimal.ZERO;
		csvRowsBuffer = new StringBuilder();
	}

	public void addCsvRow(String csvRow) {
		csvRowsBuffer.append(csvRow);
		rowCount = rowCount.add(BigDecimal.ONE);
	}

	public String getCsvRowsAsString() {
		return csvRowsBuffer.toString();
	}

	public BigDecimal getRowCount() {
		return rowCount;
	}
}