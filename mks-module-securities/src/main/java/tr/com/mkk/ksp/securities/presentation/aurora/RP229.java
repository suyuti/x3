/*
 * Created on 30.Mar.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author meroglu
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP229 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String mbrId = bagIn.get("VAR_MBR").toString();
		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder("");
		sqlStr.append("/*RP229 - KIYMET NEVİ BİLGİLERİ LOG RAPORU */ ");
		sqlStr.append("SELECT ");
		sqlStr.append("TO_CHAR(SNBS.CREATION_DATE,'DD/MM/YYYY') CREATION_DATE, MIC.MIC MIC, ISIN.ISIN ISIN, " +
				"DECODE(SNBS.NOM_BEARER, 'N','Nama','H','Hamiline','K','Karışık') NOM_BEARER, " +
				"TO_CHAR(SNBS.MIX_DATE,'DD/MM/YYYY') MIX_DATE, MBR_USER_ENTRY.MBR_USERCODE ENTRY_USER, " +
				"MBR_USER_APPROVE.MBR_USERCODE APPROVE_USER, SNBS.TRANSFORM_REF_NO REF_NO, SNBS.OP_STAT OP_STAT ");
		sqlStr.append("FROM SEC_NOM_BEARER_STATE SNBS, SEC_NOM_BEARER_ENTRIES SNBE, " +
				"ISINS_MICS ISINMIC, ISINS ISIN, MICS MIC, MESSAGES ENTRY_MESSAGE, " +
				"MESSAGES APPROVE_MESSAGE, MBR_USERS MBR_USER_ENTRY, MBR_USERS MBR_USER_APPROVE ");

		if (!mbrId.equals("")) {
			sqlStr.append(" ,MEMBERS mbr ");
		}

		sqlStr.append("WHERE ");
		sqlStr.append("SNBS.RECORD_STATUS = 'A' " +
				"AND SNBE.RECORD_STATUS(+) = 'A' " +
				"AND ISINMIC.RECORD_STATUS = 'A' " +
				"AND ISIN.RECORD_STATUS = 'A' " +
				"AND MIC.RECORD_STATUS = 'A' " +
				"AND ENTRY_MESSAGE.RECORD_STATUS(+) = 'A' " +
				"AND APPROVE_MESSAGE.RECORD_STATUS(+) = 'A' " +
				"AND MBR_USER_ENTRY.RECORD_STATUS(+) = 'A' " +
				"AND MBR_USER_APPROVE.RECORD_STATUS(+) = 'A' " +
				"AND SNBS.SEC_NOMBEARER_OID = SNBE.OBJID(+) " +
				"AND SNBE.ENTRY_MSG_ID_OID = ENTRY_MESSAGE.OBJID(+) " +
				"AND ENTRY_MESSAGE.SDR_USERCODE_OID = MBR_USER_ENTRY.OBJID(+) " +
				"AND SNBE.APPROVE_MSG_ID_OID = APPROVE_MESSAGE.OBJID(+) " +
				"AND APPROVE_MESSAGE.SDR_USERCODE_OID = MBR_USER_APPROVE.OBJID(+) " +
				"AND SNBS.ISIN_MIC_OID = ISINMIC.OBJID " +
				"AND ISINMIC.ISIN_OID = ISIN.OBJID " +
				"AND ISINMIC.MIC_OID = MIC.OBJID ");

		if (!mbrId.equals("")) {
			sqlStr.append(" AND MBR.RECORD_STATUS='A' ");
			sqlStr.append(" AND ISIN.MBR_ID_OID=MBR.OBJID ");
			sqlStr.append(" AND MBR.MBR_ID = ? ");
			sqlSp.put("PARAMS", index, "-1", mbrId);
			index++;
		}

		if (bagIn.existsBagKey("DATE1") && !bagIn.get("DATE1").toString().equals("")) {
			sqlStr.append("AND TRUNC(SNBS.CREATION_DATE) >= TO_DATE( ?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DATE1").toString());
			index++;
		}
		if (bagIn.existsBagKey("DATE2") && !bagIn.get("DATE2").toString().equals("")) {
			sqlStr.append("AND TRUNC(SNBS.CREATION_DATE) <= TO_DATE( ?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DATE2").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			sqlStr.append("AND ISIN.ISIN = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}
		if (bagIn.existsBagKey("NOMBEARER") && !bagIn.get("NOMBEARER").toString().equals("")) {
			sqlStr.append("AND SNBS.NOM_BEARER = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("NOMBEARER").toString());
			index++;
		}
		if (bagIn.existsBagKey("OP_STAT") && !bagIn.get("OP_STAT").toString().equals("")) {
			sqlStr.append("AND SNBS.OP_STAT = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("OP_STAT").toString());
			index++;
		}
		sqlStr.append("ORDER BY ISIN.ISIN ASC, SNBS.CREATION_DATE DESC ");

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}
}
