package tr.com.mkk.ksp.member.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP372 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String anaUye = bagIn.get("ANA_UYE").toString();
		String iliskiliUye = bagIn.get("ILISKILI_UYE").toString();
		String iliskiTipi = bagIn.get("ILISKI_TIPI").toString();

		int index = 0;
		SP spOut = new SP();

		StringBuilder strSql = new StringBuilder();

		strSql.append("SELECT M1.MBR_ID ANA_UYE, ");
		strSql.append("M1.TITLE ANA_UYE_UNVANI, ");
		strSql.append("M2.MBR_ID ILISKILI_UYE, ");
		strSql.append("M2.TITLE ILISKILI_UYE_UNVANI, ");
		strSql.append("MRT.RELATION_DESC ILISKI_TIPI ");
		strSql.append("FROM MEMBER_RELATIONS mr, ");
		strSql.append("MEMBER_RELATION_TYPES mrt, ");
		strSql.append("MEMBERS m1, ");
		strSql.append("MEMBERS m2 ");
		strSql.append("WHERE     MR.RECORD_STATUS = 'A' ");
		strSql.append("AND MRT.RECORD_STATUS = 'A' ");
		strSql.append("AND M1.RECORD_STATUS = 'A' ");
		strSql.append("AND M2.RECORD_STATUS = 'A' ");
		strSql.append("AND MR.MAIN_MBR_ID_OID = M1.OBJID ");
		strSql.append("AND MR.REL_MBR_ID_OID = M2.OBJID ");
		strSql.append("AND MR.MBR_REL_TYPE_OID = MRT.OBJID ");

		if (!anaUye.equals("")) {
			strSql.append("AND M1.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", anaUye);
		}

		if (!iliskiliUye.equals("")) {
			strSql.append("AND M2.MBR_ID  = ? ");
			spOut.put("PARAMS", index++, "-1", iliskiliUye);
		}

		if (!iliskiTipi.equals("")) {
			strSql.append("AND MRT.RELATION_CODE = ? ");
			spOut.put("PARAMS", index++, "-1", iliskiTipi);
		}

		strSql.append(" order by M1.MBR_ID, M2.MBR_ID ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
