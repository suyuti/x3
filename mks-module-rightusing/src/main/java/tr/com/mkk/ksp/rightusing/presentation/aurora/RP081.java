/*
 * Created on 19-Feb-2007
 *
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP081 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String strSql = "/*RP081 Hak kullanımları MKK bildirim raporu - Temettü Brüt Bilgi */ "
				+ "SELECT * FROM ( "
				+ "SELECT   ISINS.ISIN AS ISIN, ISINS.ISIN_DESC AS ISIN_ACIKLAMA, "
				+ "SEC_ADDITIONAL_DEFS.ADD_DEF_CODE AS EK_TANIM, "
				+ "SEC_GROSS_DIVIDEND.TITLE AS MUSTERI_UNVANI, "
				+ "NVL (SEC_GROSS_DIVIDEND.TAX_NO, '') AS VERGI_KIMLIK_NO, "
				+ "NVL (SEC_GROSS_DIVIDEND.TAX_DEPT, '') AS VERGI_DAIRESI, "
				+ "SEC_GROSS_DIVIDEND.ADDRESS AS ADRES, "
				+ "NVL(COUNTRIES.COUNTRY_DESC,' ') AS MUKIM_OLUNAN_ULKE, "
				+ "NVL (SEC_GROSS_DIVIDEND.REPR_TITLE, '') AS KANUNI_TEMSILCISI, "
				+ "SUM (SEC_RIGHT_USERS.AMOUNT) AS TOPLAM_BRUT_TEMETTU_TUTARI "
				+ "FROM "
				+ "ISINS, "
				+ "SEC_ADDITIONAL_DEFS, "
				+ "SEC_RU_INFOS, "
				+ "SEC_RU_INFO_DIVIDENT, "
				+ "SEC_RIGHT_USERS, "
				+ "ISINS_MICS, "
				+ "MEMBERS, "
				+ "COUNTRIES, "
				+ "ACCS_IN_MBRS, "
				+ "SEC_GROSS_DIVIDEND "
				+ "WHERE ISINS.RECORD_STATUS = 'A' "
				+ "AND SEC_ADDITIONAL_DEFS.RECORD_STATUS = 'A' "
				+ "AND SEC_RU_INFOS.RECORD_STATUS = 'A' "
				+ "AND SEC_RU_INFO_DIVIDENT.RECORD_STATUS = 'A' "
				+ "AND SEC_RIGHT_USERS.RECORD_STATUS = 'A' "
				+ "AND ISINS_MICS.RECORD_STATUS = 'A' "
				+ "AND MEMBERS.RECORD_STATUS = 'A' "
				+ "AND ACCS_IN_MBRS.RECORD_STATUS = 'A' "
				+ "AND COUNTRIES.RECORD_STATUS (+) = 'A' "
				+ "AND SEC_RU_INFOS.OBJID = SEC_RU_INFO_DIVIDENT.RU_INFOS_OID "
				+ "AND SEC_RIGHT_USERS.RU_INFOS_OID = SEC_RU_INFOS.OBJID "
				+ "AND SEC_RIGHT_USERS.ISIN_MIC_OID = ISINS_MICS.OBJID "
				+ "AND SEC_RIGHT_USERS.MBR_ID_OID != SEC_RU_INFOS.MBR_ID_OID "
				+ "AND ISINS.OBJID = ISINS_MICS.ISIN_OID "
				+ "AND SEC_ADDITIONAL_DEFS.OBJID = SEC_RIGHT_USERS.ADD_DEF_CODE_OID "
				+ "AND MEMBERS.OBJID = SEC_RU_INFOS.MBR_ID_OID "
				+ "AND SEC_RIGHT_USERS.RU_TYPE = '15' "
				+ "AND ACCS_IN_MBRS.CSD_ACC_ID_OID = SEC_RIGHT_USERS.ACC_ID_OID "
				+ "AND SEC_GROSS_DIVIDEND.CSD_ACC_ID_OID = DECODE(SEC_RIGHT_USERS.SUB_ACC_CODE_OID,'RHNA',(SELECT SDR_ACC_ID_OID FROM PL_LIST WHERE   OBJID = SEC_RIGHT_USERS.PL_LIST_OID),ACCS_IN_MBRS.CSD_ACC_ID_OID) "
				+ "AND SEC_GROSS_DIVIDEND.CREATION_DATE < SEC_RIGHT_USERS.CREATION_DATE "
				+ "AND SEC_GROSS_DIVIDEND.RECORD_STATUS = 'A' "
				+ "AND (SEC_GROSS_DIVIDEND.OP_STAT = 'ON' OR SEC_GROSS_DIVIDEND.OP_STAT = 'IP') "
				+ "AND SEC_GROSS_DIVIDEND.CREATION_DATE =   "
				+ "(SELECT   MAX(SGD.CREATION_DATE) "
				+ "FROM SEC_GROSS_DIVIDEND SGD "
				+ "WHERE SGD.CSD_ACC_ID_OID = DECODE(SEC_RIGHT_USERS.SUB_ACC_CODE_OID,'RHNA',(SELECT SDR_ACC_ID_OID FROM PL_LIST WHERE   OBJID = SEC_RIGHT_USERS.PL_LIST_OID),ACCS_IN_MBRS.CSD_ACC_ID_OID) "
				+ "AND SGD.CREATION_DATE < SEC_RIGHT_USERS.CREATION_DATE "
				+ "AND SGD.RECORD_STATUS = 'A' "
				+ "AND (SGD.OP_STAT = 'ON' OR SGD.OP_STAT = 'IP') ) "
				+ "AND COUNTRIES.OBJID (+)= NVL(SEC_GROSS_DIVIDEND.COUNTRY_CODE_OID,'ZZZZZZ') "
				+ "AND (MEMBERS.MBR_ID = ? OR ? IS NULL) "
				+ "AND ISINS.ISIN BETWEEN NVL (?, ' ') AND NVL (?, 'ZZZZZZZZZZZZ') "
				+ "AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE LIKE ? "
				+ "AND (SEC_RU_INFOS.CAP_INC_DATE = TO_DATE (?, 'YYYYMMDD') OR ? IS NULL) "
				+ "AND (SEC_RU_INFOS.TRANS_DATE = TO_DATE (?, 'YYYYMMDD') OR ? IS NULL) "
				+ "GROUP BY ISINS.ISIN, "
				+ "ISINS.ISIN_DESC, "
				+ "SEC_ADDITIONAL_DEFS.ADD_DEF_CODE, "
				+ "SEC_GROSS_DIVIDEND.TITLE, "
				+ "NVL (SEC_GROSS_DIVIDEND.TAX_NO, ''), "
				+ "NVL (SEC_GROSS_DIVIDEND.TAX_DEPT, ''), "
				+ "NVL (SEC_GROSS_DIVIDEND.REPR_TITLE, ''), "
				+ "SEC_GROSS_DIVIDEND.ADDRESS, "
				+ "COUNTRIES.COUNTRY_DESC, "
				+ "ACCS_IN_MBRS.MBR_ACC_NO, "
				+ "SEC_RU_INFOS.TRANS_DATE, "
				+ "COUNTRIES.COUNTRY_CODE "
				+ "ORDER BY SEC_RU_INFOS.TRANS_DATE,ISINS.ISIN,SEC_GROSS_DIVIDEND.TITLE,SEC_ADDITIONAL_DEFS.ADD_DEF_CODE, ACCS_IN_MBRS.MBR_ACC_NO "
				+ ") A WHERE TOPLAM_BRUT_TEMETTU_TUTARI>0";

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
