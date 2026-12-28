/*
 * Created on 08.Eyl.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.cash.presentation.aurora;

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
public class RP144 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();

		String bankCode = bagIn.get("BANK_CODE").toString();
		String bankBranchCode = bagIn.get("BANK_BRANCH_CODE").toString();
		String accNo = bagIn.get("ACCOUNT_NO").toString();
		String mbrStart = bagIn.get("MBR_START").toString();
		String mbrEnd = bagIn.get("MBR_END").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("/* RP144 */");
		strSql.append(" SELECT CB.BANK_CODE||'-'||CBB.BRANCH_CODE||'-'||CBB.BRANCH_NAME MUHABIR_BANKA,CA.ACCOUNT_NO, ");
		strSql.append(" AK.MBR_ID, BALANCE,CUR.CURR_DESC ");
		strSql.append(" FROM CORRBANK_ACC_BALANCES CAB,CORRBANK_ACCOUNTS CA,BANK_BRANCHES CBB,BANKS CB,MEMBERS AK,CURRENCIES CUR ");
		strSql.append(" WHERE CAB.RECORD_STATUS='A' ");
		strSql.append(" AND CA.RECORD_STATUS='A' ");
		strSql.append(" AND CBB.RECORD_STATUS='A' ");
		strSql.append(" AND CB.RECORD_STATUS='A' ");
		strSql.append(" AND AK.RECORD_STATUS='A' ");
		strSql.append(" AND CUR.RECORD_STATUS='A' ");
		strSql.append(" AND CAB.CORRBANK_ACC_OID = CA.OBJID ");
		strSql.append(" AND CBB.OBJID = CA.BANK_BRANCH_OID ");
		strSql.append(" AND CB.OBJID = CBB.BANK_CODE_OID ");
		strSql.append(" AND CAB.MBR_ID_OID = AK.OBJID ");
		strSql.append(" AND CAB.CURR_CODE_OID = CUR.OBJID ");
		strSql.append(" AND CAB.BALANCE > 0 ");

		if (!bankCode.equals("")) {
			strSql.append(" AND CB.BANK_CODE LIKE ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bankCode);
		}

		if (!bankBranchCode.equals("")) {
			strSql.append(" AND CBB.BRANCH_CODE LIKE ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bankBranchCode);
		}

		if (!accNo.equals("")) {
			strSql.append(" AND CA.ACCOUNT_NO LIKE ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", accNo);
		}

		if (!mbrStart.equals("")) {
			strSql.append(" AND AK.MBR_ID >= NVL(?,' ') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrStart);
		}

		if (!mbrEnd.equals("")) {
			strSql.append(" AND AK.MBR_ID <= NVL(?,'ZZZZZZZZ') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrEnd);
		}

		strSql.append(" ORDER BY CB.BANK_CODE,CBB.BRANCH_CODE,CA.ACCOUNT_NO,AK.MBR_ID ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
