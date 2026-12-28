package tr.com.mkk.ksp.common.date;

import java.text.ParseException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MKKDateTimeUtil {

	// ****************************************************** PARSE *************************************************************

	/**
	 * format: yyyyMMdd
	 */
	public static Date parseMKKDateFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.MKKDate);
	}

	/**
	 * format: yyyy/MM/dd
	 */
	public static Date parseMKKDateSlashFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.MKKDate_Slash);
	}

	/**
	 * format: yyyy.MM.dd
	 */
	public static Date parseMKKDateDotFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.MKKDate_Dot);
	}

	/**
	 * format: yyyy-MM-dd
	 */
	public static Date parseMKKDateDashFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.MKKDate_Dash);
	}

	/**
	 * format: dd-MM-yyyy
	 */
	public static Date parseDateDashFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.Date_Dash);
	}

	/**
	 * format: yyyyMMddHHmmss
	 */
	public static Date parseMKKDateTimeFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.MKKDateTime);
	}

	/**
	 * format: yyyy-MM-dd HH:mm:ss
	 */
	public static Date parseMKKDateTimeDashFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.MKKDateTimeDash);
	}

	/**
	 * format: yyyy-MM-dd HH:mm:ss.S
	 */
	public static Date parseOracleDateTimeFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.OracleDateTime);
	}

	/**
	 * format: yyyy-MM-dd'T'HH:mm:ss
	 */
	public static Date parseMKKDateTimeTFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.MKKDateTimeWithT);
	}

	/**
	 * format: yyyy-MM-dd'T'HH:mm:ssZ
	 */
	public static Date parseMKKDateTimeTWithTimeZoneFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.MKKDateTimeWithTWithTimeZone);
	}

	/**
	 * format: ddMMyyyy
	 */
	public static Date parseDateFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.Date);
	}

	/**
	 * format: dd.MM.yyyy
	 */
	public static Date parseDateDotFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.Date_Dot);
	}

	/**
	 * format: dd/MM/yyyy
	 */
	public static Date parseDateSlashFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.Date_Slash);
	}

	/**
	 * format: ddMMyyyyHHmm
	 */
	public static Date parseDateWithHourMinuteFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.DateWithHourMin);
	}

	/**
	 * format: ddMMyyyyHHmmss
	 */
	public static Date parseDateTimeFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.DateTime);
	}

	/**
	 * format: dd.MM.yyyy HH:mm
	 */
	public static Date parseDateWithHourMinuteDotFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.DateWithHourMin_Dot);
	}

	/**
	 * format: dd.MM.yyyy HH:mm:ss
	 */
	public static Date parseDateTimeDotFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.DateTime_Dot);
	}

	/**
	 * format: dd/MM/yyyy HH:mm:ss
	 */
	public static Date parseDateTimeSlashFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.DateTime_Slash);
	}

	/**
	 * format: dd.MM.yyyy HH:mm:ss.SSS
	 */
	public static Date parseDateTimeSSSFormattedString(String formattedString) throws ParseException {
		return parseAsDate(formattedString, MKKDateTimeFormat.DateTimeWithSS_Dot);
	}

	public static Date parseAsDate(String formattedString, MKKDateTimeFormat mkkDateTimeFormat) throws ParseException {
		if (StringUtils.isEmpty(formattedString))
			return null;

		try {
			switch (mkkDateTimeFormat.getFormatType()) {
			case DATE:
				LocalDate date = LocalDate.parse(formattedString, DateTimeFormatter.ofPattern(mkkDateTimeFormat.getFormat()));
				return date == null ? null : new MKKDateTime(date).getTime();
			case TIME: // Don't use
				return null;
			case DATE_TIME:
				LocalDateTime dateTime = LocalDateTime.parse(formattedString, DateTimeFormatter.ofPattern(mkkDateTimeFormat.getFormat()));
				return dateTime == null ? null : new MKKDateTime(dateTime).getDateTime();
			default:
				ZonedDateTime zonnedDateTime = ZonedDateTime.parse(formattedString, DateTimeFormatter.ISO_DATE_TIME);
				return zonnedDateTime == null ? null : java.util.Date.from(zonnedDateTime.toInstant());
			}
		}
		catch (Exception e) {
			throw new ParseException(e.getMessage(), 0);
		}
	}

	// ****************************************************** FORMAT ****************************************************************
	/**
	 * 
	 * /** format: yyyyMM
	 */
	public static String formatAsYearMonth(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.YearMonth);
	}

	/**
	 * format: yyyyMMdd
	 */
	public static String formatAsMKKDate(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.MKKDate);
	}

	/**
	 * format: yyyy/MM/dd
	 */
	public static String formatAsMKKDateSlash(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.MKKDate_Slash);
	}

	/**
	 * format: yyyy.MM.dd
	 */
	public static String formatAsMKKDateDot(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.MKKDate_Dot);
	}

	/**
	 * format: yyyy-MM-dd
	 */
	public static String formatAsMKKDateDash(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.MKKDate_Dash);
	}

	/**
	 * format: yyyyMMddHH
	 */
	public static String formatAsMKKDateWithHour(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.MKKDateWithHour);
	}

	/**
	 * format: yyyyMMddHHmm
	 */
	public static String formatAsMKKDateWithHourMinute(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.MKKDateWithHourMin);
	}

	/**
	 * format: yyyyMMddHHmmss
	 */
	public static String formatAsMKKDateTime(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.MKKDateTime);
	}

	/**
	 * format: yyyy-MM-dd HH:mm:ss
	 */
	public static String formatAsMKKDateTimeDash(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.MKKDateTimeDash);
	}

	/**
	 * format: yyyy-MM-dd'T'HH:mm:ss
	 */
	public static String formatAsMKKDateTimeWithT(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.MKKDateTimeWithT);
	}

	/**
	 * format: MM/yyyy
	 */
	public static String formatAsMonthYearWithSlash(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.MonthYearWithSlash);
	}

	/**
	 * format: ddMMyy
	 */
	public static String formatAsDayMonthShortYear(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.DayMonthShortYear);
	}

	/**
	 * format: ddMMyyyy
	 */
	public static String formatAsDate(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.Date);
	}

	/**
	 * format: dd/MM/yyyy
	 */
	public static String formatAsDateSlash(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.Date_Slash);
	}

	/**
	 * format: dd.MM.yyyy
	 */
	public static String formatAsDateDot(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.Date_Dot);
	}

	/**
	 * format: dd-MM-yyyy
	 */
	public static String formatAsDateDash(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.Date_Dash);
	}

	/**
	 * format: ddMMyyyyHHmm
	 */
	public static String formatAsDateWithHourMinute(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.DateWithHourMin);
	}

	/**
	 * format: ddMMyyyyHHmmss
	 */
	public static String formatAsDateTime(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.DateTime);
	}

	/**
	 * format: dd.MM.yyyy HH:mm
	 */
	public static String formatAsDateWithHourMinuteDot(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.DateWithHourMin_Dot);
	}

	/**
	 * format: dd/MM/yyyy HH:mm:ss
	 */
	public static String formatAsDateTimeSlash(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.DateTime_Slash);
	}

	/**
	 * format: dd.MM.yyyy HH:mm:ss
	 */
	public static String formatAsDateTimeDot(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.DateTime_Dot);
	}

	/**
	 * format: dd.MM.yyyy HH:mm:ss.SSS
	 */
	public static String formatAsDateTimeSSS(long date) {
		return formatDateTime(date, MKKDateTimeFormat.DateTimeWithSS_Dot);
	}

	/**
	 * format: yyyyMMdd HHmmss
	 */
	public static String formatAsTuribDateTime(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.Turib_DateTime);
	}
	
	/**
	 * format: HHmmss
	 */
	public static String formatAsTime(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.Time);
	}

	/**
	 * format: HH:mm:ss
	 */
	public static String formatAsTimeColon(Date date) {
		return formatDateTime(date, MKKDateTimeFormat.Time_Colon);
	}

	// **************************************************** FORMAT (TODAY) ***************************************************************
	/**
	 * 
	 * /** format: yyyyMM
	 */
	public static String formatAsYearMonth() {
		return formatDateTime(MKKDateTimeFormat.YearMonth);
	}

	/**
	 * format: yyyyMMdd
	 */
	public static String formatAsMKKDate() {
		return formatDateTime(MKKDateTimeFormat.MKKDate);
	}

	/**
	 * format: yyyy/MM/dd
	 */
	public static String formatAsMKKDateSlash() {
		return formatDateTime(MKKDateTimeFormat.MKKDate_Slash);
	}

	/**
	 * format: yyyy.MM.dd
	 */
	public static String formatAsMKKDateDot() {
		return formatDateTime(MKKDateTimeFormat.MKKDate_Dot);
	}

	/**
	 * format: yyyy-MM-dd
	 */
	public static String formatAsMKKDateDash() {
		return formatDateTime(MKKDateTimeFormat.MKKDate_Dash);
	}

	/**
	 * format: yyyyMMddHH
	 */
	public static String formatAsMKKDateWithHour() {
		return formatDateTime(MKKDateTimeFormat.MKKDateWithHour);
	}

	/**
	 * format: yyyyMMddHHmm
	 */
	public static String formatAsMKKDateWithHourMinute() {
		return formatDateTime(MKKDateTimeFormat.MKKDateWithHourMin);
	}

	/**
	 * format: yyyyMMddHHmmss
	 */
	public static String formatAsMKKDateTime() {
		return formatDateTime(MKKDateTimeFormat.MKKDateTime);
	}

	/**
	 * format: yyyy-MM-dd HH:mm:ss
	 */
	public static String formatAsMKKDateTimeDash() {
		return formatDateTime(MKKDateTimeFormat.MKKDateTimeDash);
	}

	/**
	 * format: yyyy-MM-dd'T'HH:mm:ss
	 */
	public static String formatAsMKKDateTimeWithT() {
		return formatDateTime(MKKDateTimeFormat.MKKDateTimeWithT);
	}

	/**
	 * format: MM/yyyy
	 */
	public static String formatAsMonthYearWithSlash() {
		return formatDateTime(MKKDateTimeFormat.MonthYearWithSlash);
	}

	/**
	 * format: ddMMyy
	 */
	public static String formatAsDayMonthShortYear() {
		return formatDateTime(MKKDateTimeFormat.DayMonthShortYear);
	}

	/**
	 * format: ddMMyyyy
	 */
	public static String formatAsDate() {
		return formatDateTime(MKKDateTimeFormat.Date);
	}

	/**
	 * format: dd/MM/yyyy
	 */
	public static String formatAsDateSlash() {
		return formatDateTime(MKKDateTimeFormat.Date_Slash);
	}

	/**
	 * format: dd.MM.yyyy
	 */
	public static String formatAsDateDot() {
		return formatDateTime(MKKDateTimeFormat.Date_Dot);
	}

	/**
	 * format: dd-MM-yyyy
	 */
	public static String formatAsDateDash() {
		return formatDateTime(MKKDateTimeFormat.Date_Dash);
	}

	/**
	 * format: ddMMyyyyHHmm
	 */
	public static String formatAsDateWithHourMinute() {
		return formatDateTime(MKKDateTimeFormat.DateWithHourMin);
	}

	/**
	 * format: ddMMyyyyHHmmss
	 */
	public static String formatAsDateTime() {
		return formatDateTime(MKKDateTimeFormat.DateTime);
	}

	/**
	 * format: dd.MM.yyyy HH:mm
	 */
	public static String formatAsDateWithHourMinuteDot() {
		return formatDateTime(MKKDateTimeFormat.DateWithHourMin_Dot);
	}

	/**
	 * format: dd/MM/yyyy HH:mm:ss
	 */
	public static String formatAsDateTimeSlash() {
		return formatDateTime(MKKDateTimeFormat.DateTime_Slash);
	}

	/**
	 * format: dd.MM.yyyy HH:mm:ss
	 */
	public static String formatAsDateTimeDot() {
		return formatDateTime(MKKDateTimeFormat.DateTime_Dot);
	}

	/**
	 * format: dd.MM.yyyy HH:mm:ss.SSS
	 */
	public static String formatAsDateTimeSSS() {
		return formatDateTime(MKKDateTimeFormat.DateTimeWithSS_Dot);
	}

	/**
	 * format: HHmmss
	 */
	public static String formatAsTime() {
		return formatDateTime(MKKDateTimeFormat.Time);
	}

	/**
	 * format: HH:mm:ss
	 */
	public static String formatAsTimeColon() {
		return formatDateTime(MKKDateTimeFormat.Time_Colon);
	}

	// ************************************************* COMMON ********************************************************

	public static String formatDateTime(MKKDateTimeFormat mkkDateTimeFormat) {
		return LocalDateTime.now(getDefautlTimeZone()).format(DateTimeFormatter.ofPattern(mkkDateTimeFormat.getFormat()));
	}

	public static String formatDateTime(Date date, MKKDateTimeFormat mkkDateTimeFormat) {
		if (date == null)
			return "";
		
		return formatDateTime(date.getTime(), mkkDateTimeFormat);
	}

	public static String formatDateTime(long dateInMillis, MKKDateTimeFormat mkkDateTimeFormat) {
		Instant instant = Instant.ofEpochMilli(dateInMillis);
		return instant.atZone(getDefautlTimeZone()).toLocalDateTime().format(DateTimeFormatter.ofPattern(mkkDateTimeFormat.getFormat()));
	}

	// ************************************************* GENERAL USE ********************************************************

	public static Date formatDIBSDateEMKT(String dateStr) throws KSPException {
		Date date = null;
		try {
			if (dateStr.length() < 10)
				throw new KSPException("Tarih bilgisi 10 karakterden küçük olamaz");
			else
				date = parseMKKDateFormattedString(dateStr.substring(6, 10) + dateStr.substring(3, 5) + dateStr.substring(0, 2));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return date;
	}

	public static Date formatDIBSDate(String dateStr) throws KSPException {
		Date date = null;
		try {
			if (dateStr.length() < 6)
				throw new KSPException("Tarih bilgisi 6 karakterden küçük olamaz");
			else if (dateStr.length() > 6)
				date = parseMKKDateFormattedString(dateStr);
			else
				date = parseMKKDateFormattedString("20" + dateStr.substring(4, 6) + dateStr.substring(2, 4) + dateStr.substring(0, 2));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return date;
	}

	/**
	 * Checks if the field is a valid date.
	 * 
	 * @param value The value validation is being performed on.
	 * @param datePattern The pattern passed to <code>DateTimeFormat</code>.
	 * @param strict Whether or not to have an exact match of the datePattern.
	 */
	public static boolean validateDate(String value, MKKDateTimeFormat mkkDateTimeFormat) {
		if (value == null || mkkDateTimeFormat == null)
			return false;
		
		if (mkkDateTimeFormat.getFormat().length() != value.length())
			return false;

		try {
			parseAsDate(value, mkkDateTimeFormat);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "MKKDateTimeUtil : validateDate >> Formatlarken hata alinmistir! Value : " + value, e);
			return false;
		}

		return true;
	}

	public static boolean compareTwoDatesWithoutTime(Date date1, Date date2) {
		return StringUtils.equals(formatAsMKKDate(date1), formatAsMKKDate(date2));
	}

	public static void validateDates(Date entryDate, Date cancelDate) throws KSPException {
		if (cancelDate.compareTo(entryDate) < 1) {
			throw new KSPException(ErrorConstants.GE062_errorCode, "Başlangıç Tarihi, Bitiş Tarihinden küçük olmalıdır.");
		}
	}

	public static List<MKKDateTime> getDateList(String today, String generalParamKey, String xMarketCode) throws Exception {
		String settlementDate = "";
		List<MKKDateTime> dateList = new ArrayList<>();
		String dateCount = CacheUtil.getGeneralParamByKeyCode(generalParamKey, "30,7").getKeyValue();
		String[] dateValue = dateCount.split(",");
		int date = Integer.parseInt(dateValue[0]);
		int setDate = Integer.parseInt(dateValue[1]);

		// -------------------------------
		// Güncel tarihten setDate değeri kadar iş günü öncesini bulunur.
		// -------------------------------
		settlementDate = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(today, KSPConstants.MICS_XIST, xMarketCode, KSPConstants.NDAY_BEFORE, setDate);

		int listCount = 0;
		MKKDateTime sameSettlementDate = MKKDateTimeUtil.addDays(new MKKDateTime(parseMKKDateFormattedString(settlementDate)), -date);
		dateList.add(listCount, sameSettlementDate);
		boolean sameDate = true;
		int dayCount = 0;
		while (sameDate) {
			dayCount++;
			MKKDateTime sameSetDateBefore = MKKDateTimeUtil.addDays(sameSettlementDate, -dayCount);
			MKKDateTime sameSetDateAfter = MKKDateTimeUtil.addDays(sameSettlementDate, dayCount);
			String setDateBefore = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(MKKDateTimeUtil.addDays(sameSetDateBefore, date).toString(), KSPConstants.MICS_XIST, xMarketCode,
			        KSPConstants.NDAY_AFTER, setDate);
			String setDateAfter = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(MKKDateTimeUtil.addDays(sameSetDateAfter, date).toString(), KSPConstants.MICS_XIST, xMarketCode,
			        KSPConstants.NDAY_AFTER, setDate);

			if (!StringUtils.equals(today, setDateBefore) && !StringUtils.equals(today, setDateAfter)) {
				sameDate = false;
			}
			else if (StringUtils.equals(today, setDateBefore)) {
				dateList.add(listCount, sameSetDateBefore);
				listCount++;
			}
			else if (StringUtils.equals(today, setDateAfter)) {
				dateList.add(listCount, sameSetDateAfter);
				listCount++;
			}
		}
		return dateList;
	}

	public static String getDaysofMonth(String date1, String date2) {
		StringBuilder days = new StringBuilder("");
		MKKDateTime dateTime1;
		MKKDateTime dateTime2;
		try {
			dateTime1 = new MKKDateTime(date1);
			dateTime2 = new MKKDateTime(date2);
		}
		catch (KSPException e) {
			throw new IllegalArgumentException("Date formats are invalid");
		}

		List<String> lastDays = new ArrayList<>();
		if (isBeforeDate(dateTime1, dateTime2)) {
			lastDays.add(dateTime1.toDateString());
		}

		while (isBeforeDate(dateTime1, dateTime2)) {
			dateTime1 = new MKKDateTime(dateTime1.getMkkDate().with(TemporalAdjusters.lastDayOfMonth()));

			if (isBeforeDate(dateTime1, dateTime2)) {
				String date = dateTime1.toDateString();
				if (!lastDays.contains(date))
					lastDays.add(date);

				dateTime1 = addDays(dateTime1, 1);
			}
			else {
				lastDays.add(dateTime2.toDateString());
			}
		}

		for (int i = 0; i < lastDays.size(); i++) {
			days.append("'" + lastDays.get(i) + "'");
			if (i != lastDays.size() - 1) {
				days.append(",");
			}
		}

		return days.toString();
	}

	public static String getSettlementDate(String direction, String exchTranDate, String marketCodeOid, int dateCount) throws Exception {
		String settlementDate;
		try {
			SP calenderSP = new SP();
			calenderSP.setServiceName(MksServiceEnum.COMMON_GET_EXCHANGE_DATE_NDAY_BEFORE_AFTER);
			calenderSP.put("DIRECTION", direction);
			calenderSP.put("EXCH_TRAN_DATE", exchTranDate);
			calenderSP.put("MARKET_CODE_OID", marketCodeOid);
			calenderSP.put("NDAY", dateCount);
			calenderSP = ServiceExecuter.execute(calenderSP);
			settlementDate = calenderSP.getAsString("EXCH_TRAN_DATE");
			return settlementDate;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	// ******************************************** MKKDateTime Operations ***************************************************
	// ************** Date **************

	public static int getMaxDayOfMonthValue(MKKDateTime mkkDateTime) {
		return mkkDateTime.getMkkDate().with(TemporalAdjusters.lastDayOfMonth()).getDayOfMonth();
	}

	public static MKKDateTime addDays(int days) {
		return addDays(new MKKDateTime(true), days);
	}

	public static MKKDateTime addDays(MKKDateTime mkkDate, int days) {
		return new MKKDateTime(mkkDate.getMkkDate().plusDays(days));
	}

	public static MKKDateTime addMonths(int months) {
		return addMonths(new MKKDateTime(true), months);
	}

	public static MKKDateTime addMonths(MKKDateTime mkkDate, int months) {
		return new MKKDateTime(mkkDate.getMkkDate().plusMonths(months));
	}

	public static MKKDateTime addYears(int years) {
		return addYears(new MKKDateTime(true), years);
	}

	public static MKKDateTime addYears(MKKDateTime mkkDate, int years) {
		return new MKKDateTime(mkkDate.getMkkDate().plusYears(years));
	}

	public static int getTotalDaysBetweenTwoDate(MKKDateTime lastDate, MKKDateTime firstDate) {
		return Math.abs((int) ChronoUnit.DAYS.between(firstDate.getMkkDate(), lastDate.getMkkDate()));
	}

	public static boolean isAfterDate(MKKDateTime firstDate, MKKDateTime lastDate) {
		return firstDate.getMkkDate().isAfter(lastDate.getMkkDate());
	}

	public static boolean isBeforeDate(MKKDateTime firstDate, MKKDateTime lastDate) {
		return firstDate.getMkkDate().isBefore(lastDate.getMkkDate());
	}

	public static boolean isGreaterThanOrEqualToDate(MKKDateTime date1, MKKDateTime date2) {
		return isAfterDate(date1, date2) || isEqualsDate(date1, date2);
	}

	public static boolean isLessThanOrEqualToDate(MKKDateTime date1, MKKDateTime date2) {
		return isBeforeDate(date1, date2) || isEqualsDate(date1, date2);
	}

	public static boolean isEqualsDate(MKKDateTime date1, MKKDateTime date2) {
		return date1.getMkkDate().equals(date2.getMkkDate());
	}

	public static boolean isBetweenDate(MKKDateTime mkkDateTime, MKKDateTime startDate, MKKDateTime endDate) {
		return isAfterDate(mkkDateTime, startDate) && isBeforeDate(mkkDateTime, endDate);
	}

	/**
	 * Controls whether the date object is greater or equal than the startDate and lesser or equal than the endDate.
	 * 
	 * @param startDate a MKKDate<br>
	 * @param endDate a MKKDate
	 */
	public static boolean isBetweenOrEqualDate(MKKDateTime mkkDateTime, MKKDateTime startDate, MKKDateTime endDate) {
		return MKKDateTimeUtil.isGreaterThanOrEqualToDate(mkkDateTime, startDate) && MKKDateTimeUtil.isLessThanOrEqualToDate(mkkDateTime, endDate);
	}

	public static MKKDateTime getLastDateOfMonth(int monthNum) {
		return new MKKDateTime(LocalDate.now(MKKDateTimeUtil.getDefautlTimeZone()).withMonth(monthNum).with(TemporalAdjusters.lastDayOfMonth()));
	}

	public static MKKDateTime getLastDateOfPreviousMonth() {
		return new MKKDateTime(LocalDate.now(MKKDateTimeUtil.getDefautlTimeZone()).minusMonths(1).with(TemporalAdjusters.lastDayOfMonth()));
	}

	// ************** Time **************
	public static MKKDateTime addHours(int hours) {
		return addHours(new MKKDateTime(), hours);
	}

	public static MKKDateTime addHours(MKKDateTime dateTime, int hours) {
		if (dateTime.getMkkDateTime() != null)
			return new MKKDateTime(dateTime.getMkkDateTime().plusHours(hours));
		else if (dateTime.getMkkTime() != null)
			return new MKKDateTime(dateTime.getMkkTime().plusHours(hours));
		
		return null;
	}

	public static MKKDateTime addMinutes(int minutes) {
		return addMinutes(new MKKDateTime(), minutes);
	}

	public static MKKDateTime addMinutes(MKKDateTime dateTime, int minutes) {
		if (dateTime.getMkkDateTime() != null)
			return new MKKDateTime(dateTime.getMkkDateTime().plusMinutes(minutes));
		else if (dateTime.getMkkTime() != null)
			return new MKKDateTime(dateTime.getMkkTime().plusMinutes(minutes));
		
		return null;
	}

	public static MKKDateTime addSeconds(int seconds) {
		return addSeconds(new MKKDateTime(), seconds);
	}

	public static MKKDateTime addSeconds(MKKDateTime dateTime, int seconds) {
		if (dateTime.getMkkDateTime() != null)
			return new MKKDateTime(dateTime.getMkkDateTime().plusSeconds(seconds));
		else if (dateTime.getMkkTime() != null)
			return new MKKDateTime(dateTime.getMkkTime().plusSeconds(seconds));
		
		return null;
	}

	public static boolean isAfterTime(MKKDateTime firstDate, MKKDateTime lastDate) {
		return firstDate.getMkkTime().isAfter(lastDate.getMkkTime());
	}

	public static boolean isBeforeTime(MKKDateTime firstDate, MKKDateTime lastDate) {
		return firstDate.getMkkTime().isBefore(lastDate.getMkkTime());
	}

	public static boolean isEqualsTime(MKKDateTime time1, MKKDateTime time2) {
		return time1.toTimeString().equals(time2.toTimeString());
	}

	public static boolean isBetweenTime(MKKDateTime mkkDateTime, MKKDateTime startDate, MKKDateTime endDate) {
		return MKKDateTimeUtil.isAfterTime(mkkDateTime, startDate) && MKKDateTimeUtil.isBeforeTime(mkkDateTime, endDate);
	}

	public static ZoneId getDefautlTimeZone() {
		// No DST (UTC-3)
		return ZoneId.ofOffset("UTC", ZoneOffset.ofHours(3));
	}
}