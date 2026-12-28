package tr.com.mkk.ksp.common.date;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.util.Date;

import org.apache.commons.lang3.builder.HashCodeBuilder;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.intface.ErrorConstants;

public class MKKDateTime {

	private LocalDate mkkDate;
	private LocalTime mkkTime;
	private LocalDateTime mkkDateTime;

	/**
	 * For dateTime init (Only for use full date time !)
	 * 
	 */
	public MKKDateTime() {
		mkkDateTime = LocalDateTime.now(MKKDateTimeUtil.getDefautlTimeZone());
		mkkDate = mkkDateTime.toLocalDate();
		mkkTime = mkkDateTime.toLocalTime();
	}

	/**
	 * For dateTime init (Only for use full date time !)
	 * 
	 */
	public MKKDateTime(LocalDateTime localDateTime) {
		mkkDateTime = localDateTime;
		mkkDate = mkkDateTime.toLocalDate();
		mkkTime = mkkDateTime.toLocalTime();
	}

	/**
	 * For date / time init
	 * 
	 * @param isDate (true : Date, false :Time)
	 */
	public MKKDateTime(boolean isDate) {
		if (isDate)
			mkkDate = LocalDate.now(MKKDateTimeUtil.getDefautlTimeZone());
		else
			mkkTime = LocalTime.now(MKKDateTimeUtil.getDefautlTimeZone());
	}

	/**
	 * For date init
	 * 
	 * @param date
	 */
	public MKKDateTime(Date date) {
		mkkDate = date.toInstant()
		        .atZone(MKKDateTimeUtil.getDefautlTimeZone())
		        .toLocalDate();
	}

	/**
	 * For date init
	 * 
	 * @param year
	 * @param month
	 * @param day
	 * @param hour
	 */
	public MKKDateTime(String yyyy, String mm, String dd) {
		mkkDate = LocalDate.of(Integer.parseInt(yyyy), Integer.parseInt(mm), Integer.parseInt(dd));
	}

	/**
	 * For date init
	 * 
	 * @param year
	 * @param month
	 * @param day
	 * @param hour
	 */
	public MKKDateTime(int year, int month, int day) {
		mkkDate = LocalDate.of(year, month, day);
	}

	/**
	 * For time init
	 * 
	 * @param hour
	 * @param minute
	 * @param second
	 * @param millis
	 */
	public MKKDateTime(int hour, int minute, int second, int millis) {
		mkkTime = LocalTime.of(hour, minute, second, millis);
	}

	/**
	 * For full dateTime init
	 * 
	 * @param year
	 * @param month
	 * @param day
	 * @param hour
	 * @param minute
	 * @param second
	 * @param millis
	 */
	public MKKDateTime(int year, int month, int day, int hour, int minute, int second, int millis) {
		mkkDate = LocalDate.of(year, month, day);
		mkkTime = LocalTime.of(hour, minute, second, millis);
		mkkDateTime = LocalDateTime.of(year, month, day, hour, minute, second, millis);
	}

	/**
	 * For date or time init
	 * 
	 * @param dateTime
	 *            <p>
	 *            <b>==> for date</b> : yyyyMMdd
	 *            <p>
	 *            <b>==> for time</b> : HHmm / HHmmss
	 *            <p>
	 *            <b>==> for dateTime</b> : yyyyMMdd HHmm/HHmmss
	 */
	public MKKDateTime(String dateTime) throws KSPException {
		if (null == dateTime)
			throw new KSPException(ErrorConstants.DT001_errorCode, "Tarih/Saat parametresi null olamaz.");

		// Date
		if (dateTime.length() == 8) {
			mkkDate = parseLocalDate(dateTime);
		}
		// Time
		else if (dateTime.length() == 4 || dateTime.length() == 6) {
			mkkTime = parseLocalTime(dateTime);
		}
		// Date-Time
		else if (dateTime.length() == 10 || dateTime.length() == 12) {
			try {
				mkkDate = parseLocalDate(dateTime);
				mkkTime = parseLocalTime(dateTime);
			}
			catch (Exception e) {
				throw new KSPException(ErrorConstants.DT006_errorCode, "Tarih bilgisi 'YYYYMMDD', saat bilgisi 'HHmm' veya 'HHmmss' biçiminde olmalıdır. DateTime value : ", new String[] { dateTime });
			}
		}
		else {
			throw new KSPException(ErrorConstants.DT006_errorCode, "Tarih bilgisi 'YYYYMMDD', saat bilgisi 'HHmm' veya 'HHmmss' biçiminde olmalıdır. DateTime value : ", new String[] { dateTime });
		}
	}

	public MKKDateTime(LocalDate localDate) {
		mkkDate = localDate;
	}

	public MKKDateTime(LocalTime localTime) {
		mkkTime = localTime;
	}

	public MKKDateTime(LocalDate localDate, LocalTime localTime) {
		this(localDate.getYear(),
				localDate.getMonthValue(),
				localDate.getDayOfMonth(),
				localTime.getHour(),
				localTime.getMinute(),
				localTime.getSecond(),
				localTime.get(ChronoField.MILLI_OF_SECOND));
	}

	public LocalDate getMkkDate() {
		return mkkDate;
	}

	public LocalTime getMkkTime() {
		return mkkTime;
	}

	public LocalDateTime getMkkDateTime() {
		return mkkDateTime;
	}

	public Date getTime() {
		return java.util.Date.from(mkkDate.atStartOfDay()
		        .atZone(MKKDateTimeUtil.getDefautlTimeZone())
		        .toInstant());
	}

