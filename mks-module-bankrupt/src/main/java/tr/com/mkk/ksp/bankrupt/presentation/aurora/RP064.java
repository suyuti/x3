
package tr.com.mkk.ksp.bankrupt.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP064 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();
		int index = 0;

		String sqlStr = "";

		sqlStr = " SELECT /* RP064 Iflas İslem Raporu */ " +
				"BANKRUPTS.BANKRUPT_REF_NO AS REFERANS_NUMARASI, " +
				"TO_CHAR(BANKRUPTS.NOTIF_DATE, 'DD/MM/YYYY') AS BILDIRIM_TARIHI, " +
				"MEMBERS.MBR_ID AS UYE_KODU, " +
				"INVESTORS.FIRST_NAME AS AD, " +
				"INVESTORS.LAST_NAME AS SOYAD, " +
				"MICS.MIC AS MIC, " +
				"ISINS.ISIN AS ISIN, " +
				"ACCS_IN_MBRS.MBR_ACC_NO AS HESAP_NO, " +
				"INVESTORS.REGISTRY_NO AS SICIL_NO, " +
				"INVESTORS.TITLE AS UNVAN, " +
				"SUB_ACCOUNTS.SUB_ACC_CODE AS ALT_HESAP, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM, " +
				"ACCOUNT_IDENTITIES.PARTNER_PCT AS HESAP_ORTAKLIK, " +
				"SUM(BANKRUPT_TRANSACTIONS.AMOUNT) AS BAKIYE, " +
				"DECODE(BANKRUPT_TRANSACTIONS.OP_STAT, 'IA', 'IFLAS IADE','IFLAS') AS DURUMU " +
				"FROM  " +
				"BANKRUPT_TRANSACTIONS, " +
				"BANKRUPTS, " +
				"MEMBERS, " +
				"ISINS_MICS, " +
				"ISINS, " +
				"MICS, " +
				"SEC_ADDITIONAL_DEFS, " +
				"ACCS_IN_MBRS, " +
				"ACCOUNT_IDENTITIES, " +
				"INVESTORS, " +
				"SUB_ACCOUNTS " +
				"WHERE " +
				"BANKRUPT_TRANSACTIONS.RECORD_STATUS = 'A' AND " +
				"BANKRUPTS.RECORD_STATUS = 'A' AND " +
				"MEMBERS.RECORD_STATUS = 'A' AND " +
				"ISINS_MICS.RECORD_STATUS = 'A' AND " +
				"ISINS.RECORD_STATUS = 'A' AND " +
				"MICS.RECORD_STATUS = 'A' AND " +
				"SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' AND " +
				"ACCS_IN_MBRS.RECORD_STATUS = 'A' AND " +
				"ACCOUNT_IDENTITIES.RECORD_STATUS = 'A' AND " +
				"INVESTORS.RECORD_STATUS = 'A' AND " +
				"SUB_ACCOUNTS.RECORD_STATUS = 'A' AND " +
				"BANKRUPT_TRANSACTIONS.BANKRUPT_OID = BANKRUPTS.OBJID AND " +
				"MEMBERS.OBJID = BANKRUPT_TRANSACTIONS.SDR_MBR_ID_OID AND " +
				"ISINS_MICS.OBJID = BANKRUPT_TRANSACTIONS.ISIN_MIC_OID AND " +
				"ISINS.OBJID = ISINS_MICS.ISIN_OID AND " +
				"MICS.OBJID = ISINS_MICS.MIC_OID AND " +
				"SEC_ADDITIONAL_DEFS.OBJID = BANKRUPT_TRANSACTIONS.ADD_DEF_CODE_OID AND " +
				"ACCS_IN_MBRS.CSD_ACC_ID_OID = BANKRUPT_TRANSACTIONS.SDR_ACC_ID_OID AND " +
				"ACCOUNT_IDENTITIES.CSD_ACC_ID_OID = ACCS_IN_MBRS.CSD_ACC_ID_OID AND " +
				"INVESTORS.OBJID = BANKRUPTS.INV_REG_NO_OID AND " +
				"SUB_ACCOUNTS.OBJID = BANKRUPT_TRANSACTIONS.SDR_SUB_ACC_CODE_OID AND " +
				"BANKRUPT_TRANSACTIONS.OP_STAT != 'IA' AND " +
				"BANKRUPTS.BANKRUPT_REF_NO LIKE NVL(?,'%') AND " +
				"MEMBERS.MBR_ID LIKE NVL(?,'%') AND " +
				"MICS.MIC LIKE NVL(?,'%') AND " +
				"ISINS.ISIN LIKE NVL(?,'%') AND " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE LIKE NVL(?,'%') AND " +
				"ACCS_IN_MBRS.MBR_ACC_NO LIKE NVL(?,'%') AND " +
				"INVESTORS.REGISTRY_NO LIKE NVL(?,'%')  ";

		sqlStr = sqlStr + "GROUP BY  " +
				"BANKRUPTS.BANKRUPT_REF_NO, " +
				"BANKRUPTS.NOTIF_DATE, " +
				"MEMBERS.MBR_ID, " +
				"MICS.MIC, " +
				"ISINS.ISIN, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE, " +
				"ACCS_IN_MBRS.MBR_ACC_NO, " +
				"ACCOUNT_IDENTITIES.PARTNER_PCT, " +
				"INVESTORS.FIRST_NAME, " +
				"INVESTORS.LAST_NAME, " +
				"INVESTORS.TITLE, " +
				"INVESTORS.REGISTRY_NO, " +
				"SUB_ACCOUNTS.SUB_ACC_CODE, " +
				"BANKRUPT_TRANSACTIONS.OP_STAT ";

		spOut.put("SQL_STR", sqlStr);

		spOut.put("PARAMS", index, "-1", bagIn.get("BANKRUPT_REF_NO").toString());
		index++;
		spOut.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
		index++;
		spOut.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
		index++;
		spOut.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
		index++;
		spOut.put("PARAMS", index, "-1", bagIn.get("ADD_DEF_CODE").toString());
		index++;
		spOut.put("PARAMS", index, "-1", bagIn.get("ACC_NO").toString());
		index++;
		spOut.put("PARAMS", index, "-1", bagIn.get("REG_NO").toString());
		index++;

		return spOut;
	}
}
