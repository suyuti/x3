package tr.com.mkk.ksp.common.util;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import java.util.Calendar;
import java.util.Date;

import org.apache.commons.lang3.time.DateUtils;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;

public class MkkDateTimeUtilTest {

	@BeforeClass
	public static void setUp() throws Exception {
	}

	@AfterClass
	public static void tearDown() throws Exception {
	}

	@Test
	public void testParseAndFormat() throws Exception {

		String dateStr = new MKKDateTime(true).toDateString();
		assertNotNull(dateStr);
		assertEquals(dateStr, new MKKDateTime(true).toDateString());

		// 10.15.1978 tarihinde saatler 1 saat geri alindi !
		String mkkDateFormattedStr = "19781015"; // yyyyMMdd
		Date date1 = MKKDateTimeUtil.parseMKKDateFormattedString(mkkDateFormattedStr);
		assertNotNull(date1);
		assertEquals(mkkDateFormattedStr, MKKDateTimeUtil.formatAsMKKDate(date1));

		String mkkDateSlashFormattedStr = "1978/10/15"; // yyyy/MM/dd
		Date date2 = MKKDateTimeUtil.parseMKKDateSlashFormattedString(mkkDateSlashFormattedStr);
		assertNotNull(date2);
		assertEquals(mkkDateSlashFormattedStr, MKKDateTimeUtil.formatAsMKKDateSlash(date2));

		String mkkDateDotFormattedStr = "2015.10.25"; // yyyy.MM.dd
		Date date3 = MKKDateTimeUtil.parseMKKDateDotFormattedString(mkkDateDotFormattedStr);
		assertNotNull(date3);
		assertEquals(mkkDateDotFormattedStr, MKKDateTimeUtil.formatAsMKKDateDot(date3));

		String mkkDateDashFormattedStr = "2015-11-08"; // yyyy-MM-dd
		Date date4 = MKKDateTimeUtil.parseMKKDateDashFormattedString(mkkDateDashFormattedStr);
		assertNotNull(date4);
		assertEquals(mkkDateDashFormattedStr, MKKDateTimeUtil.formatAsMKKDateDash(date4));

		String mkkDateTimeFormattedStr = "20151005125030"; // yyyyMMddHHmmss
		Date date5 = MKKDateTimeUtil.parseMKKDateTimeFormattedString(mkkDateTimeFormattedStr);
		assertNotNull(date5);
		assertEquals(mkkDateTimeFormattedStr, MKKDateTimeUtil.formatAsMKKDateTime(date5));
		
		String dateFormattedStr = "05102015"; //ddMMyyyy
		Date date7 = MKKDateTimeUtil.parseDateFormattedString(dateFormattedStr);
		assertNotNull(date7);
		assertEquals(dateFormattedStr, MKKDateTimeUtil.formatAsDate(date7));

		String dateDotFormattedStr = "01.11.2016"; // dd.MM.yyyy
		Date date8 = MKKDateTimeUtil.parseDateDotFormattedString(dateDotFormattedStr);
		assertNotNull(date8);
		assertEquals(dateDotFormattedStr, MKKDateTimeUtil.formatAsDateDot(date8));

		String dateSlashFormattedStr = "01/11/2016"; // dd/MM/yyyy
		Date date9 = MKKDateTimeUtil.parseDateSlashFormattedString(dateSlashFormattedStr);
		assertNotNull(date9);
		assertEquals(dateSlashFormattedStr, MKKDateTimeUtil.formatAsDateSlash(date9));
		
		String dateDashFormattedStr = "14-10-2020"; // dd-MM-yyyy
		Date date10 = MKKDateTimeUtil.parseDateDashFormattedString(dateDashFormattedStr);
		assertNotNull(date10);
		assertEquals(dateDashFormattedStr, MKKDateTimeUtil.formatAsDateDash(date10));

		String dateTimeFormattedStr = "05102015190815"; // ddMMyyyyHHmmss
		Date date11 = MKKDateTimeUtil.parseDateTimeFormattedString(dateTimeFormattedStr);
		assertNotNull(date11);
		assertEquals(dateTimeFormattedStr, MKKDateTimeUtil.formatAsDateTime(date11));

		String dateWithHourMinuteDotFormattedStr = "31.10.2016 19:05"; // dd.MM.yyyy HH:mm
		Date date12 = MKKDateTimeUtil.parseDateWithHourMinuteDotFormattedString(dateWithHourMinuteDotFormattedStr);
		assertNotNull(date12);
		assertEquals(dateWithHourMinuteDotFormattedStr, MKKDateTimeUtil.formatAsDateWithHourMinuteDot(date12));

		String dateTimeDotFormattedStr = "31.10.2016 19:05:15"; // dd.MM.yyyy HH:mm:ss
		Date date13 = MKKDateTimeUtil.parseDateTimeDotFormattedString(dateTimeDotFormattedStr);
		assertNotNull(date13);
		assertEquals(dateTimeDotFormattedStr, MKKDateTimeUtil.formatAsDateTimeDot(date13));

		String dateTimeSlashFormattedStr = "31/10/2016 19:05:15"; // dd/MM/yyyy HH:mm:ss
		Date date14 = MKKDateTimeUtil.parseDateTimeSlashFormattedString(dateTimeSlashFormattedStr);
		assertNotNull(date14);
		assertEquals(dateTimeSlashFormattedStr, MKKDateTimeUtil.formatAsDateTimeSlash(date14));

		String dateTimeSSSFormattedStr = "31.10.2016 19:05:15.455"; // dd.MM.yyyy HH:mm:ss.SSS
		Date date15 = MKKDateTimeUtil.parseDateTimeSSSFormattedString(dateTimeSSSFormattedStr);
		assertNotNull(date15);
		assertEquals(dateTimeSSSFormattedStr, MKKDateTimeUtil.formatAsDateTimeSSS(date15.getTime()));
		
		String dateTimeDashFormattedStr = "2020-10-14 19:05:15"; //  yyyy-MM-dd HH:mm:ss
		Date date16 = MKKDateTimeUtil.parseMKKDateTimeDashFormattedString(dateTimeDashFormattedStr);
		assertNotNull(date16);
		assertEquals(dateTimeDashFormattedStr, MKKDateTimeUtil.formatAsMKKDateTimeDash(date16));

		String dateTimeWithTimeZoneFormattedStr = "2016-10-31T09:50:11+03:00"; // yyyy-MM-dd'T'HH:mm:ssZ
		Date date17 = MKKDateTimeUtil.parseMKKDateTimeTWithTimeZoneFormattedString(dateTimeWithTimeZoneFormattedStr);
		assertNotNull(date17);
		assertEquals("2016-10-31 09:50:11", MKKDateTimeUtil.formatAsMKKDateTimeDash(date17));
		
		String oracleDateTimeFormattedStr = "2020-10-14 19:05:15.3"; //  yyyy-MM-dd HH:mm:ss.S
		Date date18 = MKKDateTimeUtil.parseOracleDateTimeFormattedString(oracleDateTimeFormattedStr);
		assertNotNull(date18);
		assertEquals("2020-10-14 19:05:15", MKKDateTimeUtil.formatAsMKKDateTimeDash(date18));
		
		String dateWithHourMinuteFormattedStr = "141020201905"; //  ddMMyyyyHHmm
		Date date19 = MKKDateTimeUtil.parseDateWithHourMinuteFormattedString(dateWithHourMinuteFormattedStr);
		assertNotNull(date18);
		assertEquals(dateWithHourMinuteFormattedStr, MKKDateTimeUtil.formatAsDateWithHourMinute(date19));
	}
	
