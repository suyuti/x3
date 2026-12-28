
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP024 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		StringBuilder strSql = new StringBuilder();

		strSql.append("SELECT /* RP024 - Uye Sicil Bilgileri Raporu */ DISTINCT ");
		strSql.append("MBR.MBR_ID UYEKODU, ");
		strSql.append("MBR.TITLE  UYEUNVAN, ");
		strSql.append("MC.MBR_CLASS_DESC UYETURU, ");
		strSql.append("MT.MBR_TYPE_DESC UYETIP, ");
		strSql.append("MS.MBR_STATUS_DESC UYESTATUSU, ");
		strSql.append("MSD.MEMBER_STATUSES_DESC UYE_STATU_ACIKLAMASI , ");
		strSql.append("MIC.MIC MICKODU, ");
		strSql.append("MMD.CH_MBR_CODE TAKASKODU, ");
		strSql.append("MMD.EXCH_MBR_CODE BORSAKODU, ");
		strSql.append("MBR.TAXOFFICE VERGIDAIRESI, ");
		strSql.append("MBR.TAX_NO VERGIKIMLIKNO, ");
		strSql.append("MBR.ALO_MKK_CODE ALO_MKK_KODU, ");
		strSql.append("MBR.TRD_REG_OFFICE TICARET_SICIL_DAIRESI, ");
		strSql.append("TO_CHAR(MBR.TRD_REG_DATE,'DD.MM.YYYY') TICARET_SICIL_TARIHI, ");
		strSql.append("MBR.TRD_REG_NO TICARET_SICIL_NO , ");
		strSql.append("MBR.IVR_CODE IVRKODU ");

		strSql.append("FROM ");
		strSql.append("MEMBERS MBR, ");
		strSql.append("MEMBERS MBR2, ");
		strSql.append("MEMBER_CLASSES MC, ");
		strSql.append("MEMBER_TYPES MT, ");
		strSql.append("MEMBER_STATUSES MS, ");
		strSql.append("MEMBER_STATUSES_DESC MSD, ");
		strSql.append("MBR_TYPES_CLASSES MTC, ");
		strSql.append("MICS MIC, ");
		strSql.append("MBR_MIC_DEFS MMD ");

		strSql.append("WHERE ");
		strSql.append("MBR.RECORD_STATUS='A' ");
		strSql.append("AND MBR2.RECORD_STATUS='A' ");
		strSql.append("AND MC.RECORD_STATUS='A' ");
		strSql.append("AND MT.RECORD_STATUS='A' ");
		strSql.append("AND MTC.RECORD_STATUS='A' ");
		strSql.append("AND MIC.RECORD_STATUS(+)='A' ");
		strSql.append("AND MMD.RECORD_STATUS(+)='A' ");
		strSql.append("AND MS.RECORD_STATUS='A' ");
		strSql.append("AND MSD.RECORD_STATUS='A' ");
		strSql.append("AND MBR.MBR_STATUS_CODE_OID = MS.OBJID ");
		strSql.append("AND MBR.MBR_STATUSES_DESC_CODE_OID  = MSD.OBJID(+) ");
		strSql.append("AND MBR.OP_MBR_ID_OID=MBR2.OBJID  ");
		strSql.append("AND MBR.MBR_CLASS_CODE_OID=MC.OBJID ");
		strSql.append("AND MBR.MBR_TYPE_CODE_OID=MT.OBJID ");
		strSql.append("AND MTC.MBR_CLASS_CODE_OID=MC.OBJID ");
		strSql.append("AND MTC.MBR_TYPE_CODE_OID=MT.OBJID ");
		strSql.append("AND MMD.MBR_ID_OID(+)=MBR.OBJID ");
		strSql.append("AND MMD.MIC_OID=MIC.OBJID(+) ");

		String mbrId = bagIn.get("MBR_ID").toString();
		if (!mbrId.equals("")) {
			strSql.append("AND MBR.MBR_ID LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		String mbrClassCode = bagIn.get("MBR_CLASS_CODE").toString();
		if (!mbrClassCode.equals("")) {
			strSql.append("AND MC.MBR_CLASS_CODE LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", mbrClassCode);
		}

		String mbrTypeCode = bagIn.get("MBR_TYPE_CODE").toString();
		if (!mbrTypeCode.equals("")) {
			strSql.append("AND MT.MBR_TYPE_CODE LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", mbrTypeCode);
		}

		String mic = bagIn.get("MIC").toString();
		if (!mic.equals("")) {
			strSql.append("AND MIC.MIC LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", mic);
		}

		String chMbrCode = bagIn.get("CH_MBR_CODE").toString();
		if (!chMbrCode.equals("")) {
			strSql.append("AND MMD.CH_MBR_CODE LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", chMbrCode);
		}

		String exchMbrCode = bagIn.get("EXCH_MBR_CODE").toString();
		if (!exchMbrCode.equals("")) {
			strSql.append("AND MMD.EXCH_MBR_CODE LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", exchMbrCode);
		}

		String trdRegOffice = bagIn.get("TRD_REG_OFFICE").toString();
		if (!trdRegOffice.equals("")) {
			strSql.append("AND MBR.TRD_REG_OFFICE LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", trdRegOffice);
		}

		String taxOffice = bagIn.get("TAXOFFICE").toString();
		if (!taxOffice.equals("")) {
			strSql.append("AND MBR.TAXOFFICE LIKE NVL(?,'%') ");
			spOut.put("PARAMS", index++, "-1", taxOffice);
		}

		String uyeStatusu = bagIn.get("MBR_STATUS_CODE").toString();
		if (!uyeStatusu.equals("")) {
			strSql.append("AND MS.MBR_STATUS_CODE = ? ");
			spOut.put("PARAMS", index++, "-1", uyeStatusu);
		}

		String mbrStatusDescSubDesc = bagIn.get("MBR_STATUS_DESC_SUBDESC").toString();
		if (!"".equals(mbrStatusDescSubDesc)) {
			strSql.append(" AND  MSD.OBJID= ? ");
			spOut.put("PARAMS", index++, "-1", mbrStatusDescSubDesc);
		}

		strSql.append("ORDER BY ");
		strSql.append("MBR.MBR_ID, ");
		strSql.append("MBR.TITLE, ");
		strSql.append("MC.MBR_CLASS_DESC, ");
		strSql.append("MIC.MIC, ");
		strSql.append("MMD.CH_MBR_CODE, ");
		strSql.append("MMD.EXCH_MBR_CODE, ");
		strSql.append("MBR.TRD_REG_NO, ");
		strSql.append("MBR.TAXOFFICE, ");
		strSql.append("MBR.TAX_NO ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
