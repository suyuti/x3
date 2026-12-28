/*
 * Created on 30.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP055 report.
 * 
 * @author Özlem Ataş
 */
public class RP163 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		if (bagIn.get("DATE1") == null || bagIn.get("DATE1").toString().trim().equals(""))
			ExceptionHandler.throwCSException("Tarih Aralığı boş bırakılamaz");

		if (bagIn.get("DATE2") == null || bagIn.get("DATE2").toString().trim().equals(""))
			ExceptionHandler.throwCSException("Tarih Aralığı boş bırakılamaz");

		SP sqlSp = new SP();
		int index = 0;

		// parametreler
		String isin1 = bagIn.get("ISIN1").toString();
		String isin2 = bagIn.get("ISIN2").toString();
		String date1 = bagIn.get("DATE1").toString();
		String date2 = bagIn.get("DATE2").toString();
		String secType = bagIn.get("SEC_TYPE").toString();
		StringBuilder sqlStr = new StringBuilder("");
		/*
		 * String sqlStr=""; SP sqlSp = new SP(); int index = 0;
		 */

		sqlStr.append(" /* RP163 Menkul Kıymet Fiyat Raporu */ ");
		sqlStr.append("SELECT ");
		sqlStr.append("TO_CHAR(SP.EXCH_PRICE_DATE,'DD/MM/YYYY') EXCH_PRICE_DATE, ");
		sqlStr.append("TO_CHAR(SP.ORIGINAL_PRICE_DATE,'DD/MM/YYYY') ORIGINAL_PRICE_DATE, ");
		sqlStr.append("M.MIC MIC, ");
		sqlStr.append("I.ISIN ISIN, ");
		sqlStr.append("CURR.CURR_CODE CURR_CODE, ");
		sqlStr.append("NVL(SP.WEIGHTED_AVG_PRICE,'0') WEIGHTED_AVG_PRICE, ");
		// sqlStr.append("SP.CLOSING_PRICE_S1 CLOSING_PRICE_S1, ");
		sqlStr.append("NVL(SP.CLOSING_PRICE_S2,'0') CLOSING_PRICE_S2, ");
		sqlStr.append("NVL(SP.DAILY_AVG_PRICE,'0') DAILY_AVG_PRICE ");

		sqlStr.append("FROM ");
		sqlStr.append("SECURITY_PRICES SP, ");
		sqlStr.append("ISINS_MICS IM, ");
		sqlStr.append("ISINS I, ");
		sqlStr.append("MICS M, ");
		sqlStr.append("CURRENCIES CURR ");
		// sqlStr.append("SEC_TYPES ST ");
		sqlStr.append("WHERE ");
		sqlStr.append("SP.ISIN_MIC_OID = IM.OBJID ");
		sqlStr.append("AND I.OBJID = IM.ISIN_OID ");
		sqlStr.append("AND M.OBJID = IM.MIC_OID ");
		sqlStr.append("AND CURR.OBJID = SP.CURR_CODE_OID ");
		// sqlStr.append("AND IM.CURR_CODE_OID = SP.CURR_CODE_OID ");
		sqlStr.append("AND I.RECORD_STATUS = 'A' ");
		sqlStr.append("AND IM.RECORD_STATUS = 'A' ");
		sqlStr.append("AND M.RECORD_STATUS = 'A' ");
		sqlStr.append("AND CURR.RECORD_STATUS = 'A' ");
		sqlStr.append("AND SP.RECORD_STATUS = 'A' ");

		if (!isin1.equals("")) {
			sqlStr.append(" AND I.ISIN >= ? ");
			sqlSp.put("PARAMS", index, "-1", isin1);
			index++;
		}
		if (!isin2.equals("")) {
			sqlStr.append(" AND I.ISIN <= ? ");
			sqlSp.put("PARAMS", index, "-1", isin2);
			index++;
		}
		if (!date1.equals("")) {
			sqlStr.append(" AND SP.EXCH_PRICE_DATE >= TO_DATE( ?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", date1);
			index++;
		}
		if (!date2.equals("")) {
			sqlStr.append(" AND SP.EXCH_PRICE_DATE <= TO_DATE( ?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", date2);
			index++;
		}
		if (!secType.equals("")) {
			sqlStr.append(" AND I.DET_CLASS_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", secType);
			index++;
		}

		sqlStr.append(" ORDER BY SP.EXCH_PRICE_DATE DESC, I.ISIN ASC");

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}
}