	@Test
	public void testFormatTime() throws Exception {
		String fullDateTime = "16.10.2020 14:53:00"; // dd.MM.yyyy HH:mm:ss
		Date date20 = MKKDateTimeUtil.parseDateTimeDotFormattedString(fullDateTime);
		
		assertNotNull(date20);
		assertEquals("145300", MKKDateTimeUtil.formatDateTime(date20, MKKDateTimeFormat.Time));
		assertEquals("14:53:00", MKKDateTimeUtil.formatDateTime(date20, MKKDateTimeFormat.Time_Colon));
		assertEquals("1453", MKKDateTimeUtil.formatDateTime(date20, MKKDateTimeFormat.TimeWithHourMin));
	}
	
	@Test
	public void testMKS2_6340() throws Exception {
		String dateDotFormatted1 = "01.01.1979"; // dd.MM.yyyy
		Date date1 = MKKDateTimeUtil.parseDateDotFormattedString(dateDotFormatted1);
		assertNotNull(date1);
		assertEquals(dateDotFormatted1, MKKDateTimeUtil.formatAsDateDot(date1));
		
		String dateDotFormatted2 = "11.11.1978"; // dd.MM.yyyy
		Date date2 = MKKDateTimeUtil.parseDateDotFormattedString(dateDotFormatted2);
		assertNotNull(date2);
		assertEquals(dateDotFormatted2, MKKDateTimeUtil.formatAsDateDot(date2));
	}

