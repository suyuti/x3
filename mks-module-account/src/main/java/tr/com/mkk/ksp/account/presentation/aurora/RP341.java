
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP341 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException, KSPException {

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		strSql.append("SELECT /* RP341 SORGU KAYITLARI RAPORU*/ ");
		strSql.append("TO_CHAR(M.RECEIVED_DATE,'DD/MM/YYYY') RECEIVED_DATE, ");
		strSql.append("MU.MBR_USERCODE, ");
		strSql.append("MF.FUNC_DESC  ISLEM_TIPI, ");
		strSql.append("COUNT(MU.MBR_USERCODE) SORGU_ADEDI ");

		strSql.append("FROM ");
		strSql.append("MESSAGES M, ");
		strSql.append("MEMBERS MBR, ");
		strSql.append("MSG_FUNCTIONS MF, ");
		strSql.append("MBR_USERS MU, ");
		strSql.append("MKK_DEPARTMENTS MD ");

		strSql.append("WHERE ");
		strSql.append("M.MSG_FUNCTION_OID = MF.OBJID ");
		strSql.append("AND M.SDR_USERCODE_OID = MU.OBJID ");
		strSql.append("AND MU.DEPARTMENT_OID = MD.OBJID ");
		strSql.append("AND MD.DEPARTMENT_CODE IN ('HHM','HHY') ");
		strSql.append("AND M.RECORD_STATUS = 'A' ");
		strSql.append("AND MF.RECORD_STATUS = 'A' ");
		strSql.append("AND MU.RECORD_STATUS(+) = 'A' ");
		strSql.append("AND MBR.RECORD_STATUS(+) = 'A' ");
		strSql.append("AND MBR.OBJID = M.SDR_MBR_ID_OID ");

		if (!"".equals(bagIn.get("MEMBER").toString())) {
			strSql.append("AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MEMBER").toString());
		}

		String mbrUser = bagIn.get("MBR_USERCODE").toString();
		if (!"".equals(mbrUser)) {
			strSql.append("AND MU.MBR_USERCODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrUser);
		}

		String msgFunction = bagIn.get("MSG_FUNCTION").toString();
		if (!"".equals(msgFunction)) {
			strSql.append("AND MF.MSG_FUNCTION = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgFunction);
		}
		else {
			strSql.append("AND MF.MSG_FUNCTION IN ('TH104_QUERY_INVESTOR','DORMANT_ACCOUNTS_ENTRY_CSV','INV_BALANCES_BULK_QUERY_CSV')");
		}

		String receivedDate1 = bagIn.get("RECEIVED_DATE1").toString();
		String receivedDate2 = bagIn.get("RECEIVED_DATE2").toString();

		if (!receivedDate1.equals("") && !receivedDate2.equals("")) {
			strSql.append("AND M.RECEIVED_DATE BETWEEN TO_DATE ( ?, 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') +.99999 ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", receivedDate1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", receivedDate2);
		}

		strSql.append("GROUP BY M.RECEIVED_DATE,MU.MBR_USERCODE,MF.FUNC_DESC order by M.RECEIVED_DATE desc ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
