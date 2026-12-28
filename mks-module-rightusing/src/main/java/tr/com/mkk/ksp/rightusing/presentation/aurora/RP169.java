package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author hpekgoz
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP169 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String strSql = "SELECT /* RP169 */ " +
				"SEC_RU_WP_INVS.WP_INV_REFNO AS REF_NO, " +
				"MEMBERS.MBR_ID AS UYE_KODU, " +
				"ISIHR.ISIN AS ISIN, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM, " +
				"TO_CHAR(SEC_RU_WP_INVS.PROCESS_DATE, 'DD/MM/YYYY') AS ISLEM_TARIHI, " +
				"IS_GIVEN.ISIN AS VERILEN_ISIN, " +
				"SEC_RU_WP_INVS.AMOUNT AS KULLANILAN_BAKIYE, " +
				"ACCS_IN_MBRS.MBR_ACC_NO AS HESAP_NO, " +
				"SUB_ACCOUNTS.SUB_ACC_CODE AS ALT_HESAP_NO, " +
				"ERROR_CODES.ERROR_CODE AS HATA_KODU, " +
				"ERROR_CODES.ERROR_DESC AS HATA_ACIKLAMA " +
				"FROM " +
				"SEC_RU_INFOS JOIN " +
				"(ISINS ISIHR JOIN ISINS_MICS IMIHR ON ISIHR.OBJID = IMIHR.ISIN_OID) ON SEC_RU_INFOS.ISIN_MIC_OID = IMIHR.OBJID " +
				"JOIN (SEC_RU_INFO_WP " +
				"JOIN (ISINS ISRUCHAN JOIN ISINS_MICS IMRUCHAN ON ISRUCHAN.OBJID = IMRUCHAN.ISIN_OID) " +
				"ON SEC_RU_INFO_WP.RU_RUCHAN_ISIN_MIC_OID = IMRUCHAN.OBJID) ON SEC_RU_INFO_WP.RU_INFOS_OID = SEC_RU_INFOS.OBJID JOIN SEC_RU_WP_INVS ON SEC_RU_WP_INVS.RU_INFOS_OID = SEC_RU_INFOS.OBJID "
				+
				"JOIN ISINS_MICS IM_GIVEN ON IM_GIVEN.OBJID = SEC_RU_INFO_WP.RU_ISIN_MIC_OID JOIN ISINS IS_GIVEN ON IS_GIVEN.OBJID = IM_GIVEN.ISIN_OID, "
				+
				"SEC_ADDITIONAL_DEFS, ACCS_IN_MBRS JOIN MEMBERS ON ACCS_IN_MBRS.MBR_ID_OID = MEMBERS.OBJID, SUB_ACCOUNTS, ERROR_CODES " +
				"WHERE " +
				"SEC_RU_INFO_WP.RECORD_STATUS = 'A' " +
				"AND (SEC_RU_WP_INVS.RECORD_STATUS = 'A' OR SEC_RU_WP_INVS.RECORD_STATUS IS NULL ) " +
				"AND SEC_RU_INFOS.RECORD_STATUS = 'A' " +
				"AND SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' " +
				"AND IMIHR.RECORD_STATUS = 'A' " +
				"AND ISIHR.RECORD_STATUS = 'A' " +
				"AND IM_GIVEN.RECORD_STATUS = 'A' " +
				"AND IS_GIVEN.RECORD_STATUS = 'A' " +
				"AND MEMBERS.RECORD_STATUS = 'A' " +
				"AND IMRUCHAN.RECORD_STATUS = 'A' " +
				"AND ISRUCHAN.RECORD_STATUS = 'A' " +
				"AND ACCS_IN_MBRS.RECORD_STATUS = 'A'  " +
				"AND SUB_ACCOUNTS.RECORD_STATUS = 'A' " +
				"AND ERROR_CODES.RECORD_STATUS = 'A' " +
				"AND ERROR_CODES.OBJID = SEC_RU_WP_INVS.ERROR_CODE_OID " +
				"AND (SEC_ADDITIONAL_DEFS.OBJID = SEC_RU_WP_INVS.ADD_DEF_CODE_OID) " +
				"AND (SUB_ACCOUNTS.OBJID = SEC_RU_WP_INVS.SUB_ACC_CODE_OID) " +
				"AND (ACCS_IN_MBRS.CSD_ACC_ID_OID = SEC_RU_WP_INVS.ACC_ID_OID) " +
				"AND (SEC_RU_WP_INVS.OP_STAT = 'HT' OR SEC_RU_WP_INVS.OP_STAT IS NULL) " +
				"AND (SEC_RU_WP_INVS.AMOUNT>0) " +
				"AND (MEMBERS.MBR_ID = ? OR ? IS NULL) " +
				"AND ACCS_IN_MBRS.MBR_ACC_NO BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZZZZZZZZ') " +
				"AND ISIHR.ISIN BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZZZZ')  " +
				"AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE BETWEEN NVL(?,' ') AND NVL(?,'ZZZZZZZZZ') " +
				"AND SUB_ACCOUNTS.SUB_ACC_CODE BETWEEN NVL(?,' ') AND NVL(?,'ZZZZ') " +
				"AND SEC_RU_WP_INVS.PROCESS_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD')  " +
				"AND ERROR_CODES.ERROR_CODE LIKE NVL(?,'%') ";

		strSql += " ORDER BY SEC_RU_WP_INVS.PROCESS_DATE, SEC_RU_WP_INVS.PROCESS_TIME, IS_GIVEN.ISIN, MEMBERS.MBR_ID, ACCS_IN_MBRS.MBR_ACC_NO, SUB_ACCOUNTS.SUB_ACC_CODE";

		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppMbrId").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppMbrId").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAccNo1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAccNo2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAddDef1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAddDef2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("cbSubAcc1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("cbSubAcc2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtIslemTarihi1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtIslemTarihi2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("txtHataKodu").toString());

		spOut.put("SQL_STR", strSql);
		return spOut;
	}
}