	public Date getDateTime() {
		return java.util.Date.from(mkkDateTime
		        .atZone(MKKDateTimeUtil.getDefautlTimeZone())
		        .toInstant());
	}

	public long getTimeInMillies() {
		return getTime().getTime();
	}

	public int getYear() {
		return this.mkkDate.getYear();
	}

	public int getMonth() {
		return this.mkkDate.getMonthValue();
	}

	public int getDay() {
		return this.mkkDate.getDayOfMonth();
	}

	public int getDayOfWeek() {
		return this.mkkDate.getDayOfWeek().getValue();
	}

	public int getDayOfYear() {
		return this.mkkDate.getDayOfYear();
	}

	public int getHour() {
		return this.mkkTime.getHour();
	}

	public int getMinute() {
		return this.mkkTime.getMinute();
	}

	public int getSecond() {
		return this.mkkTime.getSecond();
	}

	public boolean isHoliday() {
		return isWeekEnd();
	}

	public boolean isWeekEnd() {
		DayOfWeek dayOfWeekValue = this.mkkDate.getDayOfWeek();
		return (dayOfWeekValue == DayOfWeek.SATURDAY || dayOfWeekValue == DayOfWeek.SUNDAY);
	}

	public String toString() {
		String strValue = "";

		if (this.mkkDate != null && this.mkkTime != null)
			strValue = toDateString() + toTimeString();
		else if (this.mkkDate != null)
			strValue = toDateString();
		else if (this.mkkTime != null)
			strValue = toTimeString();

		return strValue;
	}

	public String toDateString() {
		return toFormatedString(MKKDateTimeFormat.MKKDate);
	}

	public String toDateString(String separator) {
		return leftZeroPad(getDay(), 2) + separator + leftZeroPad(getMonth(), 2) + separator + getYear();
	}

	public String toDateStringAs(String separator) {
		return getYear() + separator + leftZeroPad(getMonth(), 2) + separator + leftZeroPad(getDay(), 2);
	}

	public String toFormatedString(MKKDateTimeFormat mkkDateTimeFormat) {
		return mkkDate.format(DateTimeFormatter.ofPattern(mkkDateTimeFormat.getFormat()));
	}

	public String toTimeString() {
		return this.toTimeString("");
	}

	public String toTimeString(String separator) {
		return leftZeroPad(getHour(), 2) + separator + leftZeroPad(getMinute(), 2) + separator + leftZeroPad(getSecond(), 2);
	}

	public String toDateTimeString() {
		return toFormatedDateTimeString(MKKDateTimeFormat.MKKDateTime);
	}

	public String toFormatedDateTimeString(MKKDateTimeFormat mkkDateTimeFormat) {
		return mkkDateTime.format(DateTimeFormatter.ofPattern(mkkDateTimeFormat.getFormat()));
	}

	@Override
	public boolean equals(Object obj) {
		if (this.mkkDate != null && this.mkkTime != null)
			return super.equals(obj);
		else if (this.mkkDate != null)
			return MKKDateTimeUtil.isEqualsDate(this, (MKKDateTime) obj);
		else if (this.mkkTime != null)
			return MKKDateTimeUtil.isEqualsTime(this, (MKKDateTime) obj);

		return super.equals(obj);
	}

	public int hashCode() {
		return new HashCodeBuilder().hashCode();
	}

	private String leftZeroPad(int value, int totalLength) {
		String strValue = String.valueOf(value);
		int valueLength = strValue.length();
		if (totalLength < 2 || totalLength < valueLength)
			return strValue;

		int zeroCount = totalLength - valueLength;
		StringBuilder result = new StringBuilder(totalLength);
		if (value < 0) { // is negative?
			strValue = String.valueOf(Math.abs(value));
			result.append('-'); // the leftmost character
		}
		for (int i = 0; i < zeroCount; i++) {
			result.append('0');
		}
		result.append(strValue);
		return result.toString();
	}

	private LocalDate parseLocalDate(String dateStr) throws KSPException {
		int year = Integer.parseInt(dateStr.substring(0, 4));
		if (year > 2199 || year < 1900)
			throw new KSPException(ErrorConstants.DT003_errorCode, "Yıl değeri 1900 - 2199 arasında olmalıdır. [" + dateStr + "]");

		int month = Integer.parseInt(dateStr.substring(4, 6));
		int day = Integer.parseInt(dateStr.substring(6, 8));

		try {
			return LocalDate.of(year, month, day);
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.DT002_errorCode, "Tarih formatı YYYYMMDD biçiminde olmalıdır. [" + dateStr + "]\n\t" + e.getMessage());
		}
	}

	private LocalTime parseLocalTime(String timeStr) throws KSPException {

		char[] chars = timeStr.toCharArray();
		for (int i = 0; i < chars.length; i++) {
			if (!Character.isDigit(chars[i]))
				throw new KSPException(ErrorConstants.DT005_errorCode,
						"Saat parametresi sadece rakamlardan oluşabilir. Girilen parametrenin [" + timeStr + "] " + i + ". karakteri [" + chars[i] + "] rakam değildir.");
		}

		int hour = Integer.parseInt(timeStr.substring(0, 2));
		int minute = Integer.parseInt(timeStr.substring(2, 4));
		int second = 0;
		if (6 == timeStr.length())
			second = Integer.parseInt(timeStr.substring(4, 6));

		try {
			return LocalTime.of(hour, minute, second);
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.DT004_errorCode, "Saat formatı 'HHmm' veya 'HHmmss' biçiminde olmalıdır. [" + timeStr + "]\n\t" + e.getMessage());
		}
	}
}