package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP178 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		strSql.append("SELECT /* RP178 - Aylık Hesap Durumu Gönderilecek Yatırımcı Adres Raporu */ ");
		strSql.append("INV.REGISTRY_NO SICIL_NO, ");
		strSql.append("DECODE(ASN.PRINT_STAT,'Y','EVET','N','HAYIR') BASIM_DURUMU, ");
		strSql.append("TRIM(INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE) AD_SOYAD_UNVAN, ");
		strSql.append("C.CITY_DESC IL, ");
		strSql.append("CN.COUNTY_DESC ILCE, ");
		strSql.append("TRIM(A.ADDRESS1 || ' ' || A.ADDRESS2 || ' ' || A.ADDRESS3) ADRES, ");
		strSql.append("A.DISTRICT SEMT, ");
		strSql.append("A.POSTAL_CODE POSTA_KODU ");
		strSql.append("FROM ");
		strSql.append("ACC_STAT_NOTIFS ASN, INVESTORS INV, ADDRESSES A, CITIES C, COUNTIES CN,MEMBERS M, ACCOUNT_IDENTITIES AI  ");
		strSql.append("WHERE ");
		strSql.append("ASN.REGISTRY_NO_OID = INV.OBJID ");
		strSql.append("AND A.REGISTRY_NO_OID = INV.OBJID ");
		strSql.append("AND A.CITY_ID_OID = C.OBJID ");
		strSql.append("AND A.TOWNSHIP = CN.COUNTY_CODE ");
		strSql.append(" AND AI.RECORD_STATUS='A' ");
		strSql.append(" AND M.RECORD_STATUS='A' ");
		strSql.append(" AND AI.mbr_id_oid = m.objid ");
		strSql.append(" AND AI.REGISTRY_NO_OID = inv.objid ");

		String accStat = bagIn.get("PRINT_STAT").toString();
		if (!accStat.equals("")) {
			strSql.append("AND ASN.PRINT_STAT = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accStat);
		}

		String regNo = bagIn.get("REG_NO").toString();
		String regNo2 = bagIn.get("REG_NO2").toString();
		if (!regNo.equals("")) {
			if (regNo2.equals(""))
				regNo2 = regNo;
			if (regNo.equals(regNo2)) {
				strSql.append(" AND INV.REGISTRY_NO = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
			}
			else {
				strSql.append("AND INV.REGISTRY_NO BETWEEN NVL(?, '%') AND NVL(?, '%') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo);
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", regNo2);
			}
		}

		strSql.append("AND INV.RECORD_STATUS = 'A' ");
		strSql.append("AND ASN.RECORD_STATUS = 'A' ");
		strSql.append("AND A.RECORD_STATUS ='A' ");
		strSql.append("AND C.RECORD_STATUS ='A' ");
		strSql.append("AND CN.RECORD_STATUS ='A' ");

		if (bagIn.existsBagKey("IS_TEST_USER") && "1".equals(bagIn.get("IS_TEST_USER").toString())) {
			strSql.append(" and M.MBR_ID = '" + bagIn.get("MEMBER_TEST").toString() + "'");
		}

		strSql.append("ORDER BY REGISTRY_NO ASC ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
