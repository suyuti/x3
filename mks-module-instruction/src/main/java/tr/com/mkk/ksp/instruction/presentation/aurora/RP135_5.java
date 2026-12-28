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
public class RP135_5 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		String talimatKodu = "";
		if (!bagIn.get("TALIMAT_KODU_1").toString().equals(""))
			talimatKodu += "'" + bagIn.get("TALIMAT_KODU_1").toString() + "',";
		if (!bagIn.get("TALIMAT_KODU_2").toString().equals(""))
			talimatKodu += "'" + bagIn.get("TALIMAT_KODU_2").toString() + "',";
		if (!bagIn.get("TALIMAT_KODU_3").toString().equals(""))
			talimatKodu += "'" + bagIn.get("TALIMAT_KODU_3").toString() + "',";

		talimatKodu = talimatKodu.substring(0, talimatKodu.length() - 1);

		SP spOut = new SP();
		int index = 0;

		StringBuilder sqlStrBuffer = new StringBuilder("");
		sqlStrBuffer.append("/* RP135_5 */");
		sqlStrBuffer.append("  SELECT  ");
		sqlStrBuffer.append(" TO_CHAR(TRNS.TRANSACTION_DATE,'DD/MM/YYYY') HAREKET_TARIHI, ");
		sqlStrBuffer.append(" DECODE(MBRS_1.MBR_ID,NULL,MBRS_2.MBR_ID,MBRS_1.MBR_ID) GONDEREN_KURUM_KODU, ");
		sqlStrBuffer.append(" DECODE(MBRS_2.MBR_ID,NULL,MBRS_1.MBR_ID,MBRS_2.MBR_ID) ALAN_KURUM_KODU, ");
		sqlStrBuffer.append(" DECODE(AIM_1.MBR_ACC_NO,NULL,AIM_2.MBR_ACC_NO,AIM_1.MBR_ACC_NO) GONDEREN_HESAP_NO, ");
		sqlStrBuffer.append(" DECODE(AIM_2.MBR_ACC_NO,NULL,AIM_1.MBR_ACC_NO,AIM_2.MBR_ACC_NO) ALAN_HESAP_NO, ");
		sqlStrBuffer.append(" ISNS.ISIN ISIN, ");
		sqlStrBuffer.append(" SAD.ADD_DEF_CODE EK_TANIM, ");
		sqlStrBuffer.append(" IC.INST_CODE TALIMAT_KODU,  ");
		sqlStrBuffer.append(" IC.INST_CODE_DESC TALIMAT_ACIKLAMASI, ");
		sqlStrBuffer.append(" SUM(TRNS.AMOUNT) HAREKET_ADEDI ");
		sqlStrBuffer.append(" FROM  ");
		sqlStrBuffer.append(" TRANSACTIONS TRNS, ");
		sqlStrBuffer.append(" MEMBERS MBRS_1,  ");
		sqlStrBuffer.append(" ACCS_IN_MBRS AIM_1,  ");
		sqlStrBuffer.append(" MEMBERS MBRS_2,  ");
		sqlStrBuffer.append(" MEMBERS MBRS_3,  ");
		sqlStrBuffer.append(" ACCS_IN_MBRS AIM_2,  ");
		sqlStrBuffer.append(" ISINS_MICS IM,  ");
		sqlStrBuffer.append(" ISINS ISNS,  ");
		sqlStrBuffer.append(" SEC_ADDITIONAL_DEFS SAD, ");
		sqlStrBuffer.append(" INST_CODES IC ");
		sqlStrBuffer.append(" WHERE ");
		sqlStrBuffer.append(" TRNS.RECORD_STATUS='A' ");
		sqlStrBuffer.append(" AND MBRS_1.RECORD_STATUS='A' ");
		sqlStrBuffer.append(" AND AIM_1.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND MBRS_2.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND AIM_2.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND IM.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND ISNS.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND SAD.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND IC.RECORD_STATUS='A'  ");
		sqlStrBuffer.append(" AND TRNS.FROM_CSD_ACC_ID_OID=AIM_1.CSD_ACC_ID_OID ");
		sqlStrBuffer.append(" AND AIM_1.MBR_ID_OID=MBRS_1.OBJID  ");
		sqlStrBuffer.append(" AND TRNS.TO_CSD_ACC_ID_OID=AIM_2.CSD_ACC_ID_OID ");
		sqlStrBuffer.append(" AND AIM_2.MBR_ID_OID=MBRS_2.OBJID  ");
		sqlStrBuffer.append(" AND TRNS.ISIN_MIC_OID=IM.OBJID  ");
		sqlStrBuffer.append(" AND IM.ISIN_OID=ISNS.OBJID  ");
		sqlStrBuffer.append(" AND TRNS.ADD_DEF_CODE_OID=SAD.OBJID ");
		sqlStrBuffer.append(" AND TRNS.INST_CODE_OID=IC.OBJID  ");
		sqlStrBuffer.append(" AND ISNS.MBR_ID_OID=MBRS_3.OBJID ");
		sqlStrBuffer.append(" AND (TRNS.FROM_MBR_ID_OID=MBRS_3.OBJID OR TRNS.TO_MBR_ID_OID=MBRS_3.OBJID) ");
		sqlStrBuffer.append(" AND MBRS_3.MBR_ID LIKE NVL(?,'%') ");
		sqlStrBuffer.append(" AND ISNS.ISIN LIKE NVL(?,'%') ");
		sqlStrBuffer.append(" AND SAD.ADD_DEF_CODE LIKE NVL(?,'%') ");
		sqlStrBuffer.append(" AND TRNS.TRANSACTION_DATE=TO_DATE (?, 'yyyymmdd') ");
		sqlStrBuffer.append(" AND IC.INST_CODE IN (" + talimatKodu + ")  ");
		sqlStrBuffer.append(" GROUP BY  ");
		sqlStrBuffer.append(" TRNS.TRANSACTION_DATE, ");
		sqlStrBuffer.append(" MBRS_1.MBR_ID,  ");
		sqlStrBuffer.append(" AIM_1.MBR_ACC_NO,  ");
		sqlStrBuffer.append(" MBRS_2.MBR_ID, ");
		sqlStrBuffer.append(" MBRS_3.MBR_ID,  ");
		sqlStrBuffer.append(" AIM_2.MBR_ACC_NO,  ");
		sqlStrBuffer.append(" ISNS.ISIN,  ");
		sqlStrBuffer.append(" SAD.ADD_DEF_CODE, ");
		sqlStrBuffer.append(" IC.INST_CODE,  ");
		sqlStrBuffer.append(" IC.INST_CODE_DESC ");

		spOut.put("PARAMS", index++, "-1", bagIn.get("MBR_ID").toString());
		spOut.put("PARAMS", index++, "-1", bagIn.get("ISIN").toString());
		spOut.put("PARAMS", index++, "-1", bagIn.get("EK_TANIM").toString());
		spOut.put("PARAMS", index++, "-1", bagIn.get("TARIH_1").toString());

		spOut.put("SQL_STR", sqlStrBuffer.toString());
		return spOut;
	}

}
