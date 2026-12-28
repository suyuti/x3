package tr.com.mkk.ksp.securities.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP348 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder("");

		sqlStr.append(" /* RP348 Varant İhraç Limitleri Raporu */ ");
		sqlStr.append("SELECT   MEMBER.MBR_ID AS IHRACCI_UYE, ");
		sqlStr.append("IL.ISSUE_LIMIT_NO AS IHRAC_LIMIT_NO, ");
		sqlStr.append("IL.AMOUNT AS IHRAC_LIMITI, ");
		sqlStr.append("SIL.SPAN_REF AS TERTIP_ONAY_TARIHI_REFERANSI, ");
		sqlStr.append("SIL.SUB_LIMIT_PCS AS TERTIP_IHRAC_LIMITI, ");		
		sqlStr.append("DECODE (MF.MSG_FUNCTION,'CONFIRM_PON', 'İhraç', 'NEW_PON', 'İhraç','APPROVE_USD', 'Havuzdan pay iptali','')AS ISLEM_TURU, ");
		sqlStr.append("TO_CHAR (O.OP_DATE, 'DD/MM/YYYY') AS ISLEM_TARIHI, ");
		sqlStr.append("I.ISIN AS ISIN, ");
		sqlStr.append("I.CAPITAL AS ISIN_NOMINAL, ");
		sqlStr.append("O.AMOUNT AS IHRAC_EDILEN_NOMINAL ");
		sqlStr.append("FROM   LMT_ISSUE_LIMITS il, ");
		sqlStr.append("LMT_ISSUE_SUB_LIMITS sil, ");
		sqlStr.append("LMT_SEC_GROUPS sg, ");
		sqlStr.append("LMT_OPERATIONS o, ");
		sqlStr.append("SEC_CLASSES sc, ");
		sqlStr.append("ISINS_MICs im, ");
		sqlStr.append("ISINS i, ");
		sqlStr.append("MESSAGES m, ");
		sqlStr.append("MSG_FUNCTIONS mf, ");
		sqlStr.append("MEMBERS MEMBER ");
		sqlStr.append("WHERE IL.LMT_SEC_GROUP_OID = SG.OBJID ");
		sqlStr.append("AND IL.OBJID = O.LMT_ISSUE_LIMIT_OID ");
		sqlStr.append("AND IL.SEC_CLASS_OID = SC.OBJID ");
		sqlStr.append("AND O.ISIN_MIC_OID = IM.OBJID ");
		sqlStr.append("AND IM.ISIN_OID = I.OBJID ");
		sqlStr.append("AND MEMBER.OBJID = IL.MBR_ID_OID ");
		sqlStr.append("AND M.MSG_FUNCTION_OID = MF.OBJID ");
		sqlStr.append("AND O.MSG_ID_OID = M.OBJID ");
		sqlStr.append("AND O.LMT_ISSUE_LIMIT_OID = IL.OBJID ");
		sqlStr.append("AND SIL.SPAN_REF(+) = i.SPAN_REF ");
		sqlStr.append("AND O.SPAN_REF = SIL.SPAN_REF(+) ");
		sqlStr.append("AND SIL.LMT_ISSUE_LIMIT_OID(+) = IL.OBJID ");
		sqlStr.append("AND (SC.SEC_CLASS_CODE = 'VR') ");
		sqlStr.append("AND IL.RECORD_STATUS='A'  ");
		sqlStr.append("AND SIL.RECORD_STATUS(+)='A'  ");
		sqlStr.append("AND SG.RECORD_STATUS='A'  ");
		sqlStr.append("AND O.RECORD_STATUS='A'  ");
		sqlStr.append("AND SC.RECORD_STATUS='A'  ");
		sqlStr.append("AND im.RECORD_STATUS='A'  ");
		sqlStr.append("AND I.RECORD_STATUS='A'  ");
		sqlStr.append("AND MF.RECORD_STATUS='A'  ");
		sqlStr.append("AND MEMBER.RECORD_STATUS='A'  ");
		sqlStr.append("AND IL.OP_STAT='ON' ");
		sqlStr.append("AND SIL.OP_STAT(+)='ON' ");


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
