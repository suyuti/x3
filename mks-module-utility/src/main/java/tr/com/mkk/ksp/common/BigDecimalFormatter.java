package tr.com.mkk.ksp.common;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

import org.apache.commons.lang3.StringUtils;

/**
 * Sample code that shows how to format a BigDecimal for presentation. There
 * will be no precision lost. Locale decimal separator is supported.
 * 
 * BigDecimal uses '.' as decimal separator without affected by locale.
 * 
 * @author vdogan
 */
public class BigDecimalFormatter {

	public static final Locale TR_LOCALE = new Locale("tr", "TR");
	public static final Locale US_LOCALE = new Locale("en", "US");

	private static BigDecimalFormatter instance = new BigDecimalFormatter();

	public static synchronized BigDecimalFormatter getInstance() {
		if (null == instance)
			instance = new BigDecimalFormatter();
		return instance;
	}

	/**
	 * Decimal separator of the current platform. It may vary according to the
	 * locale settings.
	 */
	public static final char DEFAULT_DECIMAL_SEPARATOR = getDecimalSeparator(Locale.getDefault());

	/**
	 * Grouping separator of the current platform. It may vary according to the
	 * locale settings.
	 */
	public static final char DEFAULT_GROUPING_SEPARATOR = getGroupingSeparator(Locale.getDefault());

	protected static char getDecimalSeparator(Locale locale) {
		DecimalFormat df = (DecimalFormat) DecimalFormat.getInstance(locale);
		return df.getDecimalFormatSymbols().getDecimalSeparator();
	}

	protected static char getGroupingSeparator(Locale locale) {
		DecimalFormat df = (DecimalFormat) DecimalFormat.getInstance(locale);
		return df.getDecimalFormatSymbols().getGroupingSeparator();
	}

	protected String getDigitGrouppedValue(String value) {
		String absolute = "";
		String mantisWithDecimalSeparator = "";
		boolean negative = false;
		String returnValue = "";
		int idx = 0;
		if (value.startsWith("-")) {
			negative = true;
			value = value.substring(1);
		}
		idx = value.indexOf(DEFAULT_DECIMAL_SEPARATOR);
		if (-1 == idx) { // decimalSeparator has not been found. There is no
							// mantis
			absolute = value;
		}
		else {
			absolute = value.substring(0, idx);
			mantisWithDecimalSeparator = value.substring(idx);
		}

		int length = absolute.length();
		int firstPoint = length % 3;
		int lastPoint = length - 3;
		StringBuilder sb = new StringBuilder(length * 2);
		sb.append(value.substring(0, firstPoint));
		for (int i = firstPoint; i <= lastPoint; i = i + 3) {
			if (i != 0)
				sb.append(DEFAULT_GROUPING_SEPARATOR);
			sb.append(value.substring(i, i + 3));
		}
		sb.append(mantisWithDecimalSeparator);

		if (negative)
			returnValue = "-" + sb.toString();
		else
			returnValue = sb.toString();

		return returnValue;
	}

	protected String getDigitGrouppedValue(String value, Locale locale) {
		char localeDecimalSeparator = getDecimalSeparator(locale);
		char localeGroupingSeparator = getGroupingSeparator(locale);
		String absolute = "";
		String mantisWithDecimalSeparator = "";
		boolean negative = false;
		String returnValue = "";
		int idx = 0;
		if (value.startsWith("-")) {
			negative = true;
			value = value.substring(1);
		}

		idx = value.indexOf(localeDecimalSeparator);
		if (-1 == idx) { // decimal separator has not been found. There is no
							// mantis
			absolute = value;
		}
		else {
			absolute = value.substring(0, idx);
			mantisWithDecimalSeparator = value.substring(idx);
		}

		int length = absolute.length();
		int firstPoint = length % 3;
		int lastPoint = length - 3;
		StringBuilder sb = new StringBuilder(length * 2);
		sb.append(value.substring(0, firstPoint));
		for (int i = firstPoint; i <= lastPoint; i = i + 3) {
			if (i != 0)
				sb.append(localeGroupingSeparator);
			sb.append(value.substring(i, i + 3));
		}
		sb.append(mantisWithDecimalSeparator);
		if (negative)
			returnValue = "-" + sb.toString();
		else
			returnValue = sb.toString();

		return returnValue;
	}

