/*
 * Created on 19-Feb-2007
 *
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author ecirpan
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP056_01 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();
		String strSql = "/*RP056_01 Sermaye Azaltım - Uye*/ " +
				"SELECT " +
				"MEMBERS.MBR_ID AS UYE_KODU, " +
				"ISINS.ISIN AS ISIN, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM,SUM(SEC_RIGHT_USERS.BAL_SUBJECT_TO_RU) as KULLANILAN_BAKIYE," +
				"TO_CHAR(SEC_RIGHT_USERS.RU_PROCESS_DATE,'DD/MM/YYYY') AS ISLEM_TARIHI, " +
				"SEC_RU_SQUEEZE_OUT.SQU_OUT_DECREASE_RATIO AS AZALTIM_ORANI, " +
				"SUM(SEC_RIGHT_USERS.AMOUNT) AS AZALTIM_MIKTARI " +
				"FROM " +
				"SEC_RIGHT_USERS, " +
				"SEC_RU_SQUEEZE_OUT,  " +
				"MEMBERS, " +
				"ISINS, " +
				"ISINS_MICS, " +
				"SEC_ADDITIONAL_DEFS, " +
				"ACCS_IN_MBRS, " +
				"SEC_RU_INFOS, " +
				"SUB_ACCOUNTS " +
				"WHERE " +
				"SEC_RIGHT_USERS.RECORD_STATUS = 'A' " +
				"AND SEC_RU_INFOS.OBJID = SEC_RU_SQUEEZE_OUT.RU_INFOS_OID " +
				"AND SEC_RU_SQUEEZE_OUT.RECORD_STATUS = 'A' " +
				"AND MEMBERS.RECORD_STATUS = 'A' " +
				"AND ISINS.RECORD_STATUS = 'A' " +
				"AND ISINS_MICS.RECORD_STATUS = 'A' " +
				"AND SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' " +
				"AND ACCS_IN_MBRS.RECORD_STATUS = 'A' " +
				"AND SUB_ACCOUNTS.RECORD_STATUS = 'A' " +
				"AND SEC_RIGHT_USERS.RU_INFOS_OID = SEC_RU_SQUEEZE_OUT.RU_INFOS_OID " +
				"AND ISINS_MICS.OBJID = SEC_RIGHT_USERS.ISIN_MIC_OID " +
				"AND ISINS.OBJID = ISINS_MICS.ISIN_OID " +
				"AND SEC_ADDITIONAL_DEFS.OBJID = SEC_RIGHT_USERS.ADD_DEF_CODE_OID " +
				"AND ACCS_IN_MBRS.CSD_ACC_ID_OID = SEC_RIGHT_USERS.ACC_ID_OID " +
				"AND MEMBERS.OBJID = ACCS_IN_MBRS.MBR_ID_OID " +
				"AND SUB_ACCOUNTS.OBJID = SEC_RIGHT_USERS.SUB_ACC_CODE_OID " +
				"AND SEC_RIGHT_USERS.OP_STAT = 'OK' " +
				// "AND SEC_RIGHT_USERS.AMOUNT>0" +
				"AND (MEMBERS.MBR_ID = ? OR ? IS NULL) " +
				"AND ACCS_IN_MBRS.MBR_ACC_NO BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZ') " +
				"AND ISINS.ISIN BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZ') " +
				"AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE BETWEEN NVL (?,' ') AND NVL(?,'ZZZZZZZZZZ') " +
				"AND SUB_ACCOUNTS.SUB_ACC_CODE BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZ') " +
				"AND SEC_RIGHT_USERS.RU_PROCESS_DATE BETWEEN TO_DATE(NVL(?,'00010101'), 'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'), 'YYYYMMDD') " +
				" AND SEC_RIGHT_USERS.RU_TYPE = '" + KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_AZALTIM + "' " +
				"GROUP BY MEMBERS.MBR_ID, ISINS.ISIN, SEC_ADDITIONAL_DEFS.ADD_DEF_CODE, SEC_RIGHT_USERS.RU_PROCESS_DATE, SEC_RU_SQUEEZE_OUT.SQU_OUT_DECREASE_RATIO "
				+
				"ORDER BY TO_CHAR(SEC_RIGHT_USERS.RU_PROCESS_DATE,'YYYYMMDD'), ISINS.ISIN, MEMBERS.MBR_ID";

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
