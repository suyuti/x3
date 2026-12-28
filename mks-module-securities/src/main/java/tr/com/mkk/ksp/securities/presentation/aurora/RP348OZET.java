package tr.com.mkk.ksp.securities.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP348OZET extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder("");
		
		boolean showSubLimits = inBag.get("TERTIP_LIMITLERINI_GOSTER").toBoolean();

		sqlStr.append(" /* RP348 Varant İhraç Limitleri Raporu */ ");
		sqlStr.append("SELECT   MEMBER.MBR_ID AS IHRACCI_UYE, ");
		
		if (showSubLimits) {
			sqlStr.append("SIL.SPAN_REF AS TERTIP_ONAY_TARIHI_REFERANSI, ");
			sqlStr.append("SIL.SUB_LIMIT_PCS AS TERTIP_IHRAC_LIMITI, ");
		}
		else{	
			sqlStr.append("'' AS TERTIP_ONAY_TARIHI_REFERANSI, ");
			sqlStr.append("'' AS TERTIP_IHRAC_LIMITI, ");
		}
		
		sqlStr.append("IL.ISSUE_LIMIT_NO AS IHRAC_LIMIT_NO, ");
		sqlStr.append("IL.AMOUNT AS IHRAC_LIMITI, ");
		sqlStr.append("TO_CHAR (IL.START_DATE, 'DD/MM/YYYY') AS IHRAC_LIMIT_ILK_TARIHI, ");
		sqlStr.append("TO_CHAR (IL.END_DATE, 'DD/MM/YYYY') AS IHRAC_LIMIT_SON_TARIHI, ");

		if (showSubLimits) {
			sqlStr.append("( SELECT SUM(p.AMOUNT) ");
			sqlStr.append("FROM ");
			sqlStr.append("PUBOFF_NOTIFIES p, ");
			sqlStr.append("ISINS_MICS im, ");
			sqlStr.append("ISINS i ");
			sqlStr.append("WHERE ");
			sqlStr.append("i.RECORD_STATUS = 'A' ");
			sqlStr.append("AND im.RECORD_STATUS = 'A' ");
			sqlStr.append("AND p.RECORD_STATUS = 'A' ");
			sqlStr.append("AND i.SPAN_REF = sil.SPAN_REF ");
			sqlStr.append("AND i.mbr_id_oid=MEMBER.objid ");
			sqlStr.append("AND p.OP_CODE in ('ON','KO') ");
			sqlStr.append("AND im.ISIN_OID = i.OBJID ");
			sqlStr.append("AND p.ISIN_MIC_OID = im.OBJID) AS IHRAC_EDILEN_NOMINAL, ");
		}else {
			sqlStr.append("'' AS IHRAC_EDILEN_NOMINAL, ");
		}

		sqlStr.append("IL.REMAINDER AS KULLANILABILIR_LIMIT ");
		sqlStr.append("FROM   LMT_ISSUE_LIMITS il, ");
		if(showSubLimits) 
			sqlStr.append("LMT_ISSUE_SUB_LIMITS sil, ");
		
		sqlStr.append("SEC_CLASSES sc,  ");
		sqlStr.append("MEMBERS MEMBER  ");
		sqlStr.append("WHERE   IL.SEC_CLASS_OID = SC.OBJID ");
		sqlStr.append("AND MEMBER.OBJID = IL.MBR_ID_OID ");
		sqlStr.append("AND (SC.SEC_CLASS_CODE = 'VR') ");
		sqlStr.append("AND IL.RECORD_STATUS='A' ");
		sqlStr.append("AND SC.RECORD_STATUS='A' ");
		sqlStr.append("AND MEMBER.RECORD_STATUS='A' ");
		sqlStr.append("AND IL.OP_STAT='ON' ");
		
		if(showSubLimits) {
			sqlStr.append("AND SIL.RECORD_STATUS='A'  ");
			sqlStr.append("AND SIL.LMT_ISSUE_LIMIT_OID = IL.OBJID ");		
			sqlStr.append("AND SIL.OP_STAT='ON' ");
		}


		if (inBag.existsBagKey("REPORT_NAME")) {
			
			String ihracciUye = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			if(StringUtils.equals(ihracciUye, KSPConstants.MKK_CODE)) {
				if (inBag.existsBagKey("IHRACCI_UYE") && !inBag.get("IHRACCI_UYE").toString().equals("")) {
					sqlStr.append("AND MEMBER.MBR_ID = ? ");
					sqlSp.put("PARAMS", index, "-1", inBag.get("IHRACCI_UYE").toString());
					index++;
				}
			}else {
				sqlStr.append("AND MEMBER.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", ihracciUye );
				index++;
			}

			if (inBag.existsBagKey("IHRAC_LIMIT_NO") && !inBag.get("IHRAC_LIMIT_NO").toString().equals("")) {
				sqlStr.append("AND IL.ISSUE_LIMIT_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", inBag.get("IHRAC_LIMIT_NO").toString());
				index++;
			}

			if (inBag.existsBagKey("GECERLI_LIMIT") && !inBag.get("GECERLI_LIMIT").toString().equals("")) {
				if (inBag.get("GECERLI_LIMIT").toString().equals("EVET")) {
					sqlStr.append("AND TO_DATE(?,'YYYYMMDD') >= IL.START_DATE and TO_DATE(?,'YYYYMMDD') < IL.END_DATE ");
					sqlSp.put("PARAMS", index++, "-1", new MKKDateTime(true).toDateString());
					sqlSp.put("PARAMS", index++, "-1", new MKKDateTime(true).toDateString());
				}
			}
		}
		sqlStr.append(" ORDER BY ");
		sqlStr.append("IL.ISSUE_LIMIT_NO ");
		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}
}
