
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP177 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		strSql.append("SELECT /* RP177 - Aylık Hesap Durumu Gönderilecek Yatırımcı Listesi Bilgi Raporu */ ");
		strSql.append("INV.REGISTRY_NO REGISTRY_NO, ");
		strSql.append("DECODE(ASN.PRINT_STAT,'Y','EVET','N','HAYIR') PRINT_STAT, ");
		strSql.append("TO_CHAR(ASN.PRINT_DATE,'DD/MM/YYYY') PRINT_DATE, ");
		strSql.append("TO_CHAR(ASN.ACC_STAT_DATE,'DD/MM/YYYY') ACC_STAT_DATE, ");
		strSql.append("ASN.POSTAL_BARCODE BARCODE, ");
		strSql.append("ASN.NOTIF_ADDRESS ADDRESS, ");
		strSql.append("DECODE(ASN.ACCESS_STAT,'Y','EVET','N','HAYIR','B','BULUNAMADI','') ACCESS_STAT, ");
		strSql.append("TO_CHAR(ASN.REFUSAL_DATE,'DD/MM/YYYY') REFUSAL_DATE ");
		strSql.append("FROM ");
		strSql.append("ACC_STAT_NOTIFS ASN, INVESTORS INV,MEMBERS M, ACCOUNT_IDENTITIES AI  ");
		strSql.append("WHERE ");
		strSql.append("ASN.REGISTRY_NO_OID = INV.OBJID ");
		strSql.append(" AND AI.RECORD_STATUS='A' ");
		strSql.append(" AND M.RECORD_STATUS='A' ");
		strSql.append(" AND AI.mbr_id_oid = m.objid ");
		strSql.append(" AND AI.REGISTRY_NO_OID = inv.objid ");

		String printDate1 = bagIn.get("PRINT_DATE").toString();
		String printDate2 = bagIn.get("PRINT_DATE2").toString();
		if (!printDate1.equals("") && !printDate2.equals("")) {
			strSql.append("AND ASN.PRINT_DATE BETWEEN TO_DATE ( ?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", printDate1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", printDate2);
		}
		else if (!printDate1.equals("") && printDate2.equals("")) {
			strSql.append("AND ASN.PRINT_DATE >= TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", printDate1);
		}
		else if (printDate1.equals("") && !printDate2.equals("")) {
			strSql.append("AND ASN.PRINT_DATE <= TO_DATE ( ?, 'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", printDate2);
		}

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

		String accStatDate1 = bagIn.get("ACC_STAT_DATE").toString();
		String accStatDate2 = bagIn.get("ACC_STAT_DATE2").toString();
		if (!accStatDate1.equals("") && !accStatDate2.equals("")) {
			strSql.append("AND ASN.ACC_STAT_DATE BETWEEN TO_DATE ( ?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accStatDate1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accStatDate2);
		}
		else if (!accStatDate1.equals("") && accStatDate2.equals("")) {
			strSql.append("AND ASN.ACC_STAT_DATE >= TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accStatDate1);
		}
		else if (accStatDate1.equals("") && !accStatDate2.equals("")) {
			strSql.append("AND ASN.ACC_STAT_DATE <= TO_DATE ( ?, 'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accStatDate2);
		}

		String barcode = bagIn.get("BARCODE").toString();
		if (!barcode.equals("")) {
			strSql.append("AND ASN.POSTAL_BARCODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", barcode);
		}

		String accessStat = bagIn.get("ACCESS_STAT").toString();
		if (!accessStat.equals("")) {
			strSql.append("AND ASN.ACCESS_STAT = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accessStat);
		}

		String refusalDate1 = bagIn.get("REFUSAL_DATE").toString();
		String refusalDate2 = bagIn.get("REFUSAL_DATE2").toString();
		if (!refusalDate1.equals("") && !refusalDate2.equals("")) {
			strSql.append("AND ASN.REFUSAL_DATE BETWEEN TO_DATE ( ?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", refusalDate1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", refusalDate2);
		}
		else if (!refusalDate1.equals("") && refusalDate2.equals("")) {
			strSql.append("AND ASN.REFUSAL_DATE >= TO_DATE ( ?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", refusalDate1);
		}
		else if (refusalDate1.equals("") && !refusalDate2.equals("")) {
			strSql.append("AND ASN.REFUSAL_DATE <= TO_DATE ( ?, 'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", refusalDate2);
		}

		strSql.append("AND INV.RECORD_STATUS = 'A' ");
		strSql.append("AND ASN.RECORD_STATUS = 'A' ");

		if (bagIn.existsBagKey("IS_TEST_USER") && "1".equals(bagIn.get("IS_TEST_USER").toString())) {
			strSql.append(" and M.MBR_ID = '" + bagIn.get("MEMBER_TEST").toString() + "'");
		}
		strSql.append("ORDER BY REGISTRY_NO ASC ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
