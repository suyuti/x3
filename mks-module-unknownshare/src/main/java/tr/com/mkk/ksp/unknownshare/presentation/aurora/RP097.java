
package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author osari
 * 
 *         Preferences - Java - Code Style - Code Templates
 */
public class RP097 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sqlStr = new StringBuilder("SELECT  /* RP097 Kıymet Teslim Formu Raporu */ " +
				"TO_CHAR(SDE.UPDATE_DATE,'DD/MM/YYYY') TARIH, " +
				"MBRS.MBR_ID KURUM, " +
				"AIM.MBR_ACC_NO HESAP, " +
				"ISNS.ISIN ISIN, " +
				"ISNS.ISIN_DESC ISIN_ACIKLAMA, " +
				"SAD.ADD_DEF_CODE EK_TANIM, " +
				"SAD.ADD_DEF_DESC EK_TANIM_ACIKLAMA, " +
				"SDE.SERIES TERTIP, " +
				"SDE.SERIES_GROUP SERI, " +
				"SDE.NOMINEE_BEARER HN, " +
				"SDE.PREEMPTIVE_COUPONNO YENI_PAY, " +
				"SDE.DIVIDENT_COUPONNO TEMETTU, " +
				"SDE.KUPUR KUPUR, " +
				"SDE.START_SERIALNO BAS_SERI_NO, " +
				"SDE.END_SERIALNO BIT_SERI_NO, " +
		        "DECODE (CUR.CURR_CODE,'TRL',   (SDE.KUPUR * (SDE.END_SERIALNO - SDE.START_SERIALNO + 1))/ 1000000, SDE.KUPUR * (SDE.END_SERIALNO - SDE.START_SERIALNO + 1)) ADET1, "
				+
				"DECODE (CUR.CURR_CODE,'TRL',   (SDE.KUPUR * (SDE.END_SERIALNO - SDE.START_SERIALNO + 1))/ 1000000, SDE.KUPUR * (SDE.END_SERIALNO - SDE.START_SERIALNO + 1)) ADET, "
				+
				"SDE.DEMAT_REF_NO REFNO, " +
				"CUR.CURR_CODE CURR_CODE, " +
				"SDE.OP_STAT OP_STAT, " +
				"MBRS.TITLE MBR_TITLE,  " +
				"TO_CHAR(SDE.END_SERIALNO - SDE.START_SERIALNO +1) SERTIFIKA_ADEDI " +
				"FROM  " +
				"MEMBERS MBRS, " +
				"SEC_DEMATERIAL_ENTRIES SDE, " +
				"ACCS_IN_MBRS AIM, " +
				"MICS MCS, " +
				"ISINS ISNS, " +
				"SEC_ADDITIONAL_DEFS SAD, " +
				"ISINS_MICS IM, " +
				"CURRENCIES CUR " +
				"WHERE " +
				"SDE.RECORD_STATUS='A' " +
				"AND MBRS.RECORD_STATUS='A' " +
				"AND AIM.RECORD_STATUS='A' " +
				"AND MCS.RECORD_STATUS='A' " +
				"AND ISNS.RECORD_STATUS='A' " +
				"AND SAD.RECORD_STATUS='A' " +
				"AND IM.RECORD_STATUS='A' " +
				"AND CUR.RECORD_STATUS='A' " +
				"AND AIM.CSD_ACC_ID_OID = SDE.INV_ACC_NO_OID " +
				"AND AIM.MBR_ID_OID = MBRS.OBJID " +
				"AND SDE.ISIN_MIC_OID=IM.OBJID  " +
				"AND IM.ISIN_OID=ISNS.OBJID  " +
				"AND IM.MIC_OID=MCS.OBJID  " +
				"AND SDE.ADD_DEF_CODE_OID=SAD.OBJID " +
				"AND SDE.CURR_CODE_OID=CUR.OBJID ");

		if (!bagIn.get("MBR_ID").toString().equals(""))
			sqlStr.append("AND MBRS.MBR_ID =? ");

		if (!bagIn.get("MBR_ACC_NO").toString().equals(""))
			sqlStr.append("AND AIM.MBR_ACC_NO =? ");

		if (!bagIn.get("ISIN").toString().equals(""))
			sqlStr.append("AND ISNS.ISIN =? ");

		if (!bagIn.get("ADD_DEF_CODE").toString().equals(""))
			sqlStr.append("AND SAD.ADD_DEF_CODE =? ");

		if (!bagIn.get("OP_STAT").toString().equals("")) {
			String[] opstatArray = bagIn.get("OP_STAT").toString().split(",");
			sqlStr.append("AND ( ");
			for (int i = 0; i < opstatArray.length; i++) {
				sqlStr.append(" SDE.OP_STAT = ? ");
				if (i != (opstatArray.length - 1))
					sqlStr.append(" OR ");
			}
			sqlStr.append(" ) ");
		}

		if (!bagIn.get("DEMAT_REF_NO").toString().equals(""))
			sqlStr.append("AND SDE.DEMAT_REF_NO =? ");

		if (!bagIn.get("CREATION_DATE_START").toString().equals(""))
			sqlStr.append("AND SDE.UPDATE_DATE =TO_DATE(?,'YYYYMMDD') ");

		if (bagIn.existsBagKey("EXTRA"))
			if (!bagIn.get("EXTRA").toString().equals(""))
				sqlStr.append("AND SDE.DEMAT_REF_NO IN (" + bagIn.get("EXTRA").toString() + ") ");

		sqlStr.append("GROUP BY  " +
				"TO_CHAR(SDE.UPDATE_DATE,'DD/MM/YYYY'), " +
				"MBRS.MBR_ID, " +
				"AIM.MBR_ACC_NO, " +
				"ISNS.ISIN, " +
				"ISNS.ISIN_DESC, " +
				"SAD.ADD_DEF_CODE, " +
				"SAD.ADD_DEF_DESC, " +
				"SDE.SERIES, " +
				"SDE.SERIES_GROUP, " +
				"SDE.NOMINEE_BEARER, " +
				"SDE.PREEMPTIVE_COUPONNO, " +
				"SDE.DIVIDENT_COUPONNO, " +
				"SDE.KUPUR, " +
				"SDE.START_SERIALNO, " +
				"SDE.END_SERIALNO, " +
				"SDE.AMOUNT, " +
				"SDE.DEMAT_REF_NO, " +
				"CUR.CURR_CODE, " +
				"SDE.OP_STAT, " +
				"MBRS.TITLE " +
				"ORDER BY " +
				"SDE.KUPUR, " +
				"TO_NUMBER(SDE.SERIES), " +
				"SDE.START_SERIALNO ");

		if (!bagIn.get("MBR_ID").toString().equals(""))
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());

		if (!bagIn.get("MBR_ACC_NO").toString().equals(""))
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_ACC_NO").toString());

		if (!bagIn.get("ISIN").toString().equals(""))
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());

		if (!bagIn.get("ADD_DEF_CODE").toString().equals(""))
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("ADD_DEF_CODE").toString());

		if (!bagIn.get("OP_STAT").toString().equals("")) {
			String[] opstatArray = bagIn.get("OP_STAT").toString().split(",");
			for (int i = 0; i < opstatArray.length; i++) {
				sqlSp.put("PARAMS", index++, "-1", opstatArray[i].toString());
			}
		}

		if (!bagIn.get("DEMAT_REF_NO").toString().equals(""))
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("DEMAT_REF_NO").toString());

		if (!bagIn.get("CREATION_DATE_START").toString().equals(""))
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("CREATION_DATE_START").toString());

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}

}
