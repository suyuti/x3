/*
 * Created on 16.Ara.2005
 *
 */
package tr.com.mkk.ksp.instruction.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author osari
 *
 */
public class RP135_6 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		SP spOut = new SP();
		int index = 0;

		StringBuilder sqlStrBuffer = new StringBuilder("");
		sqlStrBuffer.append("/* RP135_6 */");
		sqlStrBuffer.append("  SELECT  ");
		sqlStrBuffer.append(" TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') HAREKET_TARIHI, ");
		sqlStrBuffer.append(" ISNS.ISIN ISIN,  ");
		sqlStrBuffer.append(" SAD.ADD_DEF_CODE EK_TANIM, ");
		sqlStrBuffer.append(" IC.INST_CODE TALIMAT_KODU,  ");
		sqlStrBuffer.append(" IC.INST_CODE_DESC TALIMAT_ACIKLAMASI, ");
		sqlStrBuffer.append(" SUM(TRNS.AMOUNT) HAREKET_ADEDI ");
		sqlStrBuffer.append(" FROM  ");
		sqlStrBuffer.append(" TRANSACTIONS TRNS, ");
		sqlStrBuffer.append(" ISINS_MICS IM,  ");
		sqlStrBuffer.append(" ISINS ISNS,  ");
		sqlStrBuffer.append(" SEC_ADDITIONAL_DEFS SAD, ");
		sqlStrBuffer.append(" MEMBERS MBRS, ");
		sqlStrBuffer.append(" INST_CODES IC, ");
		sqlStrBuffer.append(" ACCS_IN_MBRS AIM ");
		sqlStrBuffer.append(" WHERE ");
		sqlStrBuffer.append(" TRNS.RECORD_STATUS='A' ");
		sqlStrBuffer.append(" AND IM.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND ISNS.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND SAD.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND IC.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND AIM.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND TRNS.ISIN_MIC_OID=IM.OBJID  ");
		sqlStrBuffer.append(" AND IM.ISIN_OID=ISNS.OBJID  ");
		sqlStrBuffer.append(" AND TRNS.ADD_DEF_CODE_OID=SAD.OBJID ");
		sqlStrBuffer.append(" AND TRNS.INST_CODE_OID=IC.OBJID  ");
		sqlStrBuffer.append(" AND ISNS.MBR_ID_OID=MBRS.OBJID ");
		sqlStrBuffer.append(" AND (TRNS.TO_MBR_ID_OID=MBRS.OBJID) ");
		sqlStrBuffer.append(" AND (AIM.CSD_ACC_ID_OID=TRNS.TO_CSD_ACC_ID_OID) ");
		sqlStrBuffer.append(" AND (AIM.MBR_ID_OID=TRNS.TO_MBR_ID_OID) ");
		sqlStrBuffer.append(" AND (AIM.MBR_ACC_NO IN ('FZKBOH','KAYDBOH')) ");

		if (!bagIn.get("MBR_ID").toString().equals("")) {
			sqlStrBuffer.append(" AND MBRS.MBR_ID=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		}
		if (!bagIn.get("ISIN").toString().equals("")) {
			sqlStrBuffer.append(" AND ISNS.ISIN=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		}
		if (!bagIn.get("EK_TANIM").toString().equals("")) {
			sqlStrBuffer.append(" AND SAD.ADD_DEF_CODE=?");
			spOut.put("PARAMS", index++, "-1", bagIn.get("EK_TANIM").toString());
		}
		if (!bagIn.get("TARIH_1").toString().equals("")) {
			sqlStrBuffer.append(" AND TRNS.TRANSACTION_DATE=TO_DATE (?, 'yyyymmdd') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("TARIH_1").toString());
		}
		sqlStrBuffer.append(" GROUP BY  ");
		sqlStrBuffer.append(" TRNS.TRANSACTION_DATE, ");
		sqlStrBuffer.append(" ISNS.ISIN,  ");
		sqlStrBuffer.append(" SAD.ADD_DEF_CODE, ");
		sqlStrBuffer.append(" IC.INST_CODE,  ");
		sqlStrBuffer.append(" MBRS.MBR_ID, ");
		sqlStrBuffer.append(" IC.INST_CODE_DESC ");

		spOut.put("SQL_STR", sqlStrBuffer.toString());
		return spOut;
	}

}