	public String getTRFormattedValue(BigDecimal value, int decimalCount) {
		if (null == value)
			return "";
		return getFormattedValue(value, decimalCount, TR_LOCALE);
	}

	public String getTRFormattedValue(String value, int decimalCount) {
		if (null == value || "".equals(value.trim()))
			return "";
		return getFormattedValue(value, decimalCount, TR_LOCALE);
	}

	public BigDecimal deformatTRFormattedValue(String value) {
		if (null == value)
			return new BigDecimal(0);
		value = value.replaceAll("[" + getGroupingSeparator(TR_LOCALE) + "]", "");
		char localeDecimalSeparator = getDecimalSeparator(TR_LOCALE);
		value = value.replace(localeDecimalSeparator, '.');
		return new BigDecimal(value);
	}

	public String getFormattedValue(BigDecimal value, int decimalCount) {
		String roundedValue = value.setScale(decimalCount, BigDecimal.ROUND_DOWN)
				.toString();
		roundedValue = roundedValue.replace('.', DEFAULT_DECIMAL_SEPARATOR);
		return getDigitGrouppedValue(roundedValue);
	}

	public String getFormattedValue(String value, int decimalCount) {
		BigDecimal bdValue = new BigDecimal(value);
		return getFormattedValue(bdValue, decimalCount);
	}

	public String getFormattedValue(BigDecimal value, int decimalCount,
			Locale locale) {
		String roundedValue = value.setScale(decimalCount, BigDecimal.ROUND_DOWN)
				.toString();
		char localeDecimalSeparator = getDecimalSeparator(locale);
		roundedValue = roundedValue.replace('.', localeDecimalSeparator);
		return getDigitGrouppedValue(roundedValue, locale);
	}

	public String getFormattedValue(String value, int decimalCount,
			Locale locale) {
		BigDecimal bdValue = new BigDecimal(value);
		return getFormattedValue(bdValue, decimalCount, locale);
	}

	public static String getBigDecimalCompatibleString(String value, Locale locale) {
		char localeDecimalSeparator = getDecimalSeparator(locale);
		char localeGroupingSeparator = getGroupingSeparator(locale);
		value = value.replaceAll("[" + localeGroupingSeparator + "]", "");
		value = value.replace(localeDecimalSeparator, '.');
		return value;
	}

	public static String getBigDecimalCompatibleStringFromTRLocale(String value) {
		return getBigDecimalCompatibleString(value, TR_LOCALE);
	}

	public String getBigDecimalCompatibleStringFromUSLocale(String value) {
		return getBigDecimalCompatibleString(value, US_LOCALE);
	}

	public static String getLocalUnFormattedNumber(String number, Locale locale, Locale destLocale, int scale) throws ParseException {
		if (StringUtils.isBlank(number))
			return "0";
		DecimalFormat df = (DecimalFormat) NumberFormat.getInstance(locale);
		DecimalFormat dfDest = (DecimalFormat) NumberFormat.getInstance(destLocale);
		dfDest.setGroupingUsed(false);
		if (scale != 0)
			dfDest.setMinimumFractionDigits(scale);
		return (dfDest.format(((Number) df.parse(number)))).toString();
	}

	public static BigDecimal getTersDecimalFormat(String string) throws java.text.ParseException {
		if (string == null || string.trim().length() == 0) {
			return null;
		}
		else {
			DecimalFormat decimalFormat = new DecimalFormat();
			synchronized (decimalFormat) {
				DecimalFormatSymbols symbol = new DecimalFormatSymbols();
				symbol.setGroupingSeparator('.');
				symbol.setDecimalSeparator(',');
				decimalFormat.setDecimalFormatSymbols(symbol);
				decimalFormat.setMaximumFractionDigits(8);
				decimalFormat.setMinimumFractionDigits(3);
			}
			return new BigDecimal(decimalFormat.parse(string).toString());
		}
	}

}
