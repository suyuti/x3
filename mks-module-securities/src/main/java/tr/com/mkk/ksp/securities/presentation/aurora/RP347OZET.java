package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GECERLI_LIMIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_YERI;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP347OZET extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sqlStr = new StringBuilder("");

		sqlStr.append("	  SELECT SATIS_YERI,	 ");
		sqlStr.append("	         IHRACCI_UYE, ");
		sqlStr.append("	         KIYMET_TURU, ");
		sqlStr.append("	         KIYMET_SINIFI,	");
		sqlStr.append("	         IHRAC_LIMIT_NO, ");
		sqlStr.append("	         TAVAN_PARA_BIRIMI,	");
		sqlStr.append("	         IHRAC_LIMITI,	");
		sqlStr.append("	         IHRAC_LIMIT_ILK_TARIHI,");
		sqlStr.append("	         IHRAC_LIMIT_SON_TARIHI, ");
		sqlStr.append("	         SUM (ISLEM_NOMINALI) ISLEM_NOMINALI,	 ");
		sqlStr.append("	         ISLEM_TL_DEGERI,");
		sqlStr.append("	         KALANI_IPTAL_ADEDI,");
		sqlStr.append("	         KALANI_IPTAL_TARIHI,");
		sqlStr.append("	         SATIS_SEKLI,	 ");
		sqlStr.append("	         KAYNAK_KURULUS, ");
		sqlStr.append("	         FON_KULLANICISI,");
		sqlStr.append("	         YESIL_SURDURULEBILIR ");
		sqlStr.append("	    FROM (SELECT DECODE (LIL.SALE_PLACE,	 ");
		sqlStr.append("	                         'YI', 'Yurt İçi',	 ");
		sqlStr.append("	                         'YD', 'Yurt Dışı',	 ");
		sqlStr.append("	                         '')	 ");
		sqlStr.append("	                    AS SATIS_YERI,	 ");
		sqlStr.append("	                 M.MBR_ID AS IHRACCI_UYE,	 ");
		sqlStr.append("	                 LSG.EXPLANATION AS KIYMET_TURU,	 ");
		sqlStr.append("	                 SC.SEC_CLASS_CODE AS KIYMET_SINIFI,	 ");
		sqlStr.append("	                 LIL.ISSUE_LIMIT_NO AS IHRAC_LIMIT_NO,	 ");
		sqlStr.append("	                 LIL.SOURCE_ORG AS KAYNAK_KURULUS,	     ");
		sqlStr.append("	                 LIL.FUND_USER AS FON_KULLANICISI,   	 ");
		sqlStr.append("	                 DECODE(LIL.GREEN_SUST, 'Y', 'YEŞİL', 'S', 'SÜRDÜRÜLEBİLİR','SY', 'YEŞİL VE SÜRDÜRÜLEBİLİR') AS YESIL_SURDURULEBILIR , ");
		sqlStr.append("	                 (SELECT curr_desc	 ");
		sqlStr.append("	                    FROM currencies	 ");
		sqlStr.append("	                   WHERE objid = LIL.CURR_CODE_OID)	 ");
		sqlStr.append("	                    AS TAVAN_PARA_BIRIMI,	 ");
		sqlStr.append("	                 LIL.AMOUNT AS IHRAC_LIMITI,	 ");
		sqlStr.append("	                 TO_CHAR (LIL.START_DATE, 'dd/MM/yyyy')	 ");
		sqlStr.append("	                    AS IHRAC_LIMIT_ILK_TARIHI,	 ");
		sqlStr.append("	                 TO_CHAR (LIL.END_DATE, 'dd/MM/yyyy') AS IHRAC_LIMIT_SON_TARIHI,	 ");
		sqlStr.append("	                 CASE mf.MSG_function	 ");
		sqlStr.append("	                    WHEN 'CONFIRM_PON' THEN o.amount	 ");
		sqlStr.append("	                    WHEN 'NEW_PON' THEN o.amount	 ");
		sqlStr.append("	                    WHEN 'APPROVE_PON' THEN o.amount	 ");
		sqlStr.append("	                    WHEN 'ACCEPT_PON' THEN o.amount	 ");
		sqlStr.append("	                    WHEN 'ACCEPT_PON_SPK' THEN o.amount	 ");
		sqlStr.append("	                    WHEN 'FIRST_ACCEPT_PON_SPK' THEN o.amount	 ");
		sqlStr.append("	                    WHEN 'APPROVE_USD' THEN -o.amount	 ");
		sqlStr.append("	                 END	 ");
		sqlStr.append("	                    AS ISLEM_NOMINALI,	 ");
		sqlStr.append("	                 NVL ( (lil.amount - lil.REMAINDER - lil.CANCELED_REMAINDER),	 ");
		sqlStr.append("	                      0)	 ");
		sqlStr.append("	                    AS ISLEM_TL_DEGERI,	 ");
		sqlStr.append("	                 lil.CANCELED_REMAINDER AS KALANI_IPTAL_ADEDI,	 ");
		sqlStr.append("	                 TO_CHAR (lil.CANCEL_REMAINDER_DATE , 'dd/MM/yyyy') AS KALANI_IPTAL_TARIHI,	 ");
		sqlStr.append("	                 DECODE (	 ");
		sqlStr.append("	                    lil.SALE_TYPE,	 ");
		sqlStr.append("	                    'E', 'Tahsisli Satış',	 ");
		sqlStr.append("	                    'H', 'Halka arz',	 ");
		sqlStr.append("                     'Y', 'Yurt Dışı',          ");
		sqlStr.append("	                    'N', 'Nitelikli Yatırımcılara Satış',	 ");
		sqlStr.append("	                    'E,H', 'Tahsisli Satış,Halka arz',	 ");
		sqlStr.append("	                    'E,N', 'Tahsisli Satış,Nitelikli Yatırımcılara Satış',	 ");
		sqlStr.append("	                    'H,N', 'Halka arz,Nitelikli Yatırımcılara Satış',	 ");
		sqlStr.append("	                    'E,H,N', 'Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış')	 ");
		sqlStr.append("	                    AS SATIS_SEKLI	 ");
		sqlStr.append("	            FROM lmt_issue_limits lil,	 ");
		sqlStr.append("	                 lmt_sec_groups lsg,	 ");
		sqlStr.append("	                 members m,	 ");
		sqlStr.append("	                 sec_classes sc,	 ");
		sqlStr.append("	                 LMT_OPERATIONS o,	 ");
		sqlStr.append("	                 messages mess,	 ");
		sqlStr.append("	                 msg_functions mf	 ");
		sqlStr.append("	           WHERE     O.LMT_ISSUE_LIMIT_OID = lil.OBJID	 ");
		sqlStr.append("	                 AND o.msg_id_oid = mess.objid	 ");
		sqlStr.append("	                 AND mess.msg_function_oid = mf.objid	 ");
		sqlStr.append("	                 AND lil.record_status = 'A'	 ");
		sqlStr.append("	                 AND o.record_status = 'A'	 ");
		sqlStr.append("	                 AND sc.record_status = 'A'	 ");
		sqlStr.append("	                 AND mess.record_status = 'A'	 ");
		sqlStr.append("	                 AND LIL.OP_STAT = 'ON'	 ");
		sqlStr.append("	                 AND LIL.LMT_SEC_GROUP_OID = LSG.OBJID	 ");
		sqlStr.append("	                 AND lsg.record_Status = 'A'	 ");
		sqlStr.append("	                 AND m.objid = LIL.MBR_ID_OID	 ");
		sqlStr.append("	                 AND m.record_status = 'A'	 ");
		sqlStr.append("	                 AND LIL.SEC_CLASS_OID = SC.OBJID	 ");
		sqlStr.append("	                 AND (SC.SEC_CLASS_CODE = 'OST' OR SC.SEC_CLASS_CODE = 'VDK')	 ");
		sqlStr.append("	                 AND lsg.objid IN	 ");
		sqlStr.append("	                        (SELECT lsg.objid	 ");
		sqlStr.append("	                           FROM LMT_SEC_GROUPS lsg,	 ");
		sqlStr.append("	                                lmt_sec_group_items lsgi,	 ");
		sqlStr.append("	                                sec_types st	 ");
		sqlStr.append("	                          WHERE     lsg.record_Status = 'A'	 ");
		sqlStr.append("	                                AND LSG.OBJID = LSGI.LMT_SEC_GROUP_OID	 ");
		sqlStr.append("	                                AND lsgi.record_Status = 'A'	 ");
		sqlStr.append("	                                AND st.record_status = 'A'	 ");
		sqlStr.append("	                                AND st.objid = LSGI.SEC_TYPE_OID	 ");

		if (inBag.existsBagKey(PARAM_KEY_KIYMET_TURU) && !inBag.get(PARAM_KEY_KIYMET_TURU).toString().equals("")) {
			sqlStr.append("and ST.SEC_TYPE_CODE = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_KIYMET_TURU).toString());
			index++;
		}
		sqlStr.append(")");
		if (inBag.existsBagKey(PARAM_KEY_REPORT_NAME)) {

			if (inBag.existsBagKey(PARAM_KEY_IHRACCI_UYE) && !inBag.get(PARAM_KEY_IHRACCI_UYE).toString().equals("")) {
				sqlStr.append("AND M.MBR_ID = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_IHRACCI_UYE).toString());
				index++;
			}

			if (inBag.existsBagKey(PARAM_KEY_IHRAC_LIMIT_NO) && !inBag.get(PARAM_KEY_IHRAC_LIMIT_NO).toString().equals("")) {
				sqlStr.append("AND LIL.ISSUE_LIMIT_NO = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_IHRAC_LIMIT_NO).toString());
				index++;
			}

			if (inBag.existsBagKey(PARAM_KEY_GECERLI_LIMIT) && !inBag.get(PARAM_KEY_GECERLI_LIMIT).toString().equals("")
				&& inBag.get(PARAM_KEY_GECERLI_LIMIT).toString().equals("EVET")) {
					sqlStr.append("AND TO_DATE(?,'YYYYMMDD') >= LIL.START_DATE and TO_DATE(?,'YYYYMMDD') <= LIL.END_DATE ");
					sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());
					sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());
				
			}

			if (inBag.existsBagKey(PARAM_KEY_SATIS_YERI) && !inBag.get(PARAM_KEY_SATIS_YERI).toString().equals("")) {
				sqlStr.append(" AND LIL.SALE_PLACE = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_SATIS_YERI).toString());
				index++;
			}
		}
		sqlStr.append("	)GROUP BY SATIS_YERI,	 ");
		sqlStr.append("	         IHRACCI_UYE, ");
		sqlStr.append("	         KIYMET_TURU,	");
		sqlStr.append("	         KIYMET_SINIFI,	");
		sqlStr.append("	         IHRAC_LIMIT_NO,");
		sqlStr.append("	         TAVAN_PARA_BIRIMI,	");
		sqlStr.append("	         IHRAC_LIMITI,	");
		sqlStr.append("	         IHRAC_LIMIT_ILK_TARIHI,	");
		sqlStr.append("	         IHRAC_LIMIT_SON_TARIHI, ");
		sqlStr.append("	         ISLEM_TL_DEGERI,	");
		sqlStr.append("	         KALANI_IPTAL_ADEDI, ");
		sqlStr.append("	         KALANI_IPTAL_TARIHI,");
		sqlStr.append("	         SATIS_SEKLI,	");
		sqlStr.append("	         KAYNAK_KURULUS, ");
		sqlStr.append("	         FON_KULLANICISI,");
		sqlStr.append("	         YESIL_SURDURULEBILIR ");
		sqlStr.append("	UNION ALL	 ");
		sqlStr.append("	  SELECT SATIS_YERI,	 ");
		sqlStr.append("	         IHRACCI_UYE,	 ");
		sqlStr.append("	         KIYMET_TURU,	 ");
		sqlStr.append("	         KIYMET_SINIFI,	 ");
		sqlStr.append("	         IHRAC_LIMIT_NO,	 ");
		sqlStr.append("	         TAVAN_PARA_BIRIMI,	 ");
		sqlStr.append("	         IHRAC_LIMITI,	 ");
		sqlStr.append("	         IHRAC_LIMIT_ILK_TARIHI,	 ");
		sqlStr.append("	         IHRAC_LIMIT_SON_TARIHI,	 ");
		sqlStr.append("	         SUM (ISLEM_NOMINALI),	 ");
		sqlStr.append("	         ISLEM_TL_DEGERI,	 ");
		sqlStr.append("	         KALANI_IPTAL_ADEDI,	 ");
		sqlStr.append("	         KALANI_IPTAL_TARIHI,	 ");
		sqlStr.append("	         SATIS_SEKLI,	 ");
		sqlStr.append("	         KAYNAK_KURULUS, ");
		sqlStr.append("	         FON_KULLANICISI,");
		sqlStr.append("	         YESIL_SURDURULEBILIR ");
		sqlStr.append("	    FROM (SELECT DECODE (LIL.SALE_PLACE,	 ");
		sqlStr.append("	                 'YI', 'Yurt İçi',			 ");
		sqlStr.append("	                 'YD', 'Yurt Dışı',		 ");
		sqlStr.append("	               	 '')					 ");
		sqlStr.append("	               	 AS SATIS_YERI, 		 ");
		sqlStr.append("	                 M.MBR_ID AS IHRACCI_UYE,	 ");
		sqlStr.append("	                 LSG.EXPLANATION AS KIYMET_TURU,	 ");
		sqlStr.append("	                 SC.SEC_CLASS_CODE AS KIYMET_SINIFI,	 ");
		sqlStr.append("	                 LIL.ISSUE_LIMIT_NO AS IHRAC_LIMIT_NO,	 ");
		sqlStr.append("	                 CUR.CURR_DESC AS TAVAN_PARA_BIRIMI,	 ");
		sqlStr.append("	                 LIL.AMOUNT AS IHRAC_LIMITI,	 ");
		sqlStr.append("	                 TO_CHAR (LIL.START_DATE, 'dd/MM/yyyy')	 ");
		sqlStr.append("	                    AS IHRAC_LIMIT_ILK_TARIHI,	 ");
		sqlStr.append("	                 TO_CHAR (LIL.END_DATE, 'dd/MM/yyyy') AS IHRAC_LIMIT_SON_TARIHI,	 ");
		sqlStr.append("	                 0 AS ISLEM_NOMINALI,	 ");
		sqlStr.append("	                 0 AS ISLEM_TL_DEGERI,	 ");
		sqlStr.append("	                 lil.CANCELED_REMAINDER AS KALANI_IPTAL_ADEDI,	 ");
		sqlStr.append("	                 TO_CHAR (lil.CANCEL_REMAINDER_DATE , 'dd/MM/yyyy') AS KALANI_IPTAL_TARIHI,	 ");
		sqlStr.append("	                 lil.SALE_TYPE AS SATIS_SEKLI,	 ");
		sqlStr.append("	                 LIL.SOURCE_ORG AS KAYNAK_KURULUS,	     ");
		sqlStr.append("	                 LIL.FUND_USER AS FON_KULLANICISI,   	 ");
		sqlStr.append("	                 DECODE(LIL.GREEN_SUST, 'Y', 'YEŞİL', 'S', 'SÜRDÜRÜLEBİLİR','SY', 'YEŞİL VE SÜRDÜRÜLEBİLİR') AS YESIL_SURDURULEBILIR  ");
		sqlStr.append("	            FROM lmt_issue_limits lil,	 ");
		sqlStr.append("	                 lmt_sec_groups lsg,	 ");
		sqlStr.append("                  CURRENCIES CUR, ");
		sqlStr.append("	                 members m,	 ");
		sqlStr.append("	                 sec_classes sc	 ");
		sqlStr.append("	           WHERE     lil.record_status = 'A'	 ");
		sqlStr.append("	                 AND LIL.OP_STAT = 'ON'	 ");
		sqlStr.append("	                 AND LIL.LMT_SEC_GROUP_OID = LSG.OBJID	 ");
		sqlStr.append("	                 AND lsg.record_Status = 'A'	 ");
		sqlStr.append("	                 AND m.objid = LIL.MBR_ID_OID	 ");
		sqlStr.append("	                 AND LIL.CURR_CODE_OID = CUR.OBJID ");
		sqlStr.append("	                 AND CUR.record_status = 'A' ");
		sqlStr.append("	                 AND m.record_status = 'A'	 ");
		sqlStr.append("	                 AND LIL.SEC_CLASS_OID = SC.OBJID	 ");
		sqlStr.append("	                 and not exists (select 1 from LMT_OPERATIONS lo where lo.record_status = 'A' and LO.LMT_ISSUE_LIMIT_OID = lil.objid )  ");
		sqlStr.append("	                 AND (SC.SEC_CLASS_CODE = 'OST' OR SC.SEC_CLASS_CODE = 'VDK')	 ");
		sqlStr.append("	                 AND lsg.objid IN	 ");
		sqlStr.append("	                        (SELECT lsg.objid	 ");
		sqlStr.append("	                           FROM LMT_SEC_GROUPS lsg,	 ");
		sqlStr.append("	                                lmt_sec_group_items lsgi,	 ");
		sqlStr.append("	                                sec_types st	 ");
		sqlStr.append("	                          WHERE     lsg.record_Status = 'A'	 ");
		sqlStr.append("	                                AND LSG.OBJID = LSGI.LMT_SEC_GROUP_OID	 ");
		sqlStr.append("	                                AND lsgi.record_Status = 'A'	 ");
		sqlStr.append("	                                AND st.record_status = 'A'	 ");
		sqlStr.append("	                                AND st.objid = LSGI.SEC_TYPE_OID	 ");

		if (inBag.existsBagKey(PARAM_KEY_KIYMET_TURU) && !inBag.get(PARAM_KEY_KIYMET_TURU).toString().equals("")) {
			sqlStr.append("and ST.SEC_TYPE_CODE = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_KIYMET_TURU).toString());
			index++;
		}

		sqlStr.append(")");
		if (inBag.existsBagKey(PARAM_KEY_REPORT_NAME)) {

			if (inBag.existsBagKey(PARAM_KEY_IHRACCI_UYE) && !inBag.get(PARAM_KEY_IHRACCI_UYE).toString().equals("")) {
				sqlStr.append("AND M.MBR_ID = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_IHRACCI_UYE).toString());
				index++;
			}

			if (inBag.existsBagKey(PARAM_KEY_IHRAC_LIMIT_NO) && !inBag.get(PARAM_KEY_IHRAC_LIMIT_NO).toString().equals("")) {
				sqlStr.append("AND LIL.ISSUE_LIMIT_NO = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_IHRAC_LIMIT_NO).toString());
				index++;
			}

			if (inBag.existsBagKey(PARAM_KEY_GECERLI_LIMIT) && !inBag.get(PARAM_KEY_GECERLI_LIMIT).toString().equals("")
				&& inBag.get(PARAM_KEY_GECERLI_LIMIT).toString().equals("EVET")) {
					sqlStr.append("AND TO_DATE(?,'YYYYMMDD') >= LIL.START_DATE and TO_DATE(?,'YYYYMMDD') <= LIL.END_DATE ");
					sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());
					sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());
				
			}

			if (inBag.existsBagKey(PARAM_KEY_SATIS_YERI) && !inBag.get(PARAM_KEY_SATIS_YERI).toString().equals("")) {
				sqlStr.append(" AND LIL.SALE_PLACE = ? ");
				sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_SATIS_YERI).toString());
				index++;
			}
		}
		sqlStr.append("	  )GROUP BY SATIS_YERI,	 ");
		sqlStr.append("	         IHRACCI_UYE,	 ");
		sqlStr.append("	         KIYMET_TURU,	 ");
		sqlStr.append("	         KIYMET_SINIFI,	 ");
		sqlStr.append("	         IHRAC_LIMIT_NO,	 ");
		sqlStr.append("	         TAVAN_PARA_BIRIMI,	 ");
		sqlStr.append("	         IHRAC_LIMITI,	 ");
		sqlStr.append("	         IHRAC_LIMIT_ILK_TARIHI,	 ");
		sqlStr.append("	         IHRAC_LIMIT_SON_TARIHI,	 ");
		sqlStr.append("	         ISLEM_TL_DEGERI,	 ");
		sqlStr.append("	         KALANI_IPTAL_ADEDI,	 ");
		sqlStr.append("	         KALANI_IPTAL_TARIHI,	 ");
		sqlStr.append("	         SATIS_SEKLI,	 ");
		sqlStr.append("	         KAYNAK_KURULUS, ");
		sqlStr.append("	         FON_KULLANICISI,");
		sqlStr.append("	         YESIL_SURDURULEBILIR ");

		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;
	}

}