	@Test
	public void testDateArithmeticOperations() throws Exception {
		assertEquals(MKKDateTimeUtil.addDays(new MKKDateTime(), 7), MKKDateTimeUtil.addDays(7));
		assertEquals(MKKDateTimeUtil.addMonths(new MKKDateTime(), 6), MKKDateTimeUtil.addMonths(6));
		assertEquals(MKKDateTimeUtil.addYears(new MKKDateTime(), 3), MKKDateTimeUtil.addYears(3));

		MKKDateTime dateTime1 = new MKKDateTime(2015, 7, 9);
		assertEquals(new MKKDateTime(2015, 7, 16), MKKDateTimeUtil.addDays(dateTime1, 7));
		assertEquals(new MKKDateTime(2016, 1, 9), MKKDateTimeUtil.addMonths(dateTime1, 6));
		assertEquals(new MKKDateTime(2018, 7, 9), MKKDateTimeUtil.addYears(dateTime1, 3));

		MKKDateTime dateTime2 = new MKKDateTime(2015, 7, 9);
		assertEquals(new MKKDateTime(2015, 8, 13), MKKDateTimeUtil.addDays(dateTime2, 35));
		assertEquals(new MKKDateTime(2016, 10, 9), MKKDateTimeUtil.addMonths(dateTime2, 15));
		assertEquals(new MKKDateTime(2030, 7, 9), MKKDateTimeUtil.addYears(dateTime2, 15));
	}

	@Test
	public void testTimeArithmeticOperations() throws Exception {
		assertEquals(MKKDateTimeUtil.addHours(new MKKDateTime(), 7).toDateTimeString(), MKKDateTimeUtil.addHours(7).toDateTimeString());
		assertEquals(MKKDateTimeUtil.addMinutes(new MKKDateTime(), 6).toDateTimeString(), MKKDateTimeUtil.addMinutes(6).toDateTimeString());
		assertEquals(MKKDateTimeUtil.addSeconds(new MKKDateTime(), 3).toDateTimeString(), MKKDateTimeUtil.addSeconds(3).toDateTimeString());

		MKKDateTime time1 = new MKKDateTime(13, 15, 40, 0);
		assertEquals(new MKKDateTime(20, 15, 40, 0).toTimeString(), MKKDateTimeUtil.addHours(time1, 7).toTimeString());
		assertEquals(new MKKDateTime(13, 21, 40, 0).toTimeString(), MKKDateTimeUtil.addMinutes(time1, 6).toTimeString());
		assertEquals(new MKKDateTime(13, 15, 43, 0).toTimeString(), MKKDateTimeUtil.addSeconds(time1, 3).toTimeString());

		MKKDateTime time2 = new MKKDateTime(13, 15, 40, 0);
		assertEquals(new MKKDateTime(02, 15, 40, 0).toTimeString(), MKKDateTimeUtil.addHours(time2, 13).toTimeString());
		assertEquals(new MKKDateTime(14, 30, 40, 0).toTimeString(), MKKDateTimeUtil.addMinutes(time2, 75).toTimeString());
		assertEquals(new MKKDateTime(13, 17, 00, 0).toTimeString(), MKKDateTimeUtil.addSeconds(time2, 80).toTimeString());
	}

