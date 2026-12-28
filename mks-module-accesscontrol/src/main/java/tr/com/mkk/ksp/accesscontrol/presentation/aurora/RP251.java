package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP251 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String mbrId = bagIn.get("UYE_KODU").toString();
		String roleCode = bagIn.get("ROL_KODU").toString();
		String rdRecordStatus = bagIn.get("ROL_KAYIT_DURUMU").toString();
		String mrdRecordStatus = bagIn.get("MESAJ_ISLEVI_KAYIT_DURUMU").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append(" SELECT m.TITLE UYE_UNVANI, ");
		strSql.append(" 	    rd.ROLE_CODE ROL_KODU, ");
		strSql.append(" 	    rd.ROLE_DESC ROL_ADI, ");
		strSql.append("		decode(rd.RECORD_STATUS, 'A', 'Aktif', 'D', 'Pasif',rd.record_status) ROL_KAYIT_DURUMU,  ");
		strSql.append(" 	    mf.MSG_FUNCTION MESAJ_ADI, ");
		strSql.append("		mf.FUNC_DESC ISLEV_ADI, ");
		strSql.append("		decode(mrd.RECORD_STATUS, 'A', 'Aktif', 'D', 'Pasif',mrd.record_status) MESAJ_ISLEVI_KAYIT_DURUMU,  ");
		strSql.append("		to_char(mrd.ENTRANCE_DATE,'dd/MM/yyyy') EKLENME_TARIHI, ");
		strSql.append("		to_char(mrd.CANCEL_DATE,'dd/MM/yyyy') SILINME_TARIHI  ");
		strSql.append(" FROM   ROLE_DEFS rd , MBR_ROLE_DEFS mrd , MEMBERS m , MSG_FUNCTIONS mf ");
		strSql.append(" WHERE  1=1 AND ");
		strSql.append(" 	    m.RECORD_STATUS='A' AND ");
		strSql.append(" 	    mf.RECORD_STATUS='A'AND ");
		strSql.append(" 	    mrd.MBR_ID_OID=m.OBJID AND  ");
		strSql.append(" 	    mrd.ROLE_CODE_OID=rd.OBJID AND ");
		strSql.append(" 	    mrd.MSG_FUNCTION_OID=mf.OBJID  ");

		if (!"".equals(mbrId)) {
			strSql.append(" 	AND m.MBR_ID = ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}

		if (!"".equals(roleCode)) {
			strSql.append(" 	AND rd.ROLE_CODE = ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", roleCode);
		}

		if (!"".equals(mrdRecordStatus)) {
			strSql.append(" 	AND mrd.RECORD_STATUS = ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mrdRecordStatus);
		}
		if (!"".equals(rdRecordStatus)) {
			strSql.append(" 	AND rd.RECORD_STATUS = ?");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", rdRecordStatus);
		}

		strSql.append(" order by rd.ROLE_CODE ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
