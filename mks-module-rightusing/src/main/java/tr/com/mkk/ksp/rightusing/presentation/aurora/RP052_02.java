/*
 * Created on 19-Feb-2007
 *
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author fsobay
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP052_02 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String strSql = "/*RP52_02 Mahsup - Hesap*/ " +
				"SELECT " +
				"ISINS.ISIN as ISIN, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE as EK_TANIM, " +
				"to_char(RU_MAHSUP.RU_PROCESS_DATE, 'DD/MM/YYYY') AS ISLEM_TARIHI, " +
				"DECODE(RU_TEMETTU.RU_TYPE, '16', SEC_RU_INFO_DIVIDENT.DIVIDENT_RATIO, DECODE(RU_TEMETTU.RU_TYPE, '15', SEC_RU_INFO_DIVIDENT.DIVIDENT_BRUT_RATIO, 0)) AS TEMETTU_ORANI, "
				+
				"SEC_RU_INFO_WP.RU_RATIO as BEDELLI_ORANI, " +
				"MEMBERS.MBR_ID AS UYE_KODU, " +
				"ACCS_IN_MBRS.MBR_ACC_NO AS HESAP_NO, " +
				"SUB_ACCOUNTS.SUB_ACC_CODE AS ALT_HESAP, " +
				"SUM(RU_TEMETTU.AMOUNT_BEFORE_DEDUCTION) AS TEMETTU_MIKTARI, " +
				"SUM(RU_BEDELLI.AMOUNT_BEFORE_DEDUCTION) AS BEDELLI_MIKTARI, " +
				"SUM(RU_MAHSUP.AMOUNT) as MAHSUP_MIKTARI " +
				"FROM SEC_RU_INFO_WP, " +
				"SEC_RU_INFOS, " +
				"SEC_RIGHT_USERS RU_TEMETTU, " +
				"SEC_RU_INFO_DIVIDENT, " +
				"SEC_RIGHT_USERS RU_BEDELLI, " +
				"SEC_RIGHT_USERS RU_MAHSUP, " +
				"ACCS_IN_MBRS, MEMBERS, " +
				"ISINS, " +
				"SEC_ADDITIONAL_DEFS, " +
				"ISINS_MICS, " +
				"SUB_ACCOUNTS " +
				"WHERE " +
				"SEC_RU_INFO_WP.RECORD_STATUS = 'A' AND " +
				"SEC_RU_INFOS.RECORD_STATUS = 'A' AND " +
				"RU_TEMETTU.RECORD_STATUS = 'A' AND " +
				"SEC_RU_INFO_DIVIDENT.RECORD_STATUS = 'A' AND " +
				"RU_BEDELLI.RECORD_STATUS = 'A' AND " +
				"RU_MAHSUP.RECORD_STATUS = 'A' AND " +
				"ACCS_IN_MBRS.RECORD_STATUS = 'A' AND " +
				"MEMBERS.RECORD_STATUS = 'A' AND " +
				"ISINS.RECORD_STATUS = 'A' AND " +
				"SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' AND " +
				"ISINS_MICS.RECORD_STATUS = 'A' AND " +
				"SUB_ACCOUNTS.RECORD_STATUS = 'A' AND " +
				"RU_MAHSUP.BALANCE_OID = RU_TEMETTU.BALANCE_OID AND " +
				"RU_MAHSUP.BALANCE_OID = RU_BEDELLI.BALANCE_OID AND " +
				"RU_TEMETTU.RU_INFOS_OID = SEC_RU_INFOS.OBJID AND " +
				"RU_MAHSUP.RU_INFOS_OID = SEC_RU_INFOS.OBJID AND " +
				"RU_BEDELLI.RU_INFOS_OID = SEC_RU_INFOS.OBJID AND " +
				"RU_MAHSUP.OP_STAT = 'OK' AND " +
				"SEC_RU_INFO_DIVIDENT.RU_INFOS_OID = SEC_RU_INFOS.OBJID AND " +
				"SEC_RU_INFO_WP.RU_INFOS_OID = SEC_RU_INFOS.OBJID AND " +
				"ACCS_IN_MBRS.CSD_ACC_ID_OID = RU_MAHSUP.ACC_ID_OID AND " +
				"MEMBERS.OBJID = ACCS_IN_MBRS.MBR_ID_OID AND " +
				"ISINS_MICS.OBJID = SEC_RU_INFOS.ISIN_MIC_OID AND " +
				"ISINS.OBJID = ISINS_MICS.ISIN_OID AND " +
				"SEC_ADDITIONAL_DEFS.OBJID = RU_MAHSUP.ADD_DEF_CODE_OID AND " +
				"SUB_ACCOUNTS.OBJID = RU_MAHSUP.SUB_ACC_CODE_OID AND " +
				"RU_TEMETTU.RU_TYPE IN ('15','16', '03') AND " +
				"RU_MAHSUP.RU_TYPE IN ('12', '04') AND " +
				"RU_BEDELLI.RU_TYPE = '01' AND " +
				"(MEMBERS.MBR_ID = ? OR ? IS NULL) AND " +
				"ACCS_IN_MBRS.MBR_ACC_NO BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZZZZZZZZ') AND " +
				"ISINS.ISIN BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZZZZ') AND " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZ') AND " +
				"SUB_ACCOUNTS.SUB_ACC_CODE BETWEEN NVL(?,' ') AND NVL(?,'ZZZZ') AND " +
				"RU_MAHSUP.RU_PROCESS_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') " +
				"GROUP BY " +
				"ISINS.ISIN, SEC_ADDITIONAL_DEFS.ADD_DEF_CODE, RU_MAHSUP.RU_PROCESS_DATE, " +
				"SEC_RU_INFO_WP.RU_RATIO, MEMBERS.MBR_ID, ACCS_IN_MBRS.MBR_ACC_NO,SUB_ACCOUNTS.SUB_ACC_CODE, RU_TEMETTU.AMOUNT, " +
				"RU_BEDELLI.AMOUNT, RU_MAHSUP.AMOUNT,RU_TEMETTU.RU_TYPE, SEC_RU_INFO_DIVIDENT.DIVIDENT_RATIO, SEC_RU_INFO_DIVIDENT.DIVIDENT_BRUT_RATIO "
				+
				"ORDER BY " +
				"TO_CHAR(RU_MAHSUP.RU_PROCESS_DATE, 'YYYYMMDD'), ISINS.ISIN, MEMBERS.MBR_ID, ACCS_IN_MBRS.MBR_ACC_NO, ISINS.ISIN";

		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppUye1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppUye1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppHesapNo1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppHesapNo2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppEkTanim1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppEkTanim2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("cmbAltHesap1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("cmbAltHesap2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtBaslamaTarihi").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtBitisTarihi").toString());
		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}
}
