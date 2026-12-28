
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP023 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		String sqlStr = "SELECT /* RP023 - Uye Kimlik Bilgileri Raporu */ " +
				"DISTINCT " +
				"MBR.MBR_ID UYEKODU, " +
				"MBR.TITLE  UYEUNVAN, " +
				"MC.MBR_CLASS_DESC UYETURU, " +
				"MT.MBR_TYPE_DESC UYETIPI, " +
				"CNTRS.COUNTRY_DESC ULKE, " +
				"SCTRS.SECTOR_DESC SEKTOR, " +
				"SSCTRS.SUB_SECTOR_DESC ALTSEKTOR, " +
				"DECODE(MBR.MBR_OP_STAT,'M','İŞLEME KAPALI','N','İŞLEME AÇIK' " +
				") ISLEMDURUMU , " +
				"MS.MBR_STATUS_DESC UYESTATUSU , " +
				"MSD.MEMBER_STATUSES_DESC UYE_STATU_ACIKLAMASI , " +
				"DECODE(MIC.TEST , 'Y','Var' ,'N','Yok') IHRAC_TURU_TEST , " +
				"DECODE(MIC.OTHER , 'Y','Var' ,'N','Yok') IHRAC_TURU_DIGER , " +
				"DECODE(INSTR(MBR.CUSTD_CLASS,'1'),0,'Yok', 'Var') YABANCI_SAKLAMA_YETKISI  , " +
				"DECODE(INSTR(MBR.CUSTD_CLASS,'2'),0,'Yok', 'Var') PORTFOY_SAKLAMA_YETKISI  , " +
				"DECODE(INSTR(MBR.CUSTD_CLASS,'6'),0,'Yok', 'Var') SINIRLI_SAKLAMA  , " +
				"DECODE(INSTR(MBR.CUSTD_CLASS,'3'),0,'Yok', 'Var') GENEL_SAKLAMA  , " +
				"DECODE(MIC.STOCK , 'Y','Var' ,'N','Yok') PAY_SENEDI , " +
				"DECODE(MIC.private_sec_debt_tool , 'Y','Var' ,'N','Yok') OZEL_SEKTOR_BORCLANMA_ARACLARI , " +
				"DECODE(MIC.exchange_fund_investment , 'Y','Var' ,'N','Yok') BORSA_YATIRIM_FONU , " +
				"DECODE(MIC.mutual_fund , 'Y','Var' ,'N','Yok') YATIRIM_FONU , " +
				"DECODE(MIC.vdk , 'Y','Var' ,'N','Yok') VDK, " +
				"DECODE(MIC.ELUS , 'Y','Var' ,'N','Yok') ELUS, " +
				"DECODE(MIC.varant , 'Y','Var' ,'N','Yok') VARANT, " +
				"DECODE(MIC.dibs , 'Y','Var' ,'N','Yok') DIBS , " +
				"DECODE(MIC.dba , 'Y','Var' ,'N','Yok') DBA , " +
				"DECODE(MIC.yyf , 'Y','Var' ,'N','Yok') YYF , " +
				"DECODE(INSTR(MBR.CUSTD_CLASS,'4'),0,'Yok', 'Var') SAKLAMA_TURU_DIGER , " +
				"DECODE(INSTR(MBR.CUSTD_CLASS,'5'),0,'Yok', 'Var') SAKLAMA_TURU_TEST, " +
				"TO_CHAR(MBR.MEN_DATE,'DD/MM/YYYY') MEN_DATE, " +
				"TO_CHAR(MBR.MKK_EXIT_DATE,'DD/MM/YYYY') MKK_EXIT_DATE, " +
				"TO_CHAR(MBR.MBR_CANCEL_DATE,'DD/MM/YYYY') MBR_CANCEL_DATE, " +
				"TO_CHAR(MBR.GK_DATE,'DD/MM/YYYY') GECICI_KAPALILIK_TARIHI  " +
				"FROM " +
				"MEMBERS MBR, " +
				"MEMBERS MBR2, " +
				"MEMBER_CLASSES MC, " +
				"MEMBER_TYPES MT, " +
				"COUNTRIES CNTRS, " +
				"SECTORS SCTRS, " +
				"SUB_SECTORS SSCTRS, " +
				"MEMBER_STATUSES MS , " +
				"MEMBER_STATUSES_DESC MSD , " +
				"MBR_ISSUE_CLASS MIC ," +
				"MBR_TYPES_CLASSES MTC " +
				"WHERE " +
				"MBR.RECORD_STATUS='A' " +
				"AND (MBR2.RECORD_STATUS='A' OR MBR2.OBJID IS NULL) " +
				"AND MC.RECORD_STATUS='A' " +
				"AND MT.RECORD_STATUS='A' " +
				"AND MIC.RECORD_STATUS='A' " +
				"AND CNTRS.RECORD_STATUS='A' " +
				"AND SCTRS.RECORD_STATUS='A' " +
				"AND SSCTRS.RECORD_STATUS='A' " +
				"AND MTC.RECORD_STATUS='A' " +
				"AND MS.RECORD_STATUS='A' " +
				"AND MSD.RECORD_STATUS='A' " +
				"AND MS.OBJID (+)= MBR.MBR_STATUS_CODE_OID " +
				"AND MSD.OBJID (+) = MBR.MBR_STATUSES_DESC_CODE_OID " +
				"AND MBR.MBR_CLASS_CODE_OID=MC.OBJID " +
				"AND MBR.MBR_TYPE_CODE_OID=MT.OBJID " +
				"AND MTC.MBR_CLASS_CODE_OID=MC.OBJID " +
				"AND MTC.MBR_TYPE_CODE_OID=MT.OBJID " +
				"AND MBR.COUNTRY_CODE_OID=CNTRS.OBJID " +
				"AND MIC.MBR_ID_OID = MBR.OBJID " +
				"AND MBR.SECTOR_CODE_OID=SCTRS.OBJID " +
				"AND MBR.SUB_SECTOR_CODE_OID=SSCTRS.OBJID " +
				"AND SSCTRS.SECTOR_CODE_OID=SCTRS.OBJID " +
				"AND MBR.OP_MBR_ID_OID=MBR2.OBJID(+) ";

		String mbrId = bagIn.get("MBR_ID").toString();
		if (!mbrId.equals("")) {
			sqlStr += "AND MBR.MBR_ID LIKE NVL(?,'%') ";
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		String mbrClassCode = bagIn.get("MBR_CLASS_CODE").toString();
		if (!mbrClassCode.equals("")) {
			sqlStr += "AND MC.MBR_CLASS_CODE LIKE NVL(?,'%') ";
			spOut.put("PARAMS", index++, "-1", mbrClassCode);
		}

		String mbrTypeCode = bagIn.get("MBR_TYPE_CODE").toString();
		if (!mbrTypeCode.equals("")) {
			sqlStr += "AND MT.MBR_TYPE_CODE LIKE NVL(?,'%') ";
			spOut.put("PARAMS", index++, "-1", mbrTypeCode);
		}

		String countryCode = bagIn.get("COUNTRY_CODE").toString();
		if (!countryCode.equals("")) {
			sqlStr += "AND CNTRS.COUNTRY_CODE LIKE NVL(?,'%') ";
			spOut.put("PARAMS", index++, "-1", countryCode);
		}

		String sectorCode = bagIn.get("SECTOR_CODE").toString();
		if (!sectorCode.equals("")) {
			sqlStr += "AND SCTRS.SECTOR_CODE LIKE NVL(?,'%') ";
			spOut.put("PARAMS", index++, "-1", sectorCode);
		}

		String subSectorCode = bagIn.get("SUB_SECTOR_CODE").toString();
		if (!subSectorCode.equals("")) {
			sqlStr += "AND SSCTRS.SUB_SECTOR_CODE LIKE NVL(?,'%') ";
			spOut.put("PARAMS", index++, "-1", subSectorCode);
		}

		String opStat = bagIn.get("MBR_OP_STAT").toString();
		if (!opStat.equals("")) {
			sqlStr += "AND MBR.MBR_OP_STAT LIKE NVL(?,'%') ";
			spOut.put("PARAMS", index++, "-1", opStat);
		}

		String mbrStatus = bagIn.get("MBR_STATUS_CODE").toString();
		if (!"".equals(mbrStatus)) {
			sqlStr += " AND  MS.MBR_STATUS_CODE= ? ";
			spOut.put("PARAMS", index++, "-1", mbrStatus);
		}

		String mbrStatusDescSubDesc = bagIn.get("MBR_STATUS_DESC_SUBDESC").toString();
		if (!"".equals(mbrStatusDescSubDesc)) {
			sqlStr += " AND  MSD.OBJID= ? ";
			spOut.put("PARAMS", index++, "-1", mbrStatusDescSubDesc);
		}

		String saklamaTuru = bagIn.get("SAKLAMA_TURU").toString();
		if (!"".equals(saklamaTuru)) {
			sqlStr += " AND  MBR.CUSTD_CLASS= ? ";
			spOut.put("PARAMS", index++, "-1", saklamaTuru);
		}
		String ihracTuru = bagIn.get("IHRAC_TURU").toString();
		if (!ihracTuru.equals("")) {
			sqlStr += "AND MIC." + ihracTuru + "='Y' ";
		}

		sqlStr += "ORDER BY MBR.MBR_ID,MBR.TITLE ";

		spOut.put("SQL_STR", sqlStr);
		return spOut;
	}
}
