package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP405 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		// RP405 Üye Teknik Yetkili İletişim Bilgileri Raporu

		String mbrId = bagIn.get("MBR_ID").toString();


		SP spOut = new SP();
		StringBuilder strSql = new StringBuilder();

		strSql.append("SELECT  	MBR.MBR_ID 		UYE_KODU, ");
		strSql.append("		   	MBR.TITLE 		UYE_UNVANI, ");
		strSql.append("		   	MAC.FIRSTNAME 	AD, ");
		strSql.append("			MAC.SURNAME 	SOYAD, ");
		strSql.append("			MAC.TEL 		TELEFON,	");
		strSql.append("			MAC.EMAIL 		EMAIL ");
		strSql.append("FROM MBR_AUTH_CONTACTS MAC, MEMBERS MBR ");
		strSql.append("WHERE     MBR.OBJID 				= MAC.MBR_ID_OID	");
		strSql.append(" 	 AND MBR.RECORD_STATUS 		= 'A' ");
		strSql.append(" 	 AND MAC.RECORD_STATUS 		= 'A' ");
		strSql.append(" 	 AND MAC.OP_STAT	 		= 'ON' ");
		strSql.append(" 	 AND MAC.COMMUNICATION_TYPE = 'TY' ");
		if (!mbrId.equals("")) {
			strSql.append("AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", 0, "-1", mbrId);
		}
		strSql.append(" ORDER BY UYE_KODU, AD, SOYAD ASC");
		spOut.put("SQL_STR", strSql.toString());

		return spOut;
	}
}
