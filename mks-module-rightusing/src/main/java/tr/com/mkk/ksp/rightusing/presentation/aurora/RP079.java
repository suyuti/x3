/*
 * Created on 19-Feb-2007
 *
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP079 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String strSql = "/*Hak kullanımları MKK bildirim raporu - Bedelsiz*/ " +
				"SELECT " +
				"MEMBERS.MBR_ID AS UYE_KODU, " +
				"ISIHR.ISIN AS IHRACCI_ISIN, " +
				"SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM, SUM(SEC_RIGHT_USERS.BAL_SUBJECT_TO_RU) as KULLANILAN_BAKIYE," +
				"TO_CHAR(SEC_RU_INFOS.CAP_INC_DATE,'DD/MM/YYYY') AS KAYIT_TARIHI, " +
				"TO_CHAR(SEC_RU_INFOS.TRANS_DATE,'DD/MM/YYYY') AS ISLEM_TARIHI, " +
				"ISGIVEN.ISIN AS VERILEN_ISIN, " +
				"SEC_wop.new_ru_ratio AS BEDELSIZ_ORANI, " +
				"SUM(SEC_RIGHT_USERS.AMOUNT) AS VERILEN_KIYMET_ADEDI " +
				"FROM " +
				"MEMBERS, ISINS ISIHR, ISINS_MICS IMIHR, SEC_ADDITIONAL_DEFS, SEC_RU_INFOS, ISINS ISGIVEN, ISINS_MICS IMGIVEN, SEC_RIGHT_USERS, " +
				"(select SS.RU_INFOS_OID,SS.RU_ISIN_MIC_OID,sum(ru_ratio)  new_ru_ratio from SEC_RU_INFO_WOP ss where SS.RECORD_STATUS = 'A' group by SS.RU_INFOS_OID,SS.RU_ISIN_MIC_OID    ) SEC_wop "
				+
				"WHERE " +
				"MEMBERS.RECORD_STATUS = 'A' " +
				"AND ISIHR.RECORD_STATUS = 'A' " +
				"AND IMIHR.RECORD_STATUS = 'A' " +
				"AND SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' " +
				"AND SEC_RU_INFOS.RECORD_STATUS = 'A' " +
				"AND ISGIVEN.RECORD_STATUS = 'A' " +
				"AND IMGIVEN.RECORD_STATUS = 'A' " +
				"AND SEC_RIGHT_USERS.RECORD_STATUS = 'A' " +
				"AND SEC_RU_INFOS.MBR_ID_OID = MEMBERS.OBJID " +
				"AND SEC_RU_INFOS.ISIN_MIC_OID = IMIHR.OBJID " +
				"AND IMIHR.ISIN_OID = ISIHR.OBJID " +
				"AND sec_wop.RU_ISIN_MIC_OID = IMGIVEN.OBJID " +
				"AND IMGIVEN.ISIN_OID = ISGIVEN.OBJID " +
				"AND SEC_ADDITIONAL_DEFS.OBJID = SEC_RIGHT_USERS.ADD_DEF_CODE_OID " +
				"AND SEC_wop.RU_INFOS_OID = SEC_RU_INFOS.OBJID " +
				"AND SEC_RIGHT_USERS.RU_INFOS_OID = SEC_RU_INFOS.OBJID " +
				"AND SEC_RIGHT_USERS.RU_TYPE = '02' " +
				"AND (MEMBERS.MBR_ID = ? OR ? IS NULL) " +
				"AND ISIHR.ISIN BETWEEN NVL(?,' ') AND NVL(?, 'ZZZZZZZZZZZZ') " +
				"AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE LIKE ? " +
				"AND (SEC_RU_INFOS.CAP_INC_DATE = TO_DATE(?, 'YYYYMMDD') OR ? IS NULL) " +
				"AND (SEC_RU_INFOS.TRANS_DATE = TO_DATE(?, 'YYYYMMDD') OR ? IS NULL) " +
				"GROUP BY MEMBERS.MBR_ID, ISIHR.ISIN, SEC_ADDITIONAL_DEFS.ADD_DEF_CODE, SEC_RU_INFOS.CAP_INC_DATE, ISGIVEN.ISIN, sec_wop.new_RU_RATIO, SEC_RU_INFOS.TRANS_DATE "
				+
				"ORDER BY ISLEM_TARIHI, IHRACCI_ISIN";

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
