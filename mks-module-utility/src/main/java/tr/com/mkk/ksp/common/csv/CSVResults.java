/*
 * Created on Feb 23, 2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.common.csv;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author kgungor
 *
 *         Holds the result of CSVValidators row by row or field by field.
 * 
 */
public class CSVResults {

	/**
	 * These lists hold the ErrorResult type of instance
	 */
	private List lstCommonErrorResults = new ArrayList();
	private List lstRegExpErrorResults = new ArrayList();

	private CsvRows successRows;
	private CsvRows headerRows;
	private CsvRows errorRows;

	/*
	 * public void addResult( int rowNumber, String fieldName, String errorCode,
	 * boolean hasError, boolean commonError){ ErrorResult errorResult = new
	 * ErrorResult(rowNumber,fieldName,errorCode,hasError,commonError);
	 * addResult(errorResult ); }
	 */

	public void addErrorResult(CsvError csvError) {
		if (csvError.isCommonError())
			lstCommonErrorResults.add(csvError);
		else
			lstRegExpErrorResults.add(csvError);
	}

	public void setSuccessRows(CsvRows successRows) {
		this.successRows = successRows;
	}

	public void setHeaderRows(CsvRows headerRows) {
		this.headerRows = headerRows;
	}

	public void setErrorRows(CsvRows errorRows) {
		this.errorRows = errorRows;
	}

	public boolean hasCommonError() {
		if ((lstCommonErrorResults.size() > 0))
			return true;
		return false;
	}

	public boolean hasRegExpError() {
		if ((lstRegExpErrorResults.size() > 0))
			return true;
		return false;
	}

	public boolean hasError() {
		return hasCommonError() || hasRegExpError();
	}

	public void addRegExpResults(CSVResults csvResult) {
		lstRegExpErrorResults.addAll(csvResult.lstRegExpErrorResults);
	}// addRegExpResults

	public List getErrorResults() {
		List lstResults = new ArrayList();
		lstResults.addAll(lstCommonErrorResults);
		lstResults.addAll(lstRegExpErrorResults);
		return lstResults;
	}

	public List getCommonResults() {
		return lstCommonErrorResults;
	}

	public List getRegExpResults() {
		return lstRegExpErrorResults;
	}

	public String getSucessesRowsAsString() {
		return successRows.getCsvRowsAsString();
	}

	public String getHeaderRowsAsString() {
		return headerRows.getCsvRowsAsString();
	}

	public String getErrorRowsAsString() {
		return errorRows.getCsvRowsAsString();
	}

	public BigDecimal getSuccessRowsCount() {
		return successRows.getRowCount();
	}

	public BigDecimal getErrorRowsCount() {
		return errorRows.getRowCount();
	}

}// class CSVResults
