package tr.com.mkk.ksp.rightusing;

import java.util.HashSet;

import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.PreCsvValidator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;

public class HK64CsvValidator extends PreCsvValidator {
	public void validateCSV(SP csvSP) throws KSPException {
		/** Gelen CSV parse ediliyor */
		String csvString = csvSP.getAsString(RightUsingConstants.MESSAGE_CSV) + csvSP.getAsString("CSV_ERROR_ROWS");
		CsvReader csv = CsvReader.parse(csvString);
		/**
		 * İşlem tipi dosya bazında tek olmalıdır kontrolu için, sütundan ilk
		 * gelen data hashset'e atılıyor.
		 */
		HashSet<String> hs = new HashSet<String>();
		try {
			if (csv.readRecord()) {
				hs.add(csv.get(1));
			}
			while (csv.readRecord()) {
				if (hs.add(csv.get(1))) {
					throw new KSPException(ErrorConstants.HK105_errorCode, "İşlem tipi dosya bazında tek olmalıdır.");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
	}
}
