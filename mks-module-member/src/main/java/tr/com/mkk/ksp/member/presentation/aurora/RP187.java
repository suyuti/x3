
package tr.com.mkk.ksp.member.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP187 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		strSql.append("SELECT /* RP187 - Banka Şube Bilgileri Raporu */ MBR.MBR_ID UYE_KODU, ");
		strSql.append("MBR.TITLE  UYE_UNVANI, ");
		strSql.append("MC.MBR_CLASS_DESC UYE_TURU, ");
		strSql.append("MT.MBR_TYPE_DESC UYE_TIPI, ");
		strSql.append("BB.BRANCH_CODE SUBE_KODU, ");
		strSql.append("EB.BANK_CODE EMKT_BANKA_KODU, ");
		strSql.append("EBB.BRANCH_CODE EMKT_SUBE_KODU, ");
		strSql.append("MHB.BANK_CODE MHBR_BANKA_KODU, ");
		strSql.append("MHBB.BRANCH_CODE MHBR_SUBE_KODU, ");
		strSql.append("MBD.BANK_ACC_NO MHBR_HESAP_NO ");
		strSql.append("FROM ");
		strSql.append(
				"MEMBERS MBR, BANK_BRANCHES BB, BANKS EB, BANK_BRANCHES EBB, MBR_BANK_DETAILS MBD, BANKS MHB, BANK_BRANCHES MHBB, MEMBER_TYPES MT, MEMBER_CLASSES MC ");
		strSql.append("WHERE ");
		strSql.append("BB.OBJID (+) =MBR.BANK_BRANCH_OID ");
		strSql.append("AND EB.OBJID (+) = MBR.EMKT_BANK_OID ");
		strSql.append("AND EBB.OBJID (+) = MBR.EMKT_BANK_BRANCH_OID ");
		strSql.append("AND MBD.MBR_ID_OID (+)= MBR.OBJID ");
		strSql.append("AND MHBB.OBJID (+) = MBD.BRANCH_CODE_OID ");
		strSql.append("AND MHB.OBJID (+) = MHBB.BANK_CODE_OID ");
		strSql.append("AND MBR.MBR_TYPE_CODE_OID = MT.OBJID ");
		strSql.append("AND MBR.MBR_CLASS_CODE_OID = MC.OBJID ");
		strSql.append("AND MBR.RECORD_STATUS='A' ");
		strSql.append("AND BB.RECORD_STATUS(+)='A' ");
		strSql.append("AND EB.RECORD_STATUS(+)='A' ");
		strSql.append("AND MBD.RECORD_STATUS(+)='A' ");
		strSql.append("AND MHB.RECORD_STATUS(+)='A' ");
		strSql.append("AND MHBB.RECORD_STATUS(+)='A' ");

		String mbrId = bagIn.existsBagKey("MBR_ID") ? bagIn.get("MBR_ID").toString() : "";
		if (!mbrId.equals("")) {
			strSql.append("AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrId);
		}

		String mbrClassCode = bagIn.existsBagKey("MBR_CLASS_CODE") ? bagIn.get("MBR_CLASS_CODE").toString() : "";
		if (!mbrClassCode.equals("")) {
			strSql.append("AND MC.MBR_CLASS_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrClassCode);
		}

		String mbrTypeCode = bagIn.existsBagKey("MBR_TYPE_CODE") ? bagIn.get("MBR_TYPE_CODE").toString() : "";
		if (!mbrTypeCode.equals("")) {
			strSql.append("AND MT.MBR_TYPE_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrTypeCode);
		}

		// strSql.append("ORDER BY REGISTRY_NO ASC ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
