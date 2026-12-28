/*
 * Created on 19-Feb-2007
 *
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP080 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String strSql = "/* RP080 Hak kullanımları MKK bildirim raporu - Temettü Genel*/ " +
				"SELECT " +
				"ISINS.ISIN AS ISIN, " +
				"ISINS.ISIN_DESC AS ISIN_ACIKLAMA, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM, " +
				"SUM(DECODE(SEC_RIGHT_USERS.RU_TYPE,'15',SEC_RIGHT_USERS.BAL_SUBJECT_TO_RU)) AS BRUT_KUL_BAKIYE, " +
				"SUM(DECODE(SEC_RIGHT_USERS.RU_TYPE,'16',SEC_RIGHT_USERS.BAL_SUBJECT_TO_RU)) AS NET_KUL_BAKIYE, " +
				"TO_CHAR(SEC_RU_INFOS.CAP_INC_DATE,'DD/MM/YYYY') AS KAYIT_TARIHI, " +
				"TO_CHAR(SEC_RU_INFOS.TRANS_DATE,'DD/MM/YYYY') AS ISLEM_TARIHI, " +
				"SEC_RU_INFO_DIVIDENT.DIVIDENT_RATIO AS NET_TEMETTU_ORANI, " +
				"SEC_RU_INFO_DIVIDENT.DIVIDENT_BRUT_RATIO AS BRUT_TEMETTU_ORANI, " +
				"SUM(DECODE(SEC_RIGHT_USERS.RU_TYPE,'15',SEC_RIGHT_USERS.AMOUNT)) AS BRUT_TEMETTU_MIKTARI, " +
				"SUM(DECODE(SEC_RIGHT_USERS.RU_TYPE,'16',SEC_RIGHT_USERS.AMOUNT)) AS NET_TEMETTU_MIKTARI " +
				"FROM " +
				"ISINS, " +
				"SEC_ADDITIONAL_DEFS, " +
				"SEC_RU_INFOS, " +
				"SEC_RU_INFO_DIVIDENT, " +
				"SEC_RIGHT_USERS, " +
				"ISINS_MICS, " +
				"MEMBERS " +
				"WHERE " +
				"ISINS.RECORD_STATUS = 'A' " +
				"AND SEC_ADDITIONAL_DEFS.RECORD_STATUS='A' " +
				"AND SEC_RU_INFOS.RECORD_STATUS = 'A' " +
				"AND SEC_RU_INFO_DIVIDENT.RECORD_STATUS = 'A' " +
				"AND SEC_RIGHT_USERS.RECORD_STATUS = 'A' " +
				"AND ISINS_MICS.RECORD_STATUS = 'A' " +
				"AND MEMBERS.RECORD_STATUS = 'A' " +
				"AND SEC_RU_INFOS.OBJID = SEC_RU_INFO_DIVIDENT.RU_INFOS_OID " +
				"AND SEC_RIGHT_USERS.RU_INFOS_OID = SEC_RU_INFOS.OBJID " +
				"AND SEC_RIGHT_USERS.ISIN_MIC_OID = ISINS_MICS.OBJID " +
				"AND ISINS.OBJID = ISINS_MICS.ISIN_OID " +
				"AND SEC_ADDITIONAL_DEFS.OBJID = SEC_RIGHT_USERS.ADD_DEF_CODE_OID " +
				"AND MEMBERS.OBJID = SEC_RU_INFOS.MBR_ID_OID " +
				"AND SEC_RIGHT_USERS.RU_TYPE IN ('15', '16') " +
				"AND SEC_RIGHT_USERS.MBR_ID_OID != SEC_RU_INFOS.MBR_ID_OID " +
				"AND (MEMBERS.MBR_ID = ? OR ? IS NULL) " +
				"AND ISINS.ISIN BETWEEN NVL(?,' ') AND NVL(?, 'ZZZZZZZZZZZZ') " +
				"AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE LIKE ? " +
				"AND (SEC_RU_INFOS.CAP_INC_DATE = TO_DATE(?, 'YYYYMMDD') OR ? IS NULL) " +
				"AND (SEC_RU_INFOS.TRANS_DATE = TO_DATE(?, 'YYYYMMDD') OR ? IS NULL) " +
				"GROUP BY ISINS.ISIN, ISINS.ISIN_DESC, SEC_RU_INFOS.CAP_INC_DATE, SEC_RU_INFOS.TRANS_DATE, SEC_ADDITIONAL_DEFS.ADD_DEF_CODE, SEC_RU_INFO_DIVIDENT.DIVIDENT_RATIO, SEC_RU_INFO_DIVIDENT.DIVIDENT_BRUT_RATIO, TO_CHAR(SEC_RIGHT_USERS.CREATION_DATE, 'YYYYMMDD') "
				+
				"ORDER BY TO_CHAR(SEC_RIGHT_USERS.CREATION_DATE, 'YYYYMMDD'), ISINS.ISIN";

		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppUye1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppUye1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin1").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin2").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppEkTanim").toString().concat("%"));
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtBaslamaTarihi").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtBaslamaTarihi").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtIslemTarihi").toString());
		spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtIslemTarihi").toString());

		spOut.put("SQL_STR", strSql);
		return spOut;
	}
}
