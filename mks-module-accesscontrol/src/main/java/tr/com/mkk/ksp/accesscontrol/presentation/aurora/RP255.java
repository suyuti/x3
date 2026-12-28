/*
 * Created on 13.Şub.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author cparlak
 * @author yyilmaz
 *
 */
public class RP255 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String mbrId = bagIn.get("AUTH_MBR_ID").toString();// yetki alinan uye
															// kodu
		String mbrUserCode = bagIn.get("USER_CODE").toString(); // yetki alan
																// kullanici
																// kodu
		String opType = bagIn.get("OP_TYPE").toString();

		int index = 0;
		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT /* RP255 MKK Kullanicisi Yetki Formu */ ");
		strSql.append(" MT.MSG_TYPE AS MSG_TYPE, MF.FUNC_DESC AS MSG_FUNCTION_DESC, ");
		strSql.append(" TO_CHAR(MUA.END_USER_AUTH_DATE,'DD/MM/YYYY') AS END_USER_AUTH_DATE, ");
		strSql.append(" MEM.MBR_ID AS AUTH_MBR, ");
		strSql.append(" MEM.TITLE AS AUTH_MEMBER_TITLE ");
		strSql.append(" FROM MBR_USER_AUTH_ENTRIES MUA, ");
		strSql.append(" MEMBERS MEM, ");
		strSql.append(" MBR_USERS MU, ");
		strSql.append(" MSG_FUNCTIONS MF, ");
		strSql.append(" MSG_TYPES MT ");
		strSql.append(" WHERE ");
		strSql.append(" MUA.RECORD_STATUS = 'A' ");
		strSql.append(" AND MEM.RECORD_STATUS = 'A' ");
		strSql.append(" AND MU.RECORD_STATUS = 'A' ");
		strSql.append(" AND MF.RECORD_STATUS = 'A' ");
		strSql.append(" AND MT.RECORD_STATUS = 'A' ");
		strSql.append(" AND MUA.AUTH_MBR_ID_OID = MEM.OBJID ");
		strSql.append(" AND MUA.MBR_USER_CODE_OID = MU.OBJID ");
		strSql.append(" AND MF.MSG_TYPE_OID = MT.OBJID ");
		strSql.append(" AND MUA.MSG_FUNCTION_OID = MF.OBJID ");
		strSql.append(" AND MUA.OP_STAT = 'GR' ");

		if (!"".equals(mbrId)) {
			strSql.append(" AND MEM.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}
		if (!"".equals(mbrUserCode)) {
			strSql.append(" AND MU.MBR_USERCODE = ? ");
			spOut.put("PARAMS", index++, "-1", mbrUserCode);
		}
		if (!"".equals(opType)) {
			strSql.append(" AND MUA.OP_TYPE = ? ");
			spOut.put("PARAMS", index++, "-1", opType);
		}
		strSql.append(" ORDER BY ");
		strSql.append(" MEM.MBR_ID, ");
		strSql.append(" MT.MSG_TYPE, ");
		strSql.append(" MF.FUNC_DESC ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}
}
