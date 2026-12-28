/*
 * Created on 07.Tem.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author ManoWaR
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class RP179 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String opMbrId = bagIn.get("opMbrId").toString();
		String ppAccNo1 = bagIn.get("ppAccNo1").toString();
		String ppAccNo2 = bagIn.get("ppAccNo2").toString();
		String dtOpstat = bagIn.get("dtOpstat").toString();
		String sicilNo1 = bagIn.get("sicilNo1").toString();
		String sicilNo2 = bagIn.get("sicilNo2").toString();
		String opStat = bagIn.get("opStat").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("/* RP179 */");
		strSql.append(" SELECT GDIV.GDR_REFNO as REF_NO, ");
		strSql.append(" M.MBR_ID as MBR_ID, ");
		strSql.append(" AIM.MBR_ACC_NO as ACCOUNT_NO, ");
		strSql.append(" DECODE(GDIV.REPR_FLAG,'Y','EVET','N', 'HAYIR') AS HAS_DT, ");
		strSql.append(" GDIV.TAX_NO AS TAX_NO, ");
		strSql.append(" GDIV.TAX_DEPT AS TAX_DEPT, ");
		strSql.append(" NVL(GDIV.TITLE,' ') AS TITLE, ");
		strSql.append(" NVL(GDIV.REPR_TITLE,' ') AS REPR_TITLE, ");
		strSql.append(" NVL(C.COUNTRY_DESC,' ') AS COUNTRY, ");
		strSql.append(" GDIV.ADDRESS,DECODE(GDIV.OP_STAT,'ON','ONAY','IP', 'IPTAL','GR','GIRIS') AS STAT, ");
		strSql.append(" DECODE(A.ACC_OP_STAT,'S', 'Üye de geçici işlem yapamaz','A', 'Normal işlem yapabilir','P', 'Kapalı') AS OP_STAT ");
		strSql.append("	FROM ");
		strSql.append(" SEC_GROSS_DIVIDEND GDIV, ");
		strSql.append(" MEMBERS M, ");
		strSql.append(" ACCS_IN_MBRS AIM, ");
		strSql.append(" COUNTRIES C, ");
		strSql.append(" INVESTORS INV, ");
		strSql.append(" ACCOUNTS A, ");
		strSql.append(" ACCOUNT_IDENTITIES AI ");
		strSql.append(" WHERE ");
		strSql.append(" GDIV.RECORD_STATUS = 'A' ");
		strSql.append(" AND INV.RECORD_STATUS = 'A' ");
		strSql.append(" AND AI.RECORD_STATUS = 'A' ");
		strSql.append(" AND C.RECORD_STATUS (+)= 'A' ");
		strSql.append(" AND M.RECORD_STATUS = 'A'  ");
		strSql.append(" AND AIM.RECORD_STATUS = 'A' ");
		strSql.append(" AND GDIV.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		strSql.append(" AND GDIV.CSD_ACC_ID_OID = A.OBJID ");
		strSql.append(" AND M.OBJID = AIM.MBR_ID_OID ");
		strSql.append(" AND C.OBJID (+)= NVL(GDIV.COUNTRY_CODE_OID,'ZZZZZZ') ");
		strSql.append(" AND AI.REGISTRY_NO_OID = INV.OBJID ");
		strSql.append(" AND AI.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");

		if (opMbrId != null && !opMbrId.equals("")) {
			strSql.append(" AND (M.MBR_ID = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opMbrId);
		}

		if (!(ppAccNo1.equals("") || ppAccNo2.equals(""))) {
			strSql.append(" AND ((AIM.MBR_ACC_NO >= ? ) AND (AIM.MBR_ACC_NO <= ? )) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppAccNo1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppAccNo2);
		}

		if (!dtOpstat.equals("")) {
			strSql.append(" AND (GDIV.OP_STAT = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtOpstat);
		}

		if (!(sicilNo1.equals("") || sicilNo2.equals(""))) {
			strSql.append(" AND ((INV.REGISTRY_NO >= ?) AND (INV.REGISTRY_NO <= ? )) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sicilNo1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sicilNo2);
		}

		if (!opStat.equals("")) {
			strSql.append(" AND (A.ACC_OP_STAT = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", opStat);
		}

		strSql.append(" ORDER BY AIM.MBR_ACC_NO ASC ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
