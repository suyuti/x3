package tr.com.mkk.ksp.common.util;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import java.util.Date;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;

public class MkkDateTimeTest {

	@BeforeClass
	public void setUp() throws Exception {
	}

	@AfterClass
	public void tearDown() throws Exception {
	}

	@Test
	public void testDateConstructors() throws Exception {
		String today = MKKDateTimeUtil.formatAsMKKDate(new Date());
		String marchEight = "20150308";

		// public MKKDateTime(boolean isDate)
		MKKDateTime byBooleanConstructor = new MKKDateTime(true);
		assertNotNull(byBooleanConstructor);
		assertEquals(today, byBooleanConstructor.toString());

		// public MKKDateTime(Date date)
		MKKDateTime byDateConstructor = new MKKDateTime(new Date());
		assertNotNull(byDateConstructor);
		assertEquals(today, byDateConstructor.toString());

		// public MKKDateTime(int year, int month, int day)
		MKKDateTime byFieldConstructor = new MKKDateTime(2015, 3, 8);
		assertNotNull(byFieldConstructor);
		assertEquals(marchEight, byFieldConstructor.toString());

		// public MKKDateTime(String dateTime) throws KSPException
		MKKDateTime byStringConstructor = new MKKDateTime(marchEight);
		assertNotNull(byStringConstructor);
		assertEquals(marchEight, byStringConstructor.toString());
	}

	@Test
	public void testTimeConstructors() throws Exception {
		String thatTime = "132540";

		// public MKKDateTime(boolean isDate)
		MKKDateTime byBooleanConstructor = new MKKDateTime(false);
		assertNotNull(byBooleanConstructor);
		assertEquals(MKKDateTimeUtil.formatAsTime(new Date()), byBooleanConstructor.toString());

		// public MKKDateTime (int hour, int minute, int second, int millis)
		MKKDateTime byFieldConstructor = new MKKDateTime(13, 25, 40, 0);
		assertNotNull(byFieldConstructor);
		assertEquals(thatTime, byFieldConstructor.toString());

		// public MKKDateTime(String dateTime) throws KSPException
		MKKDateTime byStringConstructor = new MKKDateTime(thatTime);
		assertNotNull(byStringConstructor);
		assertEquals(thatTime, byStringConstructor.toString());

		String hourMinute = "1325";

		// public MKKDateTime (int hour, int minute, int second, int millis)
		MKKDateTime byFieldConstructorHourMinute = new MKKDateTime(13, 25, 0, 0);
		assertNotNull(byFieldConstructorHourMinute);
		assertEquals("132500", byFieldConstructorHourMinute.toString());

		// public MKKDateTime(String dateTime) throws KSPException
		MKKDateTime byStringConstructorHourMinute = new MKKDateTime(hourMinute);
		assertNotNull(byStringConstructorHourMinute);
		assertEquals("132500", byStringConstructorHourMinute.toString());
	}

	// KSPException init olurken cache leri yüklemek istiyor ve RuntimeException alıyor. Testler esnasında KPSException vermek yerine hata mesajı loga yazdırılabilir.
	@Test(expectedExceptions = { KSPException.class, RuntimeException.class })
	public void testInvalidDate() throws Exception {
		String invalidYear = "22990405";
		new MKKDateTime(invalidYear);

		String invalidMonth = "20151420";
		new MKKDateTime(invalidMonth);

		String invalidDay = "20151035";
		new MKKDateTime(invalidDay);
	}

	// KSPException init olurken cache leri yüklemek istiyor ve RuntimeException alıyor. Testler esnasında KPSException vermek yerine hata mesajı loga yazdırılabilir.
	@Test(expectedExceptions = { KSPException.class, RuntimeException.class })
	public void testInvalidTime() throws Exception {
		String invalidHour = "271500";
		new MKKDateTime(invalidHour);

		String invalidMinute = "207510";
		new MKKDateTime(invalidMinute);

		String invalidSecond = "202575";
		new MKKDateTime(invalidSecond);
	}

	@Test
	public void testGetterMethods() throws Exception {
		String marchEight = "20150308";
		MKKDateTime marchEightDate = new MKKDateTime(marchEight);
		assertNotNull(marchEightDate);
		assertEquals(2015, marchEightDate.getYear());
		assertEquals(3, marchEightDate.getMonth());
		assertEquals(8, marchEightDate.getDay());
		assertEquals(7, marchEightDate.getDayOfWeek());

		String nowStr = "1654";
		MKKDateTime hourMinute = new MKKDateTime(nowStr);
		assertNotNull(hourMinute);
		assertEquals(16, hourMinute.getHour());
		assertEquals(54, hourMinute.getMinute());
		assertEquals(0, hourMinute.getSecond());

		String nowStr1 = "165430";
		MKKDateTime nowTime = new MKKDateTime(nowStr1);
		assertNotNull(nowTime);
		assertEquals(16, nowTime.getHour());
		assertEquals(54, nowTime.getMinute());
		assertEquals(30, nowTime.getSecond());
	}

	@Test
	public void testIsHoliday() throws Exception {
		String saturday = "20151003";
		MKKDateTime date = new MKKDateTime(saturday);
		assertTrue(date.isWeekEnd());
		assertTrue(date.isHoliday());
		assertFalse(MKKDateTimeUtil.addDays(date, 2).isHoliday());
		assertFalse(MKKDateTimeUtil.addDays(date, 2).isWeekEnd());
	}

	@Test
	public void testToString() throws Exception {
		String marchEight = "20150308";
		MKKDateTime marchEightDate = new MKKDateTime(marchEight);
		assertNotNull(marchEightDate);
		assertEquals("20150308", marchEightDate.toString());
		assertEquals("20150308", marchEightDate.toDateString());
		assertEquals("08-03-2015", marchEightDate.toDateString("-"));
		assertEquals("2015-03-08", marchEightDate.toDateStringAs("-"));
		assertEquals("2015/03/08", marchEightDate.toFormatedString(MKKDateTimeFormat.MKKDate_Slash));

		String hourMinuteStr = "1654";
		MKKDateTime hourMinute = new MKKDateTime(hourMinuteStr);
		assertNotNull(hourMinute);
		assertEquals("165400", hourMinute.toString());
		assertEquals("165400", hourMinute.toTimeString());
		assertEquals("16:54:00", hourMinute.toTimeString(":"));

		String timeStr = "165435";
		MKKDateTime now = new MKKDateTime(timeStr);
		assertNotNull(now);
		assertEquals("165435", now.toString());
		assertEquals("165435", now.toTimeString());
		assertEquals("16:54:35", now.toTimeString(":"));
	}

	@Test
	public void testEquals() throws Exception {
		String date1Str = "20150308";

		MKKDateTime date1 = new MKKDateTime(date1Str);
		MKKDateTime date2 = new MKKDateTime(2015, 3, 8);
		assertTrue(date1.equals(date2));

		MKKDateTime date3 = new MKKDateTime(2015, 8, 3);
		assertFalse(date1.equals(date3));

		assertFalse(date1.equals(MKKDateTimeUtil.addDays(date1, 3)));

		String time1Str = "1654";
		MKKDateTime time1 = new MKKDateTime(time1Str);
		String time2Str = "165400";
		MKKDateTime time2 = new MKKDateTime(time2Str);
		assertTrue(time1.equals(time2));

		MKKDateTime date = new MKKDateTime(true);
		MKKDateTime time = new MKKDateTime(false);
		assertFalse(date.equals(time));
	}
}