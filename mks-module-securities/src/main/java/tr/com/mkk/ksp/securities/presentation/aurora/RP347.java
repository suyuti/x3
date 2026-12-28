package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GECERLI_LIMIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARAMS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_YERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARIH1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARIH2;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP347 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sqlStr = new StringBuilder("");

		sqlStr.append("SELECT SATIS_YERI ,");
		sqlStr.append("IHRACCI_UYE ,");
		sqlStr.append("KIYMET_TURU ,");
		sqlStr.append("KIYMET_SINIFI ,");
		sqlStr.append("IHRAC_LIMIT_NO ,");
		sqlStr.append("TAVAN_PARA_BIRIMI ,");
		sqlStr.append("IHRAC_LIMITI ,");
		sqlStr.append("DOVIZ_KODU ,");
		sqlStr.append("IHRAC_DOVIZ_KURU ,");
		sqlStr.append("VADE_SURESI ,");
		sqlStr.append("ISLEM_TURU ,");
		sqlStr.append("ISLEM_TARIHI ,");
		sqlStr.append("ISIN ,");
		sqlStr.append("VADE_GUN_SAYISI ,");
		sqlStr.append("ISIN_NOMINAL ,");
		sqlStr.append("ISLEM_NOMINALI ,");
		sqlStr.append("ODEME_TURU ,");
		sqlStr.append("ISLEM_TL_DEGERI ,");
		sqlStr.append("SATIS_SEKLI ,");
		sqlStr.append("ODENMESI_GEREKEN_KURUL_UCRETI ,");
		sqlStr.append("ODENEN_KURUL_UCRETI ,");
		sqlStr.append("KAYDI_IHRAC , ");
		sqlStr.append("KAYNAK_KURULUS ,");
		sqlStr.append("FON_KULLANICISI , ");
		sqlStr.append("YESIL_SURDURULEBILIR ");
		sqlStr.append("FROM (/* RP347 OSBA İhraç ve Satış Limitleri Raporu */ ");
		sqlStr.append(" SELECT '' as objid,DECODE (IL.SALE_PLACE, 'YI', 'Yurt İçi', 'YD', 'Yurt Dışı', '') AS SATIS_YERI,");
		sqlStr.append(" MEMBER.MBR_ID AS IHRACCI_UYE,");
		sqlStr.append("  ST.SEC_TYPE_CODE AS KIYMET_TURU ,");
		sqlStr.append("  SC.SEC_CLASS_CODE AS KIYMET_SINIFI ,");
		sqlStr.append("  IL.ISSUE_LIMIT_NO AS IHRAC_LIMIT_NO, ");
		sqlStr.append("  IL.SOURCE_ORG AS KAYNAK_KURULUS, ");
		sqlStr.append("  IL.FUND_USER AS FON_KULLANICISI, ");
		sqlStr.append("  (SELECT curr_desc FROM currencies WHERE objid = IL.CURR_CODE_OID)  AS TAVAN_PARA_BIRIMI, ");
		sqlStr.append("  IL.AMOUNT AS IHRAC_LIMITI, ");
		sqlStr.append("  CURR.CURR_CODE AS DOVIZ_KODU, ");
		sqlStr.append("  I.IHRAC_DOVIZ_KURU AS IHRAC_DOVIZ_KURU, ");
		sqlStr.append("  TO_DATE (I.VADESI, 'DD/MM/YYYY') - TO_DATE (I.VADE_BASLANGIC_TARIHI, 'DD/MM/YYYY') AS VADE_SURESI, ");
		sqlStr.append("  DECODE (MF.MSG_FUNCTION, 'APPROVE_USD', 'Havuzdan pay iptali', '') AS ISLEM_TURU, ");
		sqlStr.append("  TO_CHAR (O.OP_DATE, 'DD/MM/YYYY') AS ISLEM_TARIHI, ");
		sqlStr.append("  I.ISIN AS ISIN, ");
		sqlStr.append("  TO_DATE (I.VADESI, 'DD/MM/YYYY') - TO_DATE (I.EXP_DATE, 'DD/MM/YYYY') AS VADE_GUN_SAYISI ,");
		sqlStr.append("  I.CAPITAL AS ISIN_NOMINAL ,");
		sqlStr.append("  O.AMOUNT AS ISLEM_NOMINALI, ");
		sqlStr.append("  I.ODEME_TURU AS ODEME_TURU, ");
		sqlStr.append("  CASE I.ODEME_TURU WHEN 'TL' THEN O.AMOUNT WHEN 'DO' THEN O.AMOUNT * I.IHRAC_DOVIZ_KURU WHEN 'DE' THEN O.AMOUNT * I.IHRAC_DOVIZ_KURU END AS ISLEM_TL_DEGERI,  ");
		sqlStr.append("  DECODE ( ");
		sqlStr.append("  il.SALE_TYPE, ");
		sqlStr.append("  'E', 'Tahsisli Satış' ,");
		sqlStr.append("  'H', 'Halka arz',  ");
		sqlStr.append("  'Y', 'Yurt Dışı' ,");
		sqlStr.append("  'N', 'Nitelikli Yatırımcılara Satış', ");
		sqlStr.append("  'K', 'Kitle Fonlaması', ");
		sqlStr.append("  'E,H', 'Tahsisli Satış,Halka arz', ");
		sqlStr.append("  'E,N', 'Tahsisli Satış,Nitelikli Yatırımcılara Satış',  ");
		sqlStr.append("  'E,K', 'Tahsisli Satış,Kitle Fonlaması',  ");
		sqlStr.append("  'H,N', 'Halka arz,Nitelikli Yatırımcılara Satış', ");
		sqlStr.append("  'H,K', 'Halka arz,Kitle Fonlaması', ");
		sqlStr.append("  'N,K', 'Nitelikli Yatırımcılara Satış,Kitle Fonlaması', ");
		sqlStr.append("  'E,H,K','Tahsisli Satış,Halka arz,Kitle Fonlaması',");
		sqlStr.append("  'E,N,K','Tahsisli Satış,Nitelikli Yatırımcılara Satış,Kitle Fonlaması',");
		sqlStr.append("  'H,N,K','Halka arz,Nitelikli Yatırımcılara Satış,Kitle Fonlaması', ");
		sqlStr.append("  'E,H,N','Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış', ");
		sqlStr.append("  'E,H,N,K','Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış,Kitle Fonlaması') ");
		sqlStr.append("  AS SATIS_SEKLI, ");
		sqlStr.append("  0 AS ODENMESI_GEREKEN_KURUL_UCRETI, ");
		sqlStr.append("  0 AS ODENEN_KURUL_UCRETI, ");
		sqlStr.append("  DECODE(I.KAYDI_IHRAC, 'Y','Evet','N', 'Hayır') KAYDI_IHRAC, ");
		sqlStr.append("  DECODE(IL.GREEN_SUST, 'Y', 'YEŞİL', 'S', 'SÜRDÜRÜLEBİLİR','SY', 'YEŞİL VE SÜRDÜRÜLEBİLİR') AS YESIL_SURDURULEBILIR ");
		sqlStr.append("  FROM LMT_ISSUE_LIMITS il, ");
		sqlStr.append("  LMT_SEC_GROUPS sg, ");
		sqlStr.append("  LMT_OPERATIONS o ,");
		sqlStr.append("  SEC_CLASSES sc, ");
		sqlStr.append("  ISINS_MICs im ,");
		sqlStr.append("  ISINS i, ");
		sqlStr.append("  MESSAGES m ,");
		sqlStr.append("  MSG_FUNCTIONS mf ,");
		sqlStr.append("  MEMBERS MEMBER, ");
		sqlStr.append("  CURRENCIES CURR, ");
		sqlStr.append("  SEC_TYPES ST ");
		sqlStr.append("  WHERE     o.LMT_ISSUE_LIMIT_OID = il.OBJID ");
		sqlStr.append("  AND IL.LMT_SEC_GROUP_OID = SG.OBJID ");
		sqlStr.append("  AND IL.SEC_CLASS_OID = SC.OBJID ");
		sqlStr.append("  AND O.ISIN_MIC_OID = IM.OBJID ");
		sqlStr.append("  AND IM.ISIN_OID = I.OBJID ");
		sqlStr.append("  AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
		sqlStr.append("  AND MEMBER.OBJID = IL.MBR_ID_OID  ");
		sqlStr.append("  AND M.MSG_FUNCTION_OID = MF.OBJID ");
		sqlStr.append("  AND O.MSG_ID_OID = M.OBJID ");
		sqlStr.append("  AND (SC.SEC_CLASS_CODE = 'OST' OR SC.SEC_CLASS_CODE = 'VDK') ");
		sqlStr.append("  AND MF.MSG_FUNCTION = 'APPROVE_USD' ");
		sqlStr.append("  AND IL.RECORD_STATUS = 'A' ");
		sqlStr.append("  AND SG.RECORD_STATUS = 'A' ");
		sqlStr.append("  AND O.RECORD_STATUS = 'A' ");
		sqlStr.append("  AND ST.RECORD_STATUS = 'A' ");
		sqlStr.append("  AND O.LMT_ISSUE_LIMIT_OID = IL.OBJID ");
		sqlStr.append("  AND SC.RECORD_STATUS = 'A' ");
		sqlStr.append("  AND IM.RECORD_STATUS = 'A' ");
		sqlStr.append("  AND I.RECORD_STATUS = 'A' ");
		sqlStr.append("  AND M.RECORD_STATUS = 'A' ");
		sqlStr.append("  AND MF.RECORD_STATUS = 'A'  ");
		sqlStr.append("  AND MEMBER.RECORD_STATUS = 'A' ");
		sqlStr.append("  AND CURR.RECORD_STATUS = 'A' ");
		sqlStr.append("  AND CURR.OBJID = IL.CURR_CODE_OID ");
		sqlStr.append("  AND IL.OP_STAT = 'ON' ");

		if (inBag.existsBagKey(PARAM_KEY_IHRACCI_UYE) && !inBag.get(PARAM_KEY_IHRACCI_UYE).toString().equals("")) {
			sqlStr.append(" AND MEMBER.MBR_ID = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_IHRACCI_UYE).toString());
			index++;
		}

		if (inBag.existsBagKey(PARAM_KEY_KIYMET_TURU) && !inBag.get(PARAM_KEY_KIYMET_TURU).toString().equals("")) {
			sqlStr.append("AND ST.SEC_TYPE_CODE = ?  ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_KIYMET_TURU).toString());
			index++;
		}

		if (inBag.existsBagKey(PARAM_KEY_IHRAC_LIMIT_NO) && !inBag.get(PARAM_KEY_IHRAC_LIMIT_NO).toString().equals("")) {
			sqlStr.append("AND IL.ISSUE_LIMIT_NO = ?   ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_IHRAC_LIMIT_NO).toString());
			index++;
		}

		if (inBag.existsBagKey(PARAM_KEY_GECERLI_LIMIT) && !inBag.get(PARAM_KEY_GECERLI_LIMIT).toString().equals("")
		        && inBag.get(PARAM_KEY_GECERLI_LIMIT).toString().equals("EVET")) {

			sqlStr.append("AND TO_DATE(?,'YYYYMMDD') >= IL.START_DATE and TO_DATE(?,'YYYYMMDD') <= IL.END_DATE  ");
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());

		}

		if (inBag.existsBagKey(PARAM_KEY_SATIS_YERI) && !inBag.get(PARAM_KEY_SATIS_YERI).toString().equals("")) {
			sqlStr.append("AND  IL.SALE_PLACE = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_SATIS_YERI).toString());
			index++;
		}

		if ((!("".equals(inBag.get(PARAM_KEY_TARIH1).toString()))) && (!("".equals(inBag.get(PARAM_KEY_TARIH2).toString())))) {
			sqlStr.append("AND  trunc(o.op_date) >= TO_DATE(?,'YYYYMMDD') AND trunc(o.op_date) <= TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", inBag.get(PARAM_KEY_TARIH1).toString());
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", inBag.get(PARAM_KEY_TARIH2).toString());
		}
		sqlStr.append(" UNION ALL ");
		sqlStr.append(" SELECT distinct '' as objid, DECODE (IL.SALE_PLACE ,");
		sqlStr.append(" 'YI', 'Yurt İçi', ");
		sqlStr.append(" 'YD', 'Yurt Dışı', '')");
		sqlStr.append(" AS SATIS_YERI, ");
		sqlStr.append(" MEMBER.MBR_ID AS IHRACCI_UYE, ");
		sqlStr.append(" ST.SEC_TYPE_CODE AS KIYMET_TURU ,");
		sqlStr.append(" SC.SEC_CLASS_CODE AS KIYMET_SINIFI ,");
		sqlStr.append(" IL.ISSUE_LIMIT_NO AS IHRAC_LIMIT_NO, ");
		sqlStr.append("  IL.SOURCE_ORG AS KAYNAK_KURULUS, ");
		sqlStr.append("  IL.FUND_USER AS FON_KULLANICISI, ");
		sqlStr.append(" (SELECT curr_desc ");
		sqlStr.append(" FROM currencies ");
		sqlStr.append("   WHERE objid = IL.CURR_CODE_OID) ");
		sqlStr.append(" AS TAVAN_PARA_BIRIMI, ");
		sqlStr.append(" IL.AMOUNT AS IHRAC_LIMITI, ");
		sqlStr.append(" CURR.CURR_CODE AS DOVIZ_KODU, ");
		sqlStr.append(" I.IHRAC_DOVIZ_KURU AS IHRAC_DOVIZ_KURU, ");
		sqlStr.append("   TO_DATE (I.VADESI, 'DD/MM/YYYY') ");
		sqlStr.append(" - TO_DATE (I.VADE_BASLANGIC_TARIHI, 'DD/MM/YYYY') ");
		sqlStr.append(" AS VADE_SURESI, ");
		sqlStr.append(" DECODE (MF.MSG_FUNCTION,  ");
		sqlStr.append(" 'CONFIRM_PON', 'İhraç', ");
		sqlStr.append(" 'NEW_PON', 'İhraç',  ");
		sqlStr.append(" 'APPROVE_PON', 'İhraç', ");
		sqlStr.append(" 'ACCEPT_PON_SPK', 'İhraç', ");
		sqlStr.append(" 'FIRST_ACCEPT_PON_SPK', 'İhraç', ");
		sqlStr.append(" 'ACCEPT_PON', 'İhraç' ,  '')");
		sqlStr.append(" AS ISLEM_TURU, ");
		sqlStr.append(" TO_CHAR (O.OP_DATE, 'DD/MM/YYYY') AS ISLEM_TARIHI, ");
		sqlStr.append(" I.ISIN AS ISIN, ");
		sqlStr.append(" TO_DATE (I.VADESI, 'DD/MM/YYYY') - TO_DATE (I.EXP_DATE, 'DD/MM/YYYY') ");
		sqlStr.append(" AS VADE_GUN_SAYISI ,");
		sqlStr.append(" I.CAPITAL AS ISIN_NOMINAL ,");
		sqlStr.append(" O.AMOUNT AS ISLEM_NOMINALI, ");
		sqlStr.append(" I.ODEME_TURU AS ODEME_TURU, ");
		sqlStr.append(" CASE I.ODEME_TURU ");
		sqlStr.append(" WHEN 'TL' THEN O.AMOUNT ");
		sqlStr.append(" WHEN 'DO' THEN O.AMOUNT * I.IHRAC_DOVIZ_KURU ");
		sqlStr.append(" WHEN 'DE' THEN O.AMOUNT * I.IHRAC_DOVIZ_KURU ");
		sqlStr.append(" END ");
		sqlStr.append(" AS ISLEM_TL_DEGERI,  ");
		sqlStr.append("  DECODE ( ");
		sqlStr.append("  il.SALE_TYPE, ");
		sqlStr.append("  'E', 'Tahsisli Satış' ,");
		sqlStr.append("  'H', 'Halka arz',  ");
		sqlStr.append("  'Y', 'Yurt Dışı' ,");
		sqlStr.append("  'N', 'Nitelikli Yatırımcılara Satış', ");
		sqlStr.append("  'K', 'Kitle Fonlaması', ");
		sqlStr.append("  'E,H', 'Tahsisli Satış,Halka arz', ");
		sqlStr.append("  'E,N', 'Tahsisli Satış,Nitelikli Yatırımcılara Satış',  ");
		sqlStr.append("  'E,K', 'Tahsisli Satış,Kitle Fonlaması',  ");
		sqlStr.append("  'H,N', 'Halka arz,Nitelikli Yatırımcılara Satış', ");
		sqlStr.append("  'H,K', 'Halka arz,Kitle Fonlaması', ");
		sqlStr.append("  'N,K', 'Nitelikli Yatırımcılara Satış,Kitle Fonlaması', ");
		sqlStr.append("  'E,H,K','Tahsisli Satış,Halka arz,Kitle Fonlaması',");
		sqlStr.append("  'E,N,K','Tahsisli Satış,Nitelikli Yatırımcılara Satış,Kitle Fonlaması',");
		sqlStr.append("  'H,N,K','Halka arz,Nitelikli Yatırımcılara Satış,Kitle Fonlaması', ");
		sqlStr.append("  'E,H,N','Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış', ");
		sqlStr.append("  'E,H,N,K','Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış,Kitle Fonlaması') ");
		sqlStr.append("  AS SATIS_SEKLI, ");
		sqlStr.append(" pn.BOARD_PRICE AS ODENMESI_GEREKEN_KURUL_UCRETI, ");
		sqlStr.append(" pn.PAID_PRICE AS ODENEN_KURUL_UCRETI ,");
		sqlStr.append(" DECODE(I.KAYDI_IHRAC, 'Y','Evet','N', 'Hayır') KAYDI_IHRAC,");
		sqlStr.append(" DECODE(IL.GREEN_SUST, 'Y', 'YEŞİL', 'S', 'SÜRDÜRÜLEBİLİR','SY', 'YEŞİL VE SÜRDÜRÜLEBİLİR') AS YESIL_SURDURULEBILIR ");
		sqlStr.append("   FROM LMT_ISSUE_LIMITS il, ");
		sqlStr.append(" LMT_SEC_GROUPS sg, ");
		sqlStr.append(" LMT_OPERATIONS o ,");
		sqlStr.append(" SEC_CLASSES sc, ");
		sqlStr.append(" ISINS_MICs im ,");
		sqlStr.append(" ISINS i, ");
		sqlStr.append(" MESSAGES m ,");
		sqlStr.append(" MSG_FUNCTIONS mf ,");
		sqlStr.append(" MEMBERS MEMBER, ");
		sqlStr.append(" SEC_TYPES ST ,");
		sqlStr.append(" CURRENCIES CURR, ");
		sqlStr.append(" PUBOFF_NOTIFIES pn ");
		sqlStr.append(" WHERE     pn.ISIN_MIC_OID = o.ISIN_MIC_OID ");
		sqlStr.append(" AND TRUNC (pn.pub_process_date) = TRUNC (o.op_date) ");
		sqlStr.append(" AND O.LMT_ISSUE_LIMIT_OID = il.OBJID ");
		sqlStr.append(" AND IL.LMT_SEC_GROUP_OID = SG.OBJID ");
		sqlStr.append(" AND IL.OBJID = O.LMT_ISSUE_LIMIT_OID ");
		sqlStr.append(" AND IL.SEC_CLASS_OID = SC.OBJID ");
		sqlStr.append(" AND o.ISIN_MIC_OID = IM.OBJID ");
		sqlStr.append(" AND IM.ISIN_OID = I.OBJID ");
		sqlStr.append(" AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
		sqlStr.append(" AND MEMBER.OBJID = IL.MBR_ID_OID  ");
		sqlStr.append(" AND M.MSG_FUNCTION_OID = MF.OBJID ");
		sqlStr.append(" AND O.MSG_ID_OID = M.OBJID ");
		sqlStr.append(" AND (SC.SEC_CLASS_CODE = 'OST' OR SC.SEC_CLASS_CODE = 'VDK') ");
		sqlStr.append(" AND MF.MSG_FUNCTION IN ('CONFIRM_PON', 'NEW_PON', 'APPROVE_PON', 'ACCEPT_PON', 'ACCEPT_PON_SPK', 'FIRST_ACCEPT_PON_SPK') ");
		sqlStr.append(" AND pn.record_status = 'A' ");
		sqlStr.append(" AND IL.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND SG.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND O.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND ST.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND CURR.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND CURR.OBJID = IL.CURR_CODE_OID ");
		sqlStr.append(" AND SC.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND IM.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND I.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND M.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND MF.RECORD_STATUS = 'A'  ");
		sqlStr.append(" AND MEMBER.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND IL.OP_STAT = 'ON' ");
		sqlStr.append(" AND pn.OP_CODE = 'KO' ");
		sqlStr.append(" AND O.OP_DATE >= TO_DATE ('20130601', 'yyyyMMdd') ");

		if (inBag.existsBagKey(PARAM_KEY_KIYMET_TURU) && !inBag.get(PARAM_KEY_KIYMET_TURU).toString().equals("")) {
			boolean existInSecTypesAU = existInSecTypesAU(inBag.get(PARAM_KEY_KIYMET_TURU).toString());
			if (!existInSecTypesAU) {
				sqlStr.append("AND PN.AMOUNT = O.AMOUNT ");
			}

		}

		if (inBag.existsBagKey(PARAM_KEY_IHRACCI_UYE) && !inBag.get(PARAM_KEY_IHRACCI_UYE).toString().equals("")) {
			sqlStr.append("AND MEMBER.MBR_ID = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_IHRACCI_UYE).toString());
			index++;
		}

		if (inBag.existsBagKey(PARAM_KEY_KIYMET_TURU) && !inBag.get(PARAM_KEY_KIYMET_TURU).toString().equals("")) {
			sqlStr.append("AND ST.SEC_TYPE_CODE = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_KIYMET_TURU).toString());
			index++;
		}

		if (inBag.existsBagKey(PARAM_KEY_IHRAC_LIMIT_NO) && !inBag.get(PARAM_KEY_IHRAC_LIMIT_NO).toString().equals("")) {
			sqlStr.append("AND IL.ISSUE_LIMIT_NO = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_IHRAC_LIMIT_NO).toString());
			index++;
		}

		if (inBag.existsBagKey(PARAM_KEY_GECERLI_LIMIT) && !inBag.get(PARAM_KEY_GECERLI_LIMIT).toString().equals("")
		        && inBag.get(PARAM_KEY_GECERLI_LIMIT).toString().equals("EVET")) {
			sqlStr.append("AND TO_DATE(?,'YYYYMMDD') >= IL.START_DATE and TO_DATE(?,'YYYYMMDD') <= IL.END_DATE ");
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());

		}

		if (inBag.existsBagKey(PARAM_KEY_SATIS_YERI) && !inBag.get(PARAM_KEY_SATIS_YERI).toString().equals("")) {
			sqlStr.append("AND IL.SALE_PLACE = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_SATIS_YERI).toString());
			index++;
		}
		if ((!("".equals(inBag.get(PARAM_KEY_TARIH1).toString()))) && (!("".equals(inBag.get(PARAM_KEY_TARIH2).toString())))) {
			sqlStr.append("AND trunc(o.op_date) >= TO_DATE(?,'YYYYMMDD') AND trunc(o.op_date) <= TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", inBag.get(PARAM_KEY_TARIH1).toString());
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", inBag.get(PARAM_KEY_TARIH2).toString());
		}

		sqlStr.append(" UNION ALL ");
		sqlStr.append(" SELECT '' as objid, DECODE (IL.SALE_PLACE ,");
		sqlStr.append(" 'YI', 'Yurt İçi', ");
		sqlStr.append(" 'YD', 'Yurt Dışı', ");
		sqlStr.append(" '') ");
		sqlStr.append(" AS SATIS_YERI, ");
		sqlStr.append(" MEMBER.MBR_ID AS IHRACCI_UYE, ");
		sqlStr.append(" ST.SEC_TYPE_CODE AS KIYMET_TURU ,");
		sqlStr.append(" SC.SEC_CLASS_CODE AS KIYMET_SINIFI ,");
		sqlStr.append(" IL.ISSUE_LIMIT_NO AS IHRAC_LIMIT_NO, ");
		sqlStr.append("  IL.SOURCE_ORG AS KAYNAK_KURULUS, ");
		sqlStr.append("  IL.FUND_USER AS FON_KULLANICISI, ");
		sqlStr.append(" (SELECT curr_desc ");
		sqlStr.append(" FROM currencies ");
		sqlStr.append("   WHERE objid = IL.CURR_CODE_OID) ");
		sqlStr.append(" AS TAVAN_PARA_BIRIMI, ");
		sqlStr.append(" IL.AMOUNT AS IHRAC_LIMITI, ");
		sqlStr.append(" CURR.CURR_CODE AS DOVIZ_KODU, ");
		sqlStr.append(" I.IHRAC_DOVIZ_KURU AS IHRAC_DOVIZ_KURU, ");
		sqlStr.append("   TO_DATE (I.VADESI, 'DD/MM/YYYY') ");
		sqlStr.append(" - TO_DATE (I.VADE_BASLANGIC_TARIHI, 'DD/MM/YYYY') ");
		sqlStr.append(" AS VADE_SURESI, ");
		sqlStr.append(" DECODE (MF.MSG_FUNCTION,  ");
		sqlStr.append(" 'CONFIRM_PON', 'İhraç', ");
		sqlStr.append(" 'NEW_PON', 'İhraç',  ");
		sqlStr.append(" 'APPROVE_PON', 'İhraç', ");
		sqlStr.append(" 'ACCEPT_PON_SPK', 'İhraç', ");
		sqlStr.append(" 'FIRST_ACCEPT_PON_SPK', 'İhraç', ");
		sqlStr.append(" 'ACCEPT_PON', 'İhraç' ,");
		sqlStr.append(" '') ");
		sqlStr.append(" AS ISLEM_TURU, ");
		sqlStr.append(" TO_CHAR (O.OP_DATE, 'DD/MM/YYYY') AS ISLEM_TARIHI, ");
		sqlStr.append(" I.ISIN AS ISIN, ");
		sqlStr.append(" TO_DATE (I.VADESI, 'DD/MM/YYYY') - TO_DATE (I.EXP_DATE, 'DD/MM/YYYY') ");
		sqlStr.append(" AS VADE_GUN_SAYISI ,");
		sqlStr.append(" I.CAPITAL AS ISIN_NOMINAL ,");
		sqlStr.append(" O.AMOUNT AS ISLEM_NOMINALI, ");
		sqlStr.append(" I.ODEME_TURU AS ODEME_TURU, ");
		sqlStr.append(" CASE I.ODEME_TURU ");
		sqlStr.append(" WHEN 'TL' THEN O.AMOUNT ");
		sqlStr.append(" WHEN 'DO' THEN O.AMOUNT * I.IHRAC_DOVIZ_KURU ");
		sqlStr.append(" WHEN 'DE' THEN O.AMOUNT * I.IHRAC_DOVIZ_KURU ");
		sqlStr.append(" END ");
		sqlStr.append(" AS ISLEM_TL_DEGERI,  ");
		sqlStr.append("  DECODE ( ");
		sqlStr.append("  il.SALE_TYPE, ");
		sqlStr.append("  'E', 'Tahsisli Satış' ,");
		sqlStr.append("  'H', 'Halka arz',  ");
		sqlStr.append("  'Y', 'Yurt Dışı' ,");
		sqlStr.append("  'N', 'Nitelikli Yatırımcılara Satış', ");
		sqlStr.append("  'K', 'Kitle Fonlaması', ");
		sqlStr.append("  'E,H', 'Tahsisli Satış,Halka arz', ");
		sqlStr.append("  'E,N', 'Tahsisli Satış,Nitelikli Yatırımcılara Satış',  ");
		sqlStr.append("  'E,K', 'Tahsisli Satış,Kitle Fonlaması',  ");
		sqlStr.append("  'H,N', 'Halka arz,Nitelikli Yatırımcılara Satış', ");
		sqlStr.append("  'H,K', 'Halka arz,Kitle Fonlaması', ");
		sqlStr.append("  'N,K', 'Nitelikli Yatırımcılara Satış,Kitle Fonlaması', ");
		sqlStr.append("  'E,H,K','Tahsisli Satış,Halka arz,Kitle Fonlaması',");
		sqlStr.append("  'E,N,K','Tahsisli Satış,Nitelikli Yatırımcılara Satış,Kitle Fonlaması',");
		sqlStr.append("  'H,N,K','Halka arz,Nitelikli Yatırımcılara Satış,Kitle Fonlaması', ");
		sqlStr.append("  'E,H,N','Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış', ");
		sqlStr.append("  'E,H,N,K','Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış,Kitle Fonlaması') ");
		sqlStr.append("  AS SATIS_SEKLI, ");
		sqlStr.append(" 0 AS ODENMESI_GEREKEN_KURUL_UCRETI, ");
		sqlStr.append(" 0 AS ODENEN_KURUL_UCRETI, ");
		sqlStr.append(" DECODE(I.KAYDI_IHRAC, 'Y','Evet','N', 'Hayır') KAYDI_IHRAC, ");
		sqlStr.append(" DECODE(IL.GREEN_SUST, 'Y', 'YEŞİL', 'S', 'SÜRDÜRÜLEBİLİR','SY', 'YEŞİL VE SÜRDÜRÜLEBİLİR') AS YESIL_SURDURULEBILIR ");
		sqlStr.append("   FROM LMT_ISSUE_LIMITS il, ");
		sqlStr.append(" LMT_SEC_GROUPS sg, ");
		sqlStr.append(" LMT_OPERATIONS o ,");
		sqlStr.append(" SEC_CLASSES sc, ");
		sqlStr.append(" ISINS_MICs im ,");
		sqlStr.append(" ISINS i, ");
		sqlStr.append(" MESSAGES m ,");
		sqlStr.append(" MSG_FUNCTIONS mf ,");
		sqlStr.append(" MEMBERS MEMBER, ");
		sqlStr.append(" SEC_TYPES ST ,");
		sqlStr.append(" CURRENCIES CURR ");
		sqlStr.append(" WHERE   O.LMT_ISSUE_LIMIT_OID = il.OBJID ");
		sqlStr.append(" AND IL.LMT_SEC_GROUP_OID = SG.OBJID ");
		sqlStr.append(" AND IL.OBJID = O.LMT_ISSUE_LIMIT_OID ");
		sqlStr.append(" AND IL.SEC_CLASS_OID = SC.OBJID ");
		sqlStr.append(" AND o.ISIN_MIC_OID = IM.OBJID ");
		sqlStr.append(" AND IM.ISIN_OID = I.OBJID ");
		sqlStr.append(" AND I.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
		sqlStr.append(" AND MEMBER.OBJID = IL.MBR_ID_OID  ");
		sqlStr.append(" AND M.MSG_FUNCTION_OID = MF.OBJID ");
		sqlStr.append(" AND O.MSG_ID_OID = M.OBJID ");
		sqlStr.append(" AND (SC.SEC_CLASS_CODE = 'OST' OR SC.SEC_CLASS_CODE = 'VDK') ");
		sqlStr.append(" AND MF.MSG_FUNCTION IN ('CONFIRM_PON', 'NEW_PON', 'APPROVE_PON', 'ACCEPT_PON', 'ACCEPT_PON_SPK', 'FIRST_ACCEPT_PON_SPK') ");
		sqlStr.append(" AND IL.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND SG.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND O.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND ST.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND CURR.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND CURR.OBJID = IL.CURR_CODE_OID ");
		sqlStr.append(" AND SC.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND IM.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND I.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND M.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND MF.RECORD_STATUS = 'A'  ");
		sqlStr.append(" AND MEMBER.RECORD_STATUS = 'A' ");
		sqlStr.append(" AND IL.OP_STAT = 'ON' ");
		sqlStr.append(" AND O.OP_DATE < TO_DATE ('20130601', 'yyyyMMdd')  ");

		if (inBag.existsBagKey(PARAM_KEY_IHRACCI_UYE) && !inBag.get(PARAM_KEY_IHRACCI_UYE).toString().equals("")) {
			sqlStr.append("AND MEMBER.MBR_ID = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_IHRACCI_UYE).toString());
			index++;
		}

		if (inBag.existsBagKey(PARAM_KEY_KIYMET_TURU) && !inBag.get(PARAM_KEY_KIYMET_TURU).toString().equals("")) {
			sqlStr.append("AND ST.SEC_TYPE_CODE = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_KIYMET_TURU).toString());
			index++;
		}

		if (inBag.existsBagKey(PARAM_KEY_IHRAC_LIMIT_NO) && !inBag.get(PARAM_KEY_IHRAC_LIMIT_NO).toString().equals("")) {
			sqlStr.append("AND IL.ISSUE_LIMIT_NO = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_IHRAC_LIMIT_NO).toString());
			index++;
		}

		if (inBag.existsBagKey(PARAM_KEY_GECERLI_LIMIT) && !inBag.get(PARAM_KEY_GECERLI_LIMIT).toString().equals("")
		        && inBag.get(PARAM_KEY_GECERLI_LIMIT).toString().equals("EVET")) {
			sqlStr.append("AND TO_DATE(?,'YYYYMMDD') >= IL.START_DATE and TO_DATE(?,'YYYYMMDD') <= IL.END_DATE ");
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", new MKKDateTime(true).toDateString());

		}

		if (inBag.existsBagKey(PARAM_KEY_SATIS_YERI) && !inBag.get(PARAM_KEY_SATIS_YERI).toString().equals("")) {
			sqlStr.append("AND IL.SALE_PLACE = ? ");
			sqlSp.put(PARAM_KEY_PARAMS, index, "-1", inBag.get(PARAM_KEY_SATIS_YERI).toString());
			index++;
		}
		if ((!("".equals(inBag.get(PARAM_KEY_TARIH1).toString()))) && (!("".equals(inBag.get(PARAM_KEY_TARIH2).toString())))) {
			sqlStr.append("AND trunc(o.op_date) >= TO_DATE(?,'YYYYMMDD') AND trunc(o.op_date) <= TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", inBag.get(PARAM_KEY_TARIH1).toString());
			sqlSp.put(PARAM_KEY_PARAMS, index++, "-1", inBag.get(PARAM_KEY_TARIH2).toString());
		}

		sqlStr.append(") a ");

		sqlStr.append(" ORDER BY ");
		sqlStr.append("a.IHRAC_LIMIT_NO ");
		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;
	}

	public static boolean existInSecTypesAU(String detClassCode) throws KSPException {
		boolean existInSecTypesAU = false;

		try {
			String secTypes = CacheUtil.getGeneralParamByKeyCode("SEC_TYPES_DEFINED_NON_CURRENCY").getKeyValue();
			String[] secTypeArray = secTypes.split(",");
			for (int i = 0; i < secTypeArray.length; i++) {
				if (StringUtils.equals(secTypeArray[i], detClassCode)) {
					existInSecTypesAU = true;
					break;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return existInSecTypesAU;
	}

	/**
	 * <b>Servis adi: </b> MKK_GET_SEC_TYPE_SEC_CLASS_OST_VDK <br>
	 * <b>Amac: </b>Kıymet Sınıfı OST ve VDK olan tüm kıymetleri döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>LIST</b>: SEC_TYPE_CODE - SEC_TYPE_DESC - SEC_CLASS_CODE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_SEC_TYPE_SEC_CLASS_OST_VDK, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_SEC_TYPE_SEC_CLASS_OST_VDK)
	public static CSBag getSecTypesSecClassOST_VDK(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
				
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select st.secTypeCode, ");
			queryBuilder.append("       st.secTypeDesc, ");
			queryBuilder.append("       sc.secClassCode ");
			queryBuilder.append("  from SecType st,     ");
			queryBuilder.append("      SecClasses sc   ");
			queryBuilder.append(" where st.secClassCodeOid = sc.objid ");
			queryBuilder.append(String.format("and (sc.secClassCode = '%s' or sc.secClassCode = '%s') ", KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL, KSPConstants.SECURITY_CLASS_CODE_VDK));

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				Object[] obj = list.get(i);
				outBag.put("LIST", i, 0, obj[0].toString());
				outBag.put("LIST", i, 1, obj[1].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}
}
