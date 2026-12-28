/*
 * Created on 20.Şub.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP028 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		StringBuilder strSql = new StringBuilder();

		String mbrId = bagIn.get("MBR_ID").toString();
		String mbrClassCode = bagIn.get("MBR_CLASS_CODE").toString();
		String mbrTypeCode = bagIn.get("MBR_TYPE_CODE").toString();
		String sectorCode = bagIn.get("SECTOR_CODE").toString();
		String subSectorCode = bagIn.get("SUB_SECTOR_CODE").toString();
		String countryCode = bagIn.get("COUNTRY_CODE").toString();

		strSql.append("SELECT /* RP028 - Uye Faaliyet Bilgileri Raporu */ ");
		strSql.append(" DISTINCT ");
		strSql.append(" MBR.MBR_ID UYE_KODU, ");
		strSql.append(" MBR.TITLE  UYE_UNVANI, ");
		strSql.append(" MC.MBR_CLASS_DESC UYE_TURU, ");
		strSql.append(" MT.MBR_TYPE_DESC UYE_TIPI, ");
		strSql.append(" SCTRS.SECTOR_DESC SEKTOR, ");
		strSql.append(" SSCTRS.SUB_SECTOR_DESC ALT_SEKTOR, ");
		strSql.append(" CNTRS.COUNTRY_DESC ULKE, ");
		strSql.append(" MS.MBR_STATUS_DESC UYESTATUSU, ");
		strSql.append(" MSD.MEMBER_STATUSES_DESC UYE_STATU_ACIKLAMASI, ");
		strSql.append(" TO_CHAR(MBR.MKK_REG_DATE,'DD/MM/YYYY') MKS_TANIMLANMA_TARIHI, ");
		strSql.append(" TO_CHAR(MBR.YKK_DATE,'DD/MM/YYYY') YKK_TARIHI, ");
		strSql.append(" MBR.YKK_NO YKK_NO, ");
		strSql.append(" TO_CHAR(MBR.GTB_DATE,'DD/MM/YYYY') GTB_YAZI_TARIHI, ");
		strSql.append(" MBR.GTB_NO GTB_YAZI_NO, ");
		strSql.append(" TO_CHAR(MBR.OUTGOING_DATE,'DD/MM/YYYY') GIDEN_YAZI_TARIHI, ");
		strSql.append(" MBR.OUTGOING_NO GIDEN_YAZI_NO ");
		strSql.append(" 	 FROM ");
		strSql.append(" MEMBERS MBR, ");
		strSql.append(" MEMBER_CLASSES MC, ");
		strSql.append(" MEMBER_TYPES MT, ");
		strSql.append(" SECTORS SCTRS, ");
		strSql.append(" SUB_SECTORS SSCTRS, ");
		strSql.append(" MBR_TYPES_CLASSES MTC, ");
		strSql.append(" COUNTRIES CNTRS, ");
		strSql.append(" MEMBER_STATUSES MS, ");
		strSql.append(" MEMBER_STATUSES_DESC MSD  ");
		strSql.append(" 	WHERE ");
		strSql.append(" MBR.RECORD_STATUS='A' ");
		strSql.append(" AND MC.RECORD_STATUS='A' ");
		strSql.append(" AND MT.RECORD_STATUS='A' ");
		strSql.append(" AND SCTRS.RECORD_STATUS='A' ");
		strSql.append(" AND SSCTRS.RECORD_STATUS='A' ");
		strSql.append(" AND MTC.RECORD_STATUS='A' ");
		strSql.append(" AND CNTRS.RECORD_STATUS='A' ");
		strSql.append(" AND MS.RECORD_STATUS='A' ");
		strSql.append(" AND MSD.RECORD_STATUS='A' ");
		strSql.append(" AND MS.OBJID (+)= MBR.MBR_STATUS_CODE_OID ");
		strSql.append(" AND MSD.OBJID (+) = MBR.MBR_STATUSES_DESC_CODE_OID ");
		strSql.append(" AND MBR.MBR_CLASS_CODE_OID=MC.OBJID ");
		strSql.append(" AND MBR.MBR_TYPE_CODE_OID=MT.OBJID ");
		strSql.append(" AND MTC.MBR_CLASS_CODE_OID=MC.OBJID ");
		strSql.append(" AND MTC.MBR_TYPE_CODE_OID=MT.OBJID ");
		strSql.append(" AND MBR.SECTOR_CODE_OID=SCTRS.OBJID ");
		strSql.append(" AND MBR.SUB_SECTOR_CODE_OID=SSCTRS.OBJID ");
		strSql.append(" AND SSCTRS.SECTOR_CODE_OID=SCTRS.OBJID ");
		strSql.append(" AND MBR.COUNTRY_CODE_OID=CNTRS.OBJID ");

		if (!mbrId.equals("")) {
			strSql.append(" AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MBR_ID").toString());
		}

		if (!mbrClassCode.equals("")) {
			strSql.append(" AND MC.MBR_CLASS_CODE  = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MBR_CLASS_CODE").toString());
		}

		if (!mbrTypeCode.equals("")) {
			strSql.append(" AND MT.MBR_TYPE_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("MBR_TYPE_CODE").toString());
		}

		if (sectorCode.equals("")) {
			strSql.append(" AND SCTRS.SECTOR_CODE LIKE '%' ");
		}
		else {
			strSql.append(" AND SCTRS.SECTOR_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("SECTOR_CODE").toString());
		}

		if (subSectorCode.equals("")) {
			strSql.append(" AND SSCTRS.SUB_SECTOR_CODE LIKE '%' ");
		}
		else {
			strSql.append(" AND SSCTRS.SUB_SECTOR_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("SUB_SECTOR_CODE").toString());
		}

		if (countryCode.equals("")) {
			strSql.append(" AND CNTRS.COUNTRY_CODE LIKE '%' ");
		}
		else {
			strSql.append(" AND CNTRS.COUNTRY_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("COUNTRY_CODE").toString());
		}

		String mbrStatus = bagIn.get("MBR_STATUS_CODE").toString();
		if (!"".equals(mbrStatus)) {
			strSql.append(" AND  MS.MBR_STATUS_CODE= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrStatus);
		}

		String mbrStatusDescSubDesc = bagIn.get("MBR_STATUS_DESC_SUBDESC").toString();
		if (!"".equals(mbrStatusDescSubDesc)) {
			strSql.append(" AND  MSD.OBJID= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbrStatusDescSubDesc);
		}

		strSql.append(" ORDER BY mbr.mbr_id ASC");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}

}
