
package tr.com.mkk.ksp.etf.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP234 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();
		StringBuilder buff = new StringBuilder();

		buff.append("SELECT /* RP234 - Borsa Yatirim Fonu Bakiye Raporu */ ");
		buff.append("TO_CHAR(EB.BALANCE_DATE,'DD/MM/YYYY') TARIH, ");
		buff.append("MBR.MBR_ID UYE, ");
		buff.append("I.ISIN ISIN, ");
		buff.append("SAD.ADD_DEF_CODE EKTANIM, ");
		buff.append("EB.GROSS_BALANCE BRUTBAKIYE, ");
		buff.append("EB.NET_BALANCE NETBAKIYE ");
		buff.append("FROM ");
		buff.append("ETF_BALANCES EB, ");
		buff.append("ISINS_MICS IM, ");
		buff.append("ISINS I, ");
		buff.append("SEC_ADDITIONAL_DEFS SAD, ");
		buff.append("MEMBERS MBR ");
		buff.append("WHERE ");
		buff.append("EB.ISIN_MIC_OID = IM.OBJID ");
		buff.append("AND IM.ISIN_OID  = I.OBJID ");
		buff.append("AND EB.ADD_DEF_CODE_OID =  SAD.OBJID ");
		buff.append("AND EB.MBR_ID_OID = MBR.OBJID ");
		buff.append("AND EB.RECORD_STATUS = 'A' ");
		buff.append("AND IM.RECORD_STATUS = 'A' ");
		buff.append("AND I.RECORD_STATUS = 'A' ");
		buff.append("AND SAD.RECORD_STATUS = 'A' ");
		buff.append("AND MBR.RECORD_STATUS = 'A' ");

		String mbrId = bagIn.get("MBR_ID").toString();
		if (!mbrId.equals("")) {
			buff.append("AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		String startDate = bagIn.get("START_DATE").toString();
		String endDate = bagIn.get("END_DATE").toString();
		if (!startDate.equals("") && !endDate.equals("")) {
			buff.append("AND EB.BALANCE_DATE BETWEEN TO_DATE(?, 'YYYYMMDD') AND TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", startDate);
			spOut.put("PARAMS", index++, "-1", endDate);
		}
		else if (!startDate.equals("") && endDate.equals("")) {
			buff.append("AND EB.BALANCE_DATE >= TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", startDate);
		}
		else if (!endDate.equals("") && startDate.equals("")) {
			buff.append("AND EB.BALANCE_DATE <= TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", endDate);
		}

		String isin = bagIn.get("ISIN").toString();
		if (!isin.equals("")) {
			buff.append("AND I.ISIN = ? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}

		String addDefCode = bagIn.get("ADD_DEF_CODE").toString();
		if (!addDefCode.equals("")) {
			buff.append("AND SAD.ADD_DEF_CODE = ? ");
			spOut.put("PARAMS", index++, "-1", addDefCode);
		}

		spOut.put("SQL_STR", buff.toString());
		return spOut;
	}
}
