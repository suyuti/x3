package tr.com.mkk.ksp.management;

import java.math.BigDecimal;

import org.testng.annotations.Test;

import junit.framework.TestCase;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.base.SPX;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.util.SPUtil;

public class SPUtilTest extends TestCase {

	@Test
	public void testConvert2SP() throws KSPException {
		SPX spx = new SPX();
		spx.setServiceName(MksServiceEnum.ACCESS_CONTROL_ADD_LOGIN_RECORD.toString());

		String listKey = "STR_LIST_KEY";
		String stringKey = "STRING_KEY";
		String bigDecimalKey = "BIGDECIMAL_KEY";
		String dateKey = "DATE_KEY";
		String booleanKey = "BOOLEAN_KEY";
		String columnDateKey = "COL_DATE_KEY";
		String columnBooleanKey = "COL_BOOLEAN_KEY";
		String columnStringKey = "COL_STRING_KEY";
		String columnBigdecimalKey = "COL_BIGDECIMAL_KEY";

		String strVal_1 = "STR_VAL1";
		BigDecimal bdVal_1 = new BigDecimal("15000");
		String dateVal_1 = new MKKDateTime(2020, 1, 9).toDateString();
		boolean bolVal_1 = true;

		String strVal_2 = "STR_VAL2";
		BigDecimal bdVal_2 = new BigDecimal("25000");
		String dateVal_2 = new MKKDateTime(2020, 1, 10).toDateString();
		boolean bolVal_2 = false;

		spx.put(stringKey, strVal_1);
		spx.put(bigDecimalKey, bdVal_1);
		spx.put(dateKey, dateVal_1.toString());
		spx.put(booleanKey, bolVal_1);

		spx.put(listKey, 0, columnStringKey, strVal_1);
		spx.put(listKey, 0, columnDateKey, dateVal_1);
		spx.put(listKey, 0, columnBigdecimalKey, bdVal_1);
		spx.put(listKey, 0, columnBooleanKey, bolVal_1);

		spx.put(listKey, 1, columnStringKey, strVal_2);
		spx.put(listKey, 1, columnDateKey, dateVal_2);
		spx.put(listKey, 1, columnBigdecimalKey, bdVal_2);
		spx.put(listKey, 1, columnBooleanKey, bolVal_2);
		
		SP sp = SPUtil.convert2SP(spx);

		assertEquals(sp.getServiceName(), spx.getServiceName());

		assertEquals(sp.getAsString(stringKey), spx.getAsString(stringKey));
		assertEquals(new MKKDateTime(sp.getAsString(dateKey)).toDateString(), new MKKDateTime(spx.getAsString(dateKey)).toDateString());
		assertEquals(sp.get(booleanKey).toBoolean(), spx.getAsBoolean(booleanKey));
		assertEquals(sp.get(bigDecimalKey).toBigDecimal(), spx.getAsBigdecimal(bigDecimalKey));

		assertEquals(sp.getAsString(listKey, 0, columnStringKey), spx.getAsString(listKey, 0, columnStringKey));
		assertEquals(new MKKDateTime(sp.getAsString(listKey, 0, columnDateKey)).toDateString(), new MKKDateTime(spx.getAsString(listKey, 0, columnDateKey)).toDateString());
		assertEquals(sp.get(listKey, 0, columnBigdecimalKey).toBigDecimal(), spx.getAsBigdecimal(listKey, 0, columnBigdecimalKey));
		assertEquals(sp.get(listKey, 0, columnBooleanKey).toBoolean(), spx.getAsBoolean(listKey, 0, columnBooleanKey));

		assertEquals(sp.getAsString(listKey, 1, columnStringKey), spx.getAsString(listKey, 1, columnStringKey));
		assertEquals(new MKKDateTime(sp.getAsString(listKey, 1, columnDateKey)).toDateString(), new MKKDateTime(spx.getAsString(listKey, 1, columnDateKey)).toDateString());
		assertEquals(sp.get(listKey, 1, columnBigdecimalKey).toBigDecimal(), spx.getAsBigdecimal(listKey, 1, columnBigdecimalKey));
		assertEquals(sp.get(listKey, 1, columnBooleanKey).toBoolean(), spx.getAsBoolean(listKey, 1, columnBooleanKey));
	}

