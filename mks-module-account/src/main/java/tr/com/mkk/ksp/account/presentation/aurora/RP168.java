
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP168 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		StringBuilder strSql = new StringBuilder();

		SP spOut = new SP();
		strSql.append("SELECT /* RP168 - Hesap Bilgileri Değişiklik Raporu */ M.MBR_ID MBR_ID, ");
		strSql.append(
				"AIM.MBR_ACC_NO MBR_ACC_NO, INV.REGISTRY_NO REGISTRY_NO , DECODE(INV.TITLE,'',INV.FIRST_NAME||' '||INV.LAST_NAME,INV.TITLE) TITLE, ");
		strSql.append("NVL(I.ISIN, 'HEPSİ') ISIN, NVL(I.ISIN_DESC,'HEPSİ') ISIN_DESC, TO_CHAR(II.CREATION_DATE,'DD/MM/YYYY') CREATION_DATE ");
		strSql.append("FROM INVESTOR_INVISIBLE II, ");
		strSql.append("ACCOUNTS A, ACCS_IN_MBRS AIM, MEMBERS M, ISINS I , ACCOUNT_IDENTITIES AI, INVESTORS INV ");
		strSql.append("WHERE ");
		strSql.append("II.CSD_ACC_ID_OID = A.OBJID ");
		strSql.append("AND A.OBJID = AIM.CSD_ACC_ID_OID ");
		strSql.append("AND M.OBJID = AIM.MBR_ID_OID ");
		strSql.append("AND INV.OBJID = AI.REGISTRY_NO_OID ");
		strSql.append("AND AI.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		strSql.append("AND II.ISIN_OID = I.OBJID(+) ");
		strSql.append("AND II.RECORD_STATUS = 'A' ");
		strSql.append("AND A.RECORD_STATUS = 'A' ");
		strSql.append("AND AIM.RECORD_STATUS = 'A' ");
		strSql.append("AND M.RECORD_STATUS = 'A' ");
		strSql.append("AND AI.RECORD_STATUS = 'A' ");
		strSql.append("AND INV.RECORD_STATUS = 'A' ");
		strSql.append("AND I.RECORD_STATUS (+)= 'A' ");

		String mbrId = bagIn.get("MBR_ID").toString();
		// MKK ise boş gönderilip tüm üyeler için yapılabilir
		if (!mbrId.equals("")) {
			strSql.append("AND M.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}

		String accNo = bagIn.get("MBR_ACC_NO").toString();
		String accNo2 = bagIn.get("MBR_ACC_NO2").toString();
		if (!accNo.equals("")) {
			if (accNo2.equals(""))
				accNo2 = accNo;
			if (accNo.equals(accNo2)) {
				strSql.append(" AND AIM.MBR_ACC_NO = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accNo);
			}
			else {
				strSql.append("AND AIM.MBR_ACC_NO BETWEEN NVL(?, '%') AND NVL(?, '%') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accNo);
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accNo2);
			}
		}
		String isin = bagIn.get("ISIN").toString();
		String isin2 = bagIn.get("ISIN2").toString();
		if (!isin.equals("") || !isin2.equals("")) {
			if (isin.equals("")) {
				strSql.append("AND I.ISIN <= ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin2);
			}
			else if (isin2.equals("")) {
				strSql.append("AND I.ISIN >= ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			else if (isin.equals(isin2)) {
				strSql.append("AND I.ISIN = ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			else {
				strSql.append("AND I.ISIN BETWEEN ? AND ? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin2);
			}
		}

		// Kısıtlama tarihi 1
		String creationDate1 = bagIn.get("CREATION_DATE1").toString();
		// Kısıtlama tarihi 2
		String creationDate2 = bagIn.get("CREATION_DATE2").toString();
		if (!creationDate1.equals("") && !creationDate2.equals("")) {
			strSql.append("AND II.CREATION_DATE BETWEEN TO_DATE ( ?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", creationDate1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", creationDate2);
		}
		else if (!creationDate1.equals("") && creationDate2.equals("")) {
			strSql.append("AND II.CREATION_DATE > TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", creationDate1);
		}
		else if (creationDate1.equals("") && !creationDate2.equals("")) {
			strSql.append("AND II.CREATION_DATE < TO_DATE ( ?, 'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", creationDate2);
		}

		String mkkSicilNo = bagIn.get("MKK_SICIL_NO").toString();
		if (!mkkSicilNo.equals("")) {
			strSql.append("AND INV.REGISTRY_NO=?  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mkkSicilNo);
		}

		strSql.append("ORDER BY MBR_ACC_NO ASC ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
