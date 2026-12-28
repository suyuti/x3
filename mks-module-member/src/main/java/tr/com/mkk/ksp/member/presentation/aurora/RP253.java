
package tr.com.mkk.ksp.member.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP253 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		final String FROM_SCREEN = "0";
		int index = 0;
		SP spOut = new SP();

		StringBuilder strSql = new StringBuilder();

		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(FROM_SCREEN)) {
			strSql.append("SELECT * FROM ( ");
		}

		strSql.append("SELECT /* RP253 - Uye Taahhutname Raporu */ ");
		strSql.append("MBR.MBR_ID UYE_KODU, ");
		strSql.append("MBR.TITLE  UYE_UNVAN, ");
		strSql.append("MC.MBR_CLASS_DESC UYE_TURU, ");
		strSql.append("MT.MBR_TYPE_DESC UYE_TIPI, ");
		strSql.append("MS.MBR_STATUS_DESC UYE_STATUSU, ");
		strSql.append("MSD.MEMBER_STATUSES_DESC UYE_STATU_ACIKLAMASI, ");
		strSql.append("DECODE(MBR.HAS_COMMITMENT,'Y','VAR','N','YOK') FZK_TESLIM_THTNAME, ");
		/*
		 * strSql.append("DECODE(MBR.EGKS,'Y','VAR','N','YOK') EGKS_BELGESI, "); strSql.append( "DECODE(MBR.EGKS_STAT,'Y','Evet','N','Hayır') EGKS_TABIYET, ");
		 */
		strSql.append("DECODE(MBR.PORTAL,'Y','VAR','N','YOK') PORTAL_UYELIGI, ");
		strSql.append("DECODE(MBR.OST_VERSION,'0','-',MBR.OST_VERSION) OST_VERSIYON, ");
		strSql.append(
				"DECODE(MBROST.MBR_ID,NULL,'', DECODE(MBROST.TITLE,NULL,MBROST.MBR_ID, MBROST.MBR_ID || ' - ' || MBROST.TITLE)) OST_UYE_UNVAN, ");
		strSql.append("DECODE(MBR.FAX_COMMITMENT_FLAG,'Y','VAR','N','YOK') FAKS_TAAHHUTNAME, ");
		strSql.append("MBR.FAX_NO1 FAKS_NO_1, ");
		strSql.append("MBR.FAX_NO2 FAKS_NO_2, ");
		strSql.append("MBR.FAX_NO3 FAKS_NO_3 ");

		strSql.append("FROM ");
		strSql.append("MEMBERS MBR, ");
		strSql.append("MEMBERS MBROST, ");
		strSql.append("MEMBER_CLASSES MC, ");
		strSql.append("MEMBER_TYPES MT, ");
		strSql.append("MBR_TYPES_CLASSES MTC, ");
		strSql.append("MEMBER_STATUSES MS, ");
		strSql.append("MEMBER_STATUSES_DESC MSD ");

		strSql.append("WHERE ");
		strSql.append("MBR.RECORD_STATUS='A' ");
		strSql.append("AND MBROST.RECORD_STATUS='A' ");
		strSql.append("AND MC.RECORD_STATUS='A' ");
		strSql.append("AND MS.RECORD_STATUS='A' ");
		strSql.append("AND MT.RECORD_STATUS='A' ");
		strSql.append("AND MTC.RECORD_STATUS='A' ");
		strSql.append("AND MSD.RECORD_STATUS='A' ");
		strSql.append("AND MBR.OP_MBR_ID_OID=MBROST.OBJID  ");
		strSql.append("AND MBR.MBR_CLASS_CODE_OID=MC.OBJID ");
		strSql.append("AND MBR.MBR_TYPE_CODE_OID=MT.OBJID ");
		strSql.append("AND MTC.MBR_CLASS_CODE_OID=MC.OBJID ");
		strSql.append("AND MTC.MBR_TYPE_CODE_OID=MT.OBJID ");
		strSql.append("AND MS.OBJID (+)= MBR.MBR_STATUS_CODE_OID ");
		strSql.append("AND MSD.OBJID (+)= MBR.MBR_STATUSES_DESC_CODE_OID ");

		String mbrId = bagIn.get("MBR_ID").toString();
		if (!"".equals(mbrId)) {
			strSql.append("AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		String mbrClassCode = bagIn.get("MBR_CLASS_CODE").toString();
		if (!"".equals(mbrClassCode)) {

			strSql.append("AND MC.MBR_CLASS_CODE = ? ");
			spOut.put("PARAMS", index++, "-1", mbrClassCode);
		}

		String mbrTypeCode = bagIn.get("MBR_TYPE_CODE").toString();
		if (!"".equals(mbrTypeCode)) {
			strSql.append("AND MT.MBR_TYPE_CODE = ? ");
			spOut.put("PARAMS", index++, "-1", mbrTypeCode);
		}

		String mbrStatus = bagIn.get("MEMBER_STATUS").toString();
		if (!"".equals(mbrStatus)) {
			strSql.append("AND  MS.MBR_STATUS_CODE= ? ");
			spOut.put("PARAMS", index++, "-1", mbrStatus);
		}

		String mbrStatusDesc = bagIn.get("MEMBER_STATUS_DESC").toString();
		if (!"".equals(mbrStatusDesc)) {
			strSql.append("AND  MSD.MEMBER_STATUSES_DESC = ? ");
			spOut.put("PARAMS", index++, "-1", mbrStatusDesc);
		}

		String fzkTeslTh = bagIn.get("FZK_TESL_TH").toString();
		if (!"".equals(fzkTeslTh)) {
			strSql.append("AND MBR.HAS_COMMITMENT = ? ");
			spOut.put("PARAMS", index++, "-1", fzkTeslTh);
		}

		String faksTh = bagIn.get("FAKS_TH").toString();
		if (!"".equals(faksTh)) {
			strSql.append("AND MBR.FAX_COMMITMENT_FLAG = ? ");
			spOut.put("PARAMS", index++, "-1", faksTh);
		}

		/*
		 * String egksBl = bagIn.get("EGKS_BL").toString(); if (!"".equals(egksBl)) { strSql.append("AND MBR.EGKS = ? "); spOut.put("PARAMS", index++, "-1", egksBl); } String egksTabiyet =
		 * bagIn.get("EGKS_TABIYET").toString(); if (!StringUtils.isEmpty(egksTabiyet)) { strSql.append( "AND MBR.EGKS_STAT = ? "); spOut.put("PARAMS", index++, "-1", egksTabiyet); }
		 */

		String portal = bagIn.get("PORTAL").toString();
		if (!"".equals(portal)) {
			strSql.append("AND MBR.PORTAL = ? ");
			spOut.put("PARAMS", index++, "-1", portal);
		}

		String mbrIdOst = bagIn.get("OST_MBR_ID").toString();
		if (!"".equals(mbrIdOst)) {
			strSql.append("AND MBROST.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrIdOst);
		}

		String ostVersion = bagIn.get("OST_VERSION").toString();
		if (!"".equals(ostVersion)) {
			strSql.append("AND MBR.OST_VERSION = ? ");
			spOut.put("PARAMS", index++, "-1", ostVersion);
		}

		strSql.append("ORDER BY ");
		strSql.append("MBR.MBR_ID, ");
		strSql.append("MBR.TITLE, ");
		strSql.append("MC.MBR_CLASS_DESC, ");
		strSql.append("MT.MBR_TYPE_DESC, ");
		strSql.append("MS.MBR_STATUS_DESC, ");
		strSql.append("MSD.MEMBER_STATUSES_DESC, ");
		strSql.append("MBR.HAS_COMMITMENT, ");
		// strSql.append("MBR.EGKS, ");
		strSql.append("MBR.OST_VERSION, ");
		strSql.append("MBROST.MBR_ID, ");
		strSql.append("MBR.FAX_COMMITMENT_FLAG, ");
		strSql.append("MBR.FAX_NO1, ");
		strSql.append("MBR.FAX_NO2, ");
		strSql.append("MBR.FAX_NO3 ");

		if (bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(FROM_SCREEN)) {
			strSql.append(" ) ");
		}
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