	public void testConvert2SPX() throws KSPException {
		SP sp = new SP();
		sp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ADD_LOGIN_RECORD);

		String listKey = "STR_LIST_KEY";
		String stringKey = "STRING_KEY";
		String bigDecimalKey = "BIGDECIMAL_KEY";
		String dateKey = "DATE_KEY";
		String booleanKey = "BOOLEAN_KEY";
		String columnDateKey = "COL_DATE_KEY";
		String columnBooleanKey = "COL_BOOLEAN_KEY";
		String columnStringKey = "COL_STRING_KEY";
		String columnBigdecimalKey = "COL_BIGDECIMAL_KEY";

		String strVal_1 = "STR_VAL1";
		BigDecimal bdVal_1 = new BigDecimal("15000");
		String dateVal_1 = new MKKDateTime(2020, 1, 9).toDateString();
		boolean bolVal_1 = true;

		String strVal_2 = "STR_VAL2";
		BigDecimal bdVal_2 = new BigDecimal("25000");
		String dateVal_2 = new MKKDateTime(2020, 1, 10).toDateString();
		boolean bolVal_2 = false;

		sp.put(stringKey, strVal_1);
		sp.put(bigDecimalKey, bdVal_1);
		sp.put(dateKey, dateVal_1.toString());
		sp.put(booleanKey, bolVal_1);

		sp.put(listKey, 0, columnStringKey, strVal_1);
		sp.put(listKey, 0, columnDateKey, dateVal_1);
		sp.put(listKey, 0, columnBigdecimalKey, bdVal_1);
		sp.put(listKey, 0, columnBooleanKey, bolVal_1);

		sp.put(listKey, 1, columnStringKey, strVal_2);
		sp.put(listKey, 1, columnDateKey, dateVal_2);
		sp.put(listKey, 1, columnBigdecimalKey, bdVal_2);
		sp.put(listKey, 1, columnBooleanKey, bolVal_2);

		SPX spx = SPUtil.convert2SPX(sp);

		assertEquals(sp.getAsString(stringKey), spx.getAsString(stringKey));
		assertEquals(new MKKDateTime(sp.getAsString(dateKey)).toDateString(), new MKKDateTime(spx.getAsString(dateKey)).toDateString());
		assertEquals(sp.get(booleanKey).toBoolean(), spx.getAsBoolean(booleanKey));
		assertEquals(sp.get(bigDecimalKey).toBigDecimal(), spx.getAsBigdecimal(bigDecimalKey));

		assertEquals(sp.getAsString(listKey, 0, columnStringKey), spx.getAsString(listKey, 0, columnStringKey));
		assertEquals(new MKKDateTime(sp.getAsString(listKey, 0, columnDateKey)).toDateString(), new MKKDateTime(spx.getAsString(listKey, 0, columnDateKey)).toDateString());
		assertEquals(sp.get(listKey, 0, columnBigdecimalKey).toBigDecimal(), spx.getAsBigdecimal(listKey, 0, columnBigdecimalKey));
		assertEquals(sp.get(listKey, 0, columnBooleanKey).toBoolean(), spx.getAsBoolean(listKey, 0, columnBooleanKey));

		assertEquals(sp.getAsString(listKey, 1, columnStringKey), spx.getAsString(listKey, 1, columnStringKey));
		assertEquals(new MKKDateTime(sp.getAsString(listKey, 1, columnDateKey)).toDateString(), new MKKDateTime(spx.getAsString(listKey, 1, columnDateKey)).toDateString());
		assertEquals(sp.get(listKey, 1, columnBigdecimalKey).toBigDecimal(), spx.getAsBigdecimal(listKey, 1, columnBigdecimalKey));
		assertEquals(sp.get(listKey, 1, columnBooleanKey).toBoolean(), spx.getAsBoolean(listKey, 1, columnBooleanKey));
	}
}

