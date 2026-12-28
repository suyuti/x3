/*
 * Created on 23.Mar.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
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
public class RP111 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();
		String strSql = "/* RP111 Bedelli Hak Kullanım Onay Bekleyen Raporu */ " +
				"SELECT " +
				"SEC_RU_WP_INVS.WP_INV_REFNO AS REF_NO, " +
				"MICS.MIC AS MIC_CODE, " +
				"ISINS.ISIN AS ISIN_CODE, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM, " +
				"SEC_RU_INFO_WP.RU_RATIO AS BEDELLI_ORANI, " +
				"TO_CHAR(SEC_RU_INFO_WP.RU_END_DATE, 'DD/MM/YYYY') AS BEDELLI_SON_KULLANIM_TARIHI, " +
				"DECODE(SEC_RU_INFO_WP.RU_PRICE, 0, '', SEC_RU_INFO_WP.RU_PRICE) AS KULLANIM_BEDELI, " +
				"MEMBERS.MBR_ID AS KURUM_KODU, " +
				"ACCS_IN_MBRS.MBR_ACC_NO AS YATIRIMCI_HESAP_NO, " +
				"SUB_ACCOUNTS.SUB_ACC_CODE AS YATIRIMCI_ALT_HESAP, " +
				"DECODE(SEC_RU_WP_INVS.AMOUNT, 0, '', SEC_RU_WP_INVS.AMOUNT) AS KULLANILAN_BAKIYE " +
				"FROM " +
				"MICS, ISINS, ISINS_MICS, SEC_ADDITIONAL_DEFS, SEC_RU_INFO_WP,MEMBERS,ACCS_IN_MBRS, SUB_ACCOUNTS, SEC_RU_WP_INVS, MEMBERS MEMBER_IHR, SEC_RU_INFOS "
				+
				"WHERE " +
				"SEC_RU_WP_INVS.RECORD_STATUS = 'A' " +
				"AND	 MICS.RECORD_STATUS = 'A' " +
				"AND	 ISINS.RECORD_STATUS = 'A' " +
				"AND	 ISINS_MICS.RECORD_STATUS = 'A' " +
				"AND	 SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' " +
				"AND	 SEC_RU_INFO_WP.RECORD_STATUS = 'A' " +
				"AND	 MEMBERS.RECORD_STATUS = 'A' " +
				"AND	 ACCS_IN_MBRS.RECORD_STATUS = 'A' " +
				"AND	 SUB_ACCOUNTS.RECORD_STATUS = 'A' " +
				"AND	 SEC_RU_WP_INVS.RU_INFOS_OID = SEC_RU_INFO_WP.RU_INFOS_OID " +
				"AND	 SEC_RU_WP_INVS.RU_INFOS_OID = SEC_RU_INFOS.OBJID " +
				"AND	 ISINS_MICS.OBJID = SEC_RU_INFO_WP.RU_RUCHAN_ISIN_MIC_OID " +
				"AND	 ISINS.OBJID = ISINS_MICS.ISIN_OID " +
				"AND	 MICS.OBJID = ISINS_MICS.MIC_OID " +
				"AND	 SEC_ADDITIONAL_DEFS.OBJID = SEC_RU_WP_INVS.ADD_DEF_CODE_OID " +
				"AND	 ACCS_IN_MBRS.CSD_ACC_ID_OID = SEC_RU_WP_INVS.ACC_ID_OID " +
				"AND	 MEMBERS.OBJID = ACCS_IN_MBRS.MBR_ID_OID " +
				"AND	 SUB_ACCOUNTS.OBJID = SEC_RU_WP_INVS.SUB_ACC_CODE_OID " +
				"AND	 MEMBER_IHR.OBJID = SEC_RU_INFOS.MBR_ID_OID " +
				"AND	 SEC_RU_WP_INVS.OP_STAT = 'GR' " +
				"AND	 (MEMBERS.MBR_ID = ? OR ? IS NULL) " +
				"AND	 (MEMBER_IHR.MBR_ID = ? OR ? IS NULL) " +
				"AND	 (SEC_ADDITIONAL_DEFS.ADD_DEF_CODE = ? OR ? IS NULL) " +
				"AND	 (ISINS.ISIN = ? OR ? IS NULL) " +
				"ORDER BY SEC_RU_WP_INVS.CREATION_DATE, ACCS_IN_MBRS.MBR_ACC_NO, SUB_ACCOUNTS.SUB_ACC_CODE DESC";

		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAKKodu1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppAKKodu1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIhracciUyeKodu").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIhracciUyeKodu").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppEkTanim1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppEkTanim1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin1").toString());

		spOut.put("SQL_STR", strSql);
		return spOut;
	}
}
