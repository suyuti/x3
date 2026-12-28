package tr.com.mkk.ksp.common.csv;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.csv.orm.CSVDailyLimit;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author okayan
 *
 */
public abstract class CsvError {

	protected String errorCode;
	protected String errorDesc;
	protected boolean hasError;
	protected boolean commonError;
	protected String row;

	protected abstract void validate(String[] args) throws KSPException;

	public CsvError() {
		hasError = false;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public boolean hasError() {
		return hasError;
	}

	public boolean isCommonError() {
		return commonError;
	}

	public String getRow() {
		return row;
	}

	public void setRow(String row) {
		this.row = row;
	}

	public boolean isOptional(String pattern) {
		return pattern.indexOf('?') >= 0;
	}

	public boolean isNULL(String string, String regex) {
		return string.matches(regex);
	}

	public String removeIllegalCharacters(String regex) {
		regex = StringUtils.remove(regex, "NULL");
		regex = StringUtils.remove(regex, "|");
		regex = StringUtils.remove(regex, "(");
		regex = StringUtils.remove(regex, ")");
		return regex;
	}
	
	public void resetHasError() {
		hasError = false;
	}
}

// X006 controls the max line number
class MaxRowCountValidation extends CsvError {

	/**
	 * @param args
	 * @throws KSPException
	 */
	public MaxRowCountValidation(String[] args) throws KSPException {
		errorCode = ErrorConstants.X006_errorCode;
		errorDesc = new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc();
		commonError = true;
		validate(args);
	}

	/**
	 * 
	 * @param maxNumber as first arg
	 * @param csvLength as second arg
	 * @return
	 */
	public void validate(String[] args) throws KSPException {
		try {
			int maxRowCount = Integer.parseInt(args[0]);
			int csvLength = Integer.parseInt(args[1]);
			if (csvLength > maxRowCount) {
				errorDesc += "\n" + "Max. emir sayısı : " + maxRowCount
						+ ", Gönderilen emir sayısı : " + csvLength;
				hasError = true;
			}
		}
		catch (NumberFormatException e) {
			ExceptionHandler.throwException(e);
		}
	}
}

class SeqNoValidation extends CsvError {

	/**
	 * @param args arg0 as max sequence number length
	 * @throws KSPException
	 */
	public SeqNoValidation() {
		errorCode = ErrorConstants.M082_errorCode;
		errorDesc = new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc();
		commonError = true;
	}

	/**
	 * @param args arg0 as sequence number
	 * @throws KSPException
	 */
	public void validate(String[] args) throws KSPException {
		try {
			if (!isNumeric(args[0]) ||
					args[0].length() > Integer.parseInt(args[1])) {
				hasError = true;
			}

			if (!isPositive(args[0]))
				hasError = true;

		}
		catch (NumberFormatException nfe) {
			ExceptionHandler.throwException(nfe);
		}
	}

	/**
	 * Gelen parametrenin sayisal deger olup olmadigini kontrol eder.
	 * 
	 * @param str
	 * @return
	 */
	public static boolean isNumeric(String str) {
		try {
			Long.parseLong(str);
			return true;
		}
		catch (NumberFormatException err) {
			return false;
		}
	}

	/**
	 * Gelen parametrenin pozitif değer olup olmadigini kontrol eder.
	 * 
	 * @param str
	 * @return
	 */
	public static boolean isPositive(String str) {
		try {
			if (Long.valueOf(str).compareTo(Long.valueOf("0")) > 0)
				return true;
			else
				return false;
		}
		catch (NumberFormatException err) {
			return false;
		}
	}

}

class DailyLimitValidation extends CsvError {

	public DailyLimitValidation() {
		errorCode = ErrorConstants.X002_errorCode;
		errorDesc = new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc();
		commonError = true;
	}

	public void validate(String[] args) throws KSPException {
		try {

			CSVDailyLimit csvDailyLimit = CsvUtil.getCSVDailyLimit(args[0], args[1]);
			BigDecimal leftRow = csvDailyLimit.getDailyLimit().subtract(csvDailyLimit.getProcessRow());
			if (leftRow.subtract(new BigDecimal(args[3])).compareTo(new BigDecimal("0")) < 0) {
				hasError = true;
				errorDesc += " Günlük " + leftRow.toString() +
						" satır " + args[2] + "kayıt aktarım hakkınız kalmıştır. Kayıt aktarımı için MKK ile bağlantı kurunuz.";
			}
		}
		catch (NumberFormatException nfe) {
			ExceptionHandler.throwException(nfe);
		}
	}
}

class ParamCountValidation extends CsvError {

	public ParamCountValidation() {
		errorCode = ErrorConstants.X002_errorCode;
		errorDesc = new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc();
		commonError = true;
	}

	public void validate(String[] args) throws KSPException {
		try {
			if (Integer.parseInt(args[0]) != Integer.parseInt(args[1])) {
				hasError = true;
				errorDesc += " Tanımlanan parametre sayısı : " + Integer.parseInt(args[1])
						+ ", Gönderilen parametre sayısı : " + Integer.parseInt(args[0]);
			}
		}
		catch (NumberFormatException nfe) {
			ExceptionHandler.throwException(nfe);
		}
	}
}

class SameSeqNoValidation extends CsvError {

	Set seqNoSet = new HashSet();

	public SameSeqNoValidation() {
		errorCode = ErrorConstants.M068_errorCode;
		errorDesc = new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc();
		commonError = true;
	}

	public void validate(String[] args) throws KSPException {
		if (!seqNoSet.add(args[0].toString())) {
			hasError = true;
		}
	}
}

class LegalCharValidation extends CsvError {

	public LegalCharValidation() {
		errorCode = ErrorConstants.CSV6_errorCode;
		errorDesc = new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc();
		commonError = true;
		hasError = true;
	}

	public void validate(String[] args) throws KSPException {
		// no op
	}
}

class RegExpValidation extends CsvError {

	public void validate(String[] args) throws KSPException {
		if (!args[0].matches(args[1])) {
			hasError = true;
		}
	}
}

class FileNameValidation extends CsvError {

	public FileNameValidation() {
		errorCode = ErrorConstants.CSV3_errorCode;
		errorDesc = new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc();
		commonError = true;
		hasError = true;
	}

	public void validate(String[] args) throws KSPException {
	}
}

class FileEmptyValidation extends CsvError {
	public FileEmptyValidation(String[] args) throws KSPException {
		errorCode = ErrorConstants.CSV4_errorCode;
		errorDesc = new ErrorCodeModel().findByErrorCode(errorCode).getErrorDesc();
		commonError = true;
		validate(args);
	}

	public void validate(String[] args) throws KSPException {
		try {
			if (args[0].equals(""))
				hasError = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}

class DateParamValidation extends CsvError {

	public void validate(String[] args) throws KSPException {
		try {
			String pattern = args[1];
			if (isOptional(pattern)) {
				if (null == args[0] || "".equals(args[0])) {
					return;
				}
				else {
					pattern = pattern.substring(0, pattern.length() - 1);
				}
			}
			if (isNULL(args[0], pattern))
				return;
			pattern = removeIllegalCharacters(pattern);
			
			hasError = validateDate(args[0], pattern);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "validate >> Validation error for args [ " + StringUtils.join(args, ",") + " ] Error >> " + e.getMessage());
			hasError = true;
		}
	}

	public static boolean validateDate(String dateStr, String pattern) {
		return !MKKDateTimeUtil.validateDate(dateStr, MKKDateTimeFormat.getMKKDateTimeFormat(pattern));
	}
}