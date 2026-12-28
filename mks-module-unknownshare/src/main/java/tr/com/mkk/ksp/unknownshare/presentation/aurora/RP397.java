
package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author osari
 * 
 *         Preferences - Java - Code Style - Code Templates
 */
public class RP397 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sqlStr = new StringBuilder("SELECT  /* RP397 Kıymet Teslim Formu Raporu */ " +
				"TO_CHAR(YTE.UPDATE_DATE,'DD/MM/YYYY') TARIH, " +
				"MBRS.MBR_ID KURUM, " +
				"ISNS.ISIN ISIN, " +
				"ISNS.ISIN_DESC ISIN_ACIKLAMA, " +
				"SAD.ADD_DEF_CODE EK_TANIM, " +
				"SAD.ADD_DEF_DESC EK_TANIM_ACIKLAMA, " +
				"YTE.SERIES TERTIP, " +
				"YTE.SERIES_GROUP SERI, " +
				"YTE.NOMINEE_BEARER HN, " +
				"YTE.PREEMPTIVE_COUPONNO YENI_PAY, " +
				"YTE.DIVIDENT_COUPONNO TEMETTU, " +
				"YTE.KUPUR KUPUR, " +
				"YTE.START_SERIALNO BAS_SERI_NO, " +
				"YTE.END_SERIALNO BIT_SERI_NO, " +
				"DECODE (CUR.CURR_CODE,'TRL', (YTE.KUPUR * (YTE.END_SERIALNO - YTE.START_SERIALNO + 1))/ 1000000, YTE.KUPUR * (YTE.END_SERIALNO - YTE.START_SERIALNO + 1)) ADET, " +
				"YTE.DEMAT_REF_NO REFNO, " +
				"YTE.DIVIDENT_DEFICIENT_COUPONNO || DECODE(YTE.DIVIDENT_DEFICIENT_COUPONNO,'',' ',' / ') || YTE.PREEMPTIVE_DEFICIENT_COUPONNO  EKSIK_KUPON, " +
				"YTE.DIVIDENT_EXTRA_COUPONNO || DECODE(YTE.DIVIDENT_EXTRA_COUPONNO,'',' ',' / ') || YTE.PREEMPTIVE_EXTRA_COUPONNO FAZLA_KUPON, " +
				"YTE.First_Name AD, " +
				"YTE.Last_Name SOYAD, " +
				"YTE.Mernis TCKN, " +
				"YTE.Title UNVAN, " +
				"YTE.Vkn VKN,  " +
				"CUR.CURR_CODE CURR_CODE, " +
				"YTE.OP_STAT OP_STAT, " +
				"MBRS.TITLE MBR_TITLE,  " +
				"TO_CHAR(YTE.END_SERIALNO - YTE.START_SERIALNO +1) SERTIFIKA_ADEDI " +
				"FROM  " +
				"MEMBERS MBRS, " +
				"YTM_TRANSFER_ENTRIES YTE, " +
				"MICS MCS, " +
				"ISINS ISNS, " +
				"SEC_ADDITIONAL_DEFS SAD, " +
				"ISINS_MICS IM, " +
				"CURRENCIES CUR " +
				"WHERE " +
				"YTE.RECORD_STATUS='A' " +
				"AND MBRS.RECORD_STATUS='A' " +
				"AND MCS.RECORD_STATUS='A' " +
				"AND ISNS.RECORD_STATUS='A' " +
				"AND SAD.RECORD_STATUS='A' " +
				"AND IM.RECORD_STATUS='A' " +
				"AND CUR.RECORD_STATUS='A' " +
				"AND YTE.ISIN_MIC_OID=IM.OBJID  " +
				"AND IM.ISIN_OID=ISNS.OBJID  " +
				"AND IM.MIC_OID=MCS.OBJID  " +
				"AND YTE.ADD_DEF_CODE_OID=SAD.OBJID " +
				"AND Yte.Issuer_Mbr_Id_Oid=Mbrs.Objid " +
				"AND YTE.CURR_CODE_OID=CUR.OBJID ");

		if (!bagIn.get("MBR_ID").toString().equals(""))
			sqlStr.append("AND MBRS.MBR_ID =? ");

		if (!bagIn.get("ISIN").toString().equals(""))
			sqlStr.append("AND ISNS.ISIN =? ");

		if (!bagIn.get("ADD_DEF_CODE").toString().equals(""))
			sqlStr.append("AND SAD.ADD_DEF_CODE =? ");

		if (!bagIn.get("OP_STAT2").toString().equals("")) {
			String[] opstatArray = bagIn.get("OP_STAT2").toString().split(",");
			sqlStr.append("AND ( ");
			for (int i = 0; i < opstatArray.length; i++) {
				sqlStr.append(" YTE.OP_STAT = ? ");
				if (i != (opstatArray.length - 1))
					sqlStr.append(" OR ");
			}
			sqlStr.append(" ) ");
		}

		if (!bagIn.get("DEMAT_REF_NO").toString().equals(""))
			sqlStr.append("AND YTE.DEMAT_REF_NO =? ");

		if (!bagIn.get("CREATION_DATE_START").toString().equals(""))
			sqlStr.append("AND YTE.UPDATE_DATE =TO_DATE(?,'YYYYMMDD') ");

		if (bagIn.existsBagKey("EXTRA"))
			if (!bagIn.get("EXTRA").toString().equals(""))
				sqlStr.append("AND YTE.DEMAT_REF_NO IN (" + bagIn.get("EXTRA").toString() + ") ");

		sqlStr.append("GROUP BY " +
				"TO_CHAR(YTE.UPDATE_DATE,'DD/MM/YYYY'), " +
				"MBRS.MBR_ID, " +
				"ISNS.ISIN, " +
				"ISNS.ISIN_DESC, " +
				"SAD.ADD_DEF_CODE, " +
				"SAD.ADD_DEF_DESC, " +
				"YTE.SERIES, " +
				"YTE.SERIES_GROUP, " +
				"YTE.NOMINEE_BEARER, " +
				"YTE.PREEMPTIVE_COUPONNO, " +
				"YTE.DIVIDENT_COUPONNO, " +
				"YTE.KUPUR, " +
				"YTE.START_SERIALNO, " +
				"YTE.END_SERIALNO, " +
				"YTE.AMOUNT, " +
				"YTE.DEMAT_REF_NO, " +
				"CUR.CURR_CODE, " +
				"YTE.OP_STAT, " +
				"MBRS.TITLE, " +
				"YTE.Stat_Desc, " +
				"YTE.First_Name, " +
				"YTE.Last_Name, " +
				"YTE.Mernis, " +
				"YTE.Title, " +
				"YTE.DIVIDENT_DEFICIENT_COUPONNO, " +
				"YTE.DIVIDENT_EXTRA_COUPONNO, " +
				"YTE.PREEMPTIVE_DEFICIENT_COUPONNO, " +
				"YTE.PREEMPTIVE_EXTRA_COUPONNO, " +
				"YTE.Vkn  ");

		sqlStr.append("ORDER BY " +
				"KUPUR, " +
				"TO_NUMBER(TERTIP)," +
				"SERI," +
				"BAS_SERI_NO ");

		if (!bagIn.get("MBR_ID").toString().equals(""))
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());

		if (!bagIn.get("ISIN").toString().equals(""))
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());

		if (!bagIn.get("ADD_DEF_CODE").toString().equals(""))
			sqlSp.put("PARAMS", index++, "-1", bagIn.get("ADD_DEF_CODE").toString());

		if (!bagIn.get("OP_STAT2").toString().equals("")) {
			String[] opstatArray = bagIn.get("OP_STAT2").toString().split(",");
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