	@Test
	public void testDateComparisonOperations() throws Exception {
		MKKDateTime today = new MKKDateTime();
		assertTrue(MKKDateTimeUtil.isAfterDate(today, MKKDateTimeUtil.addDays(today, -3)));
		assertFalse(MKKDateTimeUtil.isAfterDate(today, MKKDateTimeUtil.addDays(today, 3)));

		assertTrue(MKKDateTimeUtil.isBeforeDate(today, MKKDateTimeUtil.addDays(today, 6)));
		assertFalse(MKKDateTimeUtil.isBeforeDate(today, MKKDateTimeUtil.addDays(today, -6)));

		assertTrue(MKKDateTimeUtil.isBetweenDate(today, MKKDateTimeUtil.addDays(today, -3), MKKDateTimeUtil.addDays(today, 6)));
		assertFalse(MKKDateTimeUtil.isBetweenDate(new MKKDateTime(2015, 7, 16), new MKKDateTime(2015, 7, 16), new MKKDateTime(2015, 7, 16)));

		MKKDateTime dateTime = new MKKDateTime(2015, 7, 9);
		assertTrue(MKKDateTimeUtil.isAfterDate(dateTime, new MKKDateTime(2015, 5, 9)));
		assertFalse(MKKDateTimeUtil.isAfterDate(dateTime, new MKKDateTime(2015, 7, 15)));

		assertTrue(MKKDateTimeUtil.isBeforeDate(dateTime, new MKKDateTime(2015, 8, 9)));
		assertFalse(MKKDateTimeUtil.isBeforeDate(dateTime, new MKKDateTime(2015, 7, 5)));

		assertTrue(MKKDateTimeUtil.isBetweenDate(dateTime, new MKKDateTime(2015, 7, 5), new MKKDateTime(2015, 7, 19)));
		assertFalse(MKKDateTimeUtil.isBetweenDate(dateTime, new MKKDateTime(2015, 7, 1), new MKKDateTime(2015, 7, 8)));

		assertTrue(MKKDateTimeUtil.isBetweenOrEqualDate(dateTime, new MKKDateTime(2015, 7, 9), new MKKDateTime(2015, 7, 10)));
		assertTrue(MKKDateTimeUtil.isBetweenOrEqualDate(dateTime, new MKKDateTime(2015, 7, 8), new MKKDateTime(2015, 7, 9)));

		assertTrue(MKKDateTimeUtil.isEqualsDate(new MKKDateTime(true), new MKKDateTime(true)));
		assertTrue(MKKDateTimeUtil.isEqualsDate(new MKKDateTime(2015, 5, 12), new MKKDateTime(2015, 5, 12)));
		assertFalse(MKKDateTimeUtil.isEqualsDate(new MKKDateTime(2015, 5, 12), new MKKDateTime(2015, 5, 13)));
		assertFalse(MKKDateTimeUtil.isEqualsDate(new MKKDateTime(2015, 5, 12), new MKKDateTime(2015, 3, 12)));
		assertFalse(MKKDateTimeUtil.isEqualsDate(new MKKDateTime(2015, 5, 12), new MKKDateTime(2016, 5, 12)));

		assertTrue(MKKDateTimeUtil.isLessThanOrEqualToDate(new MKKDateTime(2015, 5, 12), new MKKDateTime(2015, 5, 12)));
		assertTrue(MKKDateTimeUtil.isLessThanOrEqualToDate(new MKKDateTime(2015, 5, 12), new MKKDateTime(2015, 5, 15)));
		assertFalse(MKKDateTimeUtil.isLessThanOrEqualToDate(new MKKDateTime(2015, 5, 12), new MKKDateTime(2015, 5, 7)));

		assertTrue(MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(2015, 5, 12), new MKKDateTime(2015, 5, 12)));
		assertTrue(MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(2015, 5, 12), new MKKDateTime(2015, 5, 8)));
		assertFalse(MKKDateTimeUtil.isGreaterThanOrEqualToDate(new MKKDateTime(2015, 5, 12), new MKKDateTime(2015, 5, 19)));
	}

	@Test
	public void testTimeComparisonOperations() throws Exception {
		MKKDateTime now = new MKKDateTime();
		assertTrue(MKKDateTimeUtil.isAfterTime(now, MKKDateTimeUtil.addHours(now, -3)));
		assertFalse(MKKDateTimeUtil.isAfterTime(now, MKKDateTimeUtil.addHours(now, 3)));

		assertTrue(MKKDateTimeUtil.isBeforeTime(now, MKKDateTimeUtil.addHours(now, 6)));
		assertFalse(MKKDateTimeUtil.isBeforeTime(now, MKKDateTimeUtil.addHours(now, -6)));

		assertTrue(MKKDateTimeUtil.isBetweenTime(now, MKKDateTimeUtil.addHours(now, -3), MKKDateTimeUtil.addHours(now, 6)));

		MKKDateTime time = new MKKDateTime(14, 7, 9, 0);
		assertTrue(MKKDateTimeUtil.isAfterTime(time, new MKKDateTime(14, 1, 50, 0)));
		assertFalse(MKKDateTimeUtil.isAfterTime(time, new MKKDateTime(15, 7, 5, 0)));

		assertTrue(MKKDateTimeUtil.isBeforeTime(time, new MKKDateTime(14, 8, 10, 0)));
		assertFalse(MKKDateTimeUtil.isBeforeTime(time, new MKKDateTime(14, 5, 5, 0)));

		assertTrue(MKKDateTimeUtil.isBetweenTime(time, new MKKDateTime(14, 5, 5, 0), new MKKDateTime(14, 8, 5, 0)));

		assertTrue(MKKDateTimeUtil.isEqualsTime(new MKKDateTime(false), new MKKDateTime(false)));
		assertTrue(MKKDateTimeUtil.isEqualsTime(new MKKDateTime(14, 5, 5, 0), new MKKDateTime(14, 5, 5, 0)));
		assertFalse(MKKDateTimeUtil.isEqualsTime(new MKKDateTime(14, 5, 5, 0), new MKKDateTime(15, 5, 5, 0)));
		assertFalse(MKKDateTimeUtil.isEqualsTime(new MKKDateTime(14, 5, 5, 0), new MKKDateTime(14, 7, 5, 0)));
		assertFalse(MKKDateTimeUtil.isEqualsTime(new MKKDateTime(14, 5, 5, 0), new MKKDateTime(14, 5, 9, 0)));
	}

	@Test
	public void testGeneralUsageUtilOperations() throws Exception {
		assertEquals(28, MKKDateTimeUtil.getMaxDayOfMonthValue(new MKKDateTime(2015, 2, 20)));
		assertEquals(29, MKKDateTimeUtil.getMaxDayOfMonthValue(new MKKDateTime(2016, 2, 20)));
		assertEquals(30, MKKDateTimeUtil.getMaxDayOfMonthValue(new MKKDateTime(2020, 9, 15)));
		assertEquals(31, MKKDateTimeUtil.getMaxDayOfMonthValue(new MKKDateTime(2020, 10, 14)));
		
		assertEquals("'20150105','20150131','20150228','20150331','20150430','20150531','20150630','20150731','20150831','20150905'", MKKDateTimeUtil.getDaysofMonth("20150105", "20150905"));

		assertEquals(12, MKKDateTimeUtil.getTotalDaysBetweenTwoDate(new MKKDateTime(2015, 10, 13), new MKKDateTime(2015, 10, 25)));

		assertEquals(new MKKDateTime(2019, 5, 2).getTime(), MKKDateTimeUtil.formatDIBSDate("020519"));
		assertEquals(new MKKDateTime(2019, 8, 9).getTime(), MKKDateTimeUtil.formatDIBSDateEMKT("09.08.2019"));
		assertEquals(new MKKDateTime(2019, 8, 9).getTime(), MKKDateTimeUtil.formatDIBSDateEMKT("09/08/2019"));
		
		
		Date date1 = MKKDateTimeUtil.parseMKKDateTimeDashFormattedString("2020-10-14 19:05:15");
		Date date2 = MKKDateTimeUtil.parseMKKDateTimeDashFormattedString("2020-10-14 20:07:15");
		assertTrue(MKKDateTimeUtil.compareTwoDatesWithoutTime(date1, date2));
		
		Date date3 = MKKDateTimeUtil.parseMKKDateTimeDashFormattedString("2020-10-10 19:05:15");
		Date date4 = MKKDateTimeUtil.parseMKKDateTimeDashFormattedString("2020-10-14 20:07:15");
		assertFalse(MKKDateTimeUtil.compareTwoDatesWithoutTime(date3, date4));
	}

	@Test
	public void testFormatToday(){
		assertEquals(DateUtils.truncate(new Date(), Calendar.DATE), new MKKDateTime(true).getTime());

		assertEquals(MKKDateTimeUtil.formatAsDateTimeSlash(new Date()), MKKDateTimeUtil.formatAsDateTimeSlash());
		assertEquals(MKKDateTimeUtil.formatAsMKKDateWithHourMinute(new Date()), MKKDateTimeUtil.formatAsMKKDateWithHourMinute());
		assertEquals(MKKDateTimeUtil.formatAsDayMonthShortYear(new Date()), MKKDateTimeUtil.formatAsDayMonthShortYear());
		assertEquals(MKKDateTimeUtil.formatAsDateDot(new Date()), MKKDateTimeUtil.formatAsDateDot());
		assertEquals(MKKDateTimeUtil.formatAsTime(new Date()), MKKDateTimeUtil.formatAsTime());
		assertEquals(MKKDateTimeUtil.formatAsYearMonth(new Date()), MKKDateTimeUtil.formatAsYearMonth());
		assertEquals(MKKDateTimeUtil.formatAsDateTimeDot(new Date()), MKKDateTimeUtil.formatAsDateTimeDot());
	}

	@Test
	public void testFormatSpecialDay() throws Exception {
		String dateStr = "2020-10-14 19:05:15"; //  yyyy-MM-dd HH:mm:ss
		Date date = MKKDateTimeUtil.parseMKKDateTimeDashFormattedString(dateStr);
		assertEquals("14/10/2020 19:05:15", MKKDateTimeUtil.formatAsDateTimeSlash(date)); // dd/MM/yyyy HH:mm:ss
		assertEquals("202010141905", MKKDateTimeUtil.formatAsMKKDateWithHourMinute(date)); // yyyyMMddHHmm
		assertEquals("141020", MKKDateTimeUtil.formatAsDayMonthShortYear(date)); // ddMMyy
		assertEquals("14.10.2020", MKKDateTimeUtil.formatAsDateDot(date)); // dd.MM.yyyy
		assertEquals("190515", MKKDateTimeUtil.formatAsTime(date)); // HHmmss
		assertEquals("202010", MKKDateTimeUtil.formatAsYearMonth(date)); // yyyyMM
		assertEquals("14.10.2020 19:05:15", MKKDateTimeUtil.formatAsDateTimeDot(date)); // dd.MM.yyyy HH:mm:ss
	}
	
	@Test(expected = RuntimeException.class)
	public void testGotExceptionOperations() throws Exception {
		assertEquals(new MKKDateTime(2019, 5, 2).getTime(), MKKDateTimeUtil.formatDIBSDate("02052019"));
		assertEquals(new MKKDateTime(2019, 8, 9).getTime(), MKKDateTimeUtil.formatDIBSDateEMKT("09082019"));
	}
	
	@Test
	public void testValidateDate() {
		assertFalse(MKKDateTimeUtil.validateDate("20201210", MKKDateTimeFormat.Date));
		assertFalse(MKKDateTimeUtil.validateDate("20201014", MKKDateTimeFormat.Date_Dash));
		assertFalse(MKKDateTimeUtil.validateDate("10102020", MKKDateTimeFormat.getMKKDateTimeFormat("yyyyMMdd")));
		assertFalse(MKKDateTimeUtil.validateDate("20201014", MKKDateTimeFormat.getMKKDateTimeFormat("dd-MM-yyyy")));

		assertTrue(MKKDateTimeUtil.validateDate("14102020", MKKDateTimeFormat.Date));
		assertTrue(MKKDateTimeUtil.validateDate("14-10-2020", MKKDateTimeFormat.Date_Dash));
		assertTrue(MKKDateTimeUtil.validateDate("20201014", MKKDateTimeFormat.getMKKDateTimeFormat("yyyyMMdd")));
		assertTrue(MKKDateTimeUtil.validateDate("14-10-2020", MKKDateTimeFormat.getMKKDateTimeFormat("dd-MM-yyyy")));
	}
	
	@Test
	@Ignore
	// "Change and test"
	public void testOnlyToday() throws Exception {
		// Change if year is not 2020  ! Otherwise test will be fail
		assertEquals(new MKKDateTime("20200930"), MKKDateTimeUtil.getLastDateOfMonth(9));
		
		// Change first param accourding to testing date ! Otherwise test will be fail
		assertEquals(new MKKDateTime("20200930"), MKKDateTimeUtil.getLastDateOfPreviousMonth());
	}
}