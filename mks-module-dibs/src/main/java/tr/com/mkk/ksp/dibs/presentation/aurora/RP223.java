/*
 * Created on 29.Kas.2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.dibs.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author meroglu
 *
 *         Stripli Kiymet Raporu
 */
public class RP223 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String sqlStr = "";
		SP sqlSp = new SP();
		int index = 0;
		sqlStr += "SELECT ISIN.ISIN AS ISIN, STRIPISIN.ISIN AS STRIP_ISIN, TO_CHAR(ISIN.VADESI,'DD/MM/YYYY') AS VADE " +
				"FROM ISINS ISIN, ISINS STRIPISIN, DIBS_DESC DIBSDESC " +
				"WHERE DIBSDESC.RECORD_STATUS = 'A' " +
				"AND ISIN.RECORD_STATUS = 'A' " +
				"AND STRIPISIN.RECORD_STATUS = 'A' " +
				"AND DIBSDESC.STRIP_ISIN_OID = STRIPISIN.OBJID " +
				"AND DIBSDESC.ISIN_OID = ISIN.OBJID ";

		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlStr += "AND ISIN.ISIN = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("STRIP_ISIN") && !bagIn.get("STRIP_ISIN").toString().equals("")) {
			sqlStr += "AND STRIPISIN.ISIN = ? ";
			sqlSp.put("PARAMS", index, "-1", bagIn.get("STRIP_ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("VADEFLAG") && bagIn.get("VADEFLAG").toString().equals("TRUE")) {
			sqlStr += "AND ISIN.VADESI > TO_DATE(?,'YYYYMMDD') ";
			sqlSp.put("PARAMS", index, "-1", new MKKDateTime(true).toDateString());
		}

		sqlStr += " ORDER BY ISIN.VADESI, STRIP_ISIN, ISIN";

		sqlSp.put("SQL_STR", sqlStr);

		return sqlSp;
	}

}
