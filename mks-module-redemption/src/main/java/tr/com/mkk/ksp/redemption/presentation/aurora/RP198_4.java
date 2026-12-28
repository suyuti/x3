
package tr.com.mkk.ksp.redemption.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * Java class to produce the report SQL for RP184 report.
 * 
 * @category Dibs-İtfa
 * @note Raporda dikkat edilecek husus DOYK.ISLEM_TURU=E ise ayrı bir sorgu DOSYK.ISLEM_TURU IN ('I','K')ise ayrı bir sorgu iş yapmaktadır.
 */
public class RP198_4 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder sqBuilder = new StringBuilder();

		SP sqlSp = new SP();
		int index = 0;

		String[] odemeTuru = null;

		if (!bagIn.get("ODEME_TURU").toString().equals(""))
			odemeTuru = bagIn.get("ODEME_TURU").toString().split("\\,");

		sqBuilder.append(" SELECT /* RP198 YATIRIMCI */  ");
		sqBuilder.append(" UYE, MIC, ISIN, ISLEM_TURU, FAIZ_ORANI, FAIZ_ORANI, erken_itfa_orani,  ISLEM_TARIHI, ODEME_TARIHI,   ");
		sqBuilder.append(" KIYMET_SINIFI, KIYMET_TURU, DOVIZ_KODU, ODEME_TURU, MUSTERI, SUM (NOMINAL) IPTAL_EDILEN_NOMINAL, SUM (ODEME_TUTARI) ODEME_TUTARI, PARA_BIRIMI, EK_TANIM ");
		sqBuilder.append(" FROM ( ");
		sqBuilder.append(" SELECT MBR.MBR_ID UYE, MCS.MIC MIC, ISN.ISIN ISIN, ");
		sqBuilder.append(" DECODE(DOYK.ISLEM_TURU, 'I', 'ITFA', 'K', 'KUPON','E','ERKEN_ITFA','T','TAKSITLI ITFA','A','ANAPARA','O','EK ODEME') ISLEM_TURU, ");
		sqBuilder.append(" CASE  ");
		sqBuilder.append(" WHEN (doyk.islem_turu ='I' and sc.sec_class_code = 'OST' )");
		sqBuilder.append(" THEN (SELECT MAX (faiz_orani)  FROM ost_desc od WHERE od.isin_oid = isn.objid AND record_status = 'A' AND od.ERKEN_ITFA_ODEME_TARIHI = doyk.vade_tarihi ) ");
		sqBuilder.append(" WHEN (doyk.islem_turu ='I' and sc.sec_class_code = 'DB' )");
		sqBuilder.append(" THEN (SELECT MAX (faiz_orani)  FROM dibs_desc dd WHERE dd.isin_oid = isn.objid AND record_status = 'A') ");
		sqBuilder.append(" WHEN (doyk.islem_turu = 'I' AND sc.sec_class_code = 'VDK') ");
		sqBuilder.append(
				" THEN (SELECT MAX (faiz_orani) FROM vdmk_desc WHERE isin_oid = isn.objid AND record_status = 'A' AND op_stat='ON' AND op_type='A' AND ERKEN_ITFA_ODEME_TARIHI = doyk.vade_tarihi ) ");
		sqBuilder.append(" WHEN (doyk.islem_turu ='I' and sc.sec_class_code = 'VR'  )");
		sqBuilder.append(" THEN (SELECT MAX (vd.YATARC_KIYM_DEG_ORANI) FROM varant_desc vd WHERE vd.isin_oid = isn.objid AND vd.record_status = 'A')");
		sqBuilder.append(" WHEN (doyk.islem_turu = 'I' AND sc.sec_class_code in ('Fon', 'BYF') ) ");
		sqBuilder.append(" THEN (SELECT MAX (fd.rdmp_pay_rate) FROM fon_desc fd WHERE fd.isin_oid = isn.objid AND fd.record_status = 'A') ");
		sqBuilder.append(" WHEN (doyk.islem_turu ='K' and sc.sec_class_code in ('DB','OST')) ");
		sqBuilder.append(" THEN (SELECT MAX (faiz_orani) FROM dibs_coupons dc WHERE dc.isin_oid = isn.objid AND dc.faiz_odeme_tarihi = doyk.vade_tarihi AND record_status = 'A')");
		sqBuilder.append(" WHEN (doyk.islem_turu = 'K' AND sc.sec_class_code = 'VDK') ");
		sqBuilder.append(
				" THEN (SELECT MAX (faiz_orani) FROM vdmk_coupon_desc WHERE isin_oid = isn.objid AND record_status = 'A'  AND op_stat='ON' AND op_type='A' AND doyk.vade_tarihi = faiz_odeme_tarihi ) ");
		sqBuilder.append(" WHEN (doyk.islem_turu = 'K' AND sc.sec_class_code in ('Fon', 'BYF') ) ");
		sqBuilder.append(" THEN (SELECT MAX (fcd.intr_rate) FROM fon_coupon_desc fcd WHERE fcd.isin_oid = isn.objid AND fcd.record_status = 'A' AND doyk.vade_tarihi = fcd.INTR_PAY_DATE) ");
		sqBuilder.append(" WHEN (doyk.islem_turu ='T') ");
		sqBuilder.append(" THEN (SELECT MAX (ti.odeme_orani) FROM taksitli_itfa ti WHERE ti.isin_oid = isn.objid AND ti.odeme_tarihi = doyk.vade_tarihi AND record_status = 'A')");
		sqBuilder.append(" WHEN (doyk.islem_turu ='A' and sc.sec_class_code = 'DB' )");
		sqBuilder.append(" THEN (SELECT MAX (payment_rate)  FROM DIBS_ANUITE_DESC da WHERE da.isin_oid = isn.objid AND da.payment_date = doyk.vade_tarihi AND record_status = 'A') ");
		sqBuilder.append(" WHEN (doyk.islem_turu = 'O' AND sc.sec_class_code = 'VDK') ");
		sqBuilder.append(
				" THEN (SELECT MAX (ek_odeme_orani) FROM vdmk_coupon_desc  WHERE isin_oid = isn.objid  AND record_status = 'A' AND op_stat = 'ON' AND op_type = 'A' AND doyk.vade_tarihi = ek_odeme_tarihi)");
		sqBuilder.append(" WHEN (doyk.islem_turu = 'O'  AND sc.sec_class_code = 'OST') ");
		sqBuilder.append(
				" THEN (SELECT MAX (ek_odeme_orani) FROM dibs_coupons dc  WHERE dc.isin_oid = isn.objid AND dc.ek_odeme_tarihi = doyk.vade_tarihi AND  record_status = 'A')");
		sqBuilder.append(" END as faiz_orani, ");
		sqBuilder.append(" decode(doyk.islem_turu, 'E',(SELECT od.erken_itfa_orani ");
		sqBuilder.append(" FROM ost_desc od,dibs_desc dd ");
		sqBuilder.append(" WHERE dd.ostdesc_oid = od.objid ");
		sqBuilder.append(" AND od.record_status = 'A'AND dd.record_status = 'A' ");
		sqBuilder.append(" AND od.isin_oid  = isn.objid) ) erken_itfa_orani, ");
		sqBuilder.append(" TO_CHAR(DOYK.VADE_TARIHI, 'DD/MM/YYYY') ISLEM_TARIHI, ");
		sqBuilder.append(
				" (SELECT to_char((CBAT.CORRBANK_TRANS_DATE), 'DD/MM/YYYY') FROM CORRBANK_ACC_TRANSACTIONS CBAT WHERE CBAT.OBJID = DOB.CORRBANK_ACC_TRANS_OID AND CBAT.RECORD_STATUS = 'A') as ODEME_TARIHI, ");

		sqBuilder.append(" AIM.MBR_ACC_NO MUSTERI, DOB.ISIN_NOMINAL_AMT NOMINAL, 0 ODEME_TUTARI, ");
		sqBuilder.append(" DECODE (sc.sec_class_code, ");
		sqBuilder.append(" 'DB', (SELECT (DECODE (dt.dovize_endeksli, ");
		sqBuilder.append(" '1', ");
		sqBuilder.append(" 'TRY', ");
		sqBuilder.append(" '0', ");
		sqBuilder.append(" curr.curr_code ");
		sqBuilder.append(" )) ");
		sqBuilder.append(" FROM dibs_desc dd, dibs_types dt ");
		sqBuilder.append(" WHERE    ");
		sqBuilder.append("  dd.record_status = 'A' ");
		sqBuilder.append(" AND dt.record_status = 'A' ");
		sqBuilder.append(" AND dd.dibs_turu = dt.objid ");
		sqBuilder.append(" AND dd.isin_oid = isn.objid), ");
		sqBuilder.append(" DECODE (isn.odeme_turu, 'DE', 'TRY', curr.curr_code)) ");
		sqBuilder.append(" para_birimi, ");
		sqBuilder.append(" SC.SEC_CLASS_CODE KIYMET_SINIFI, ");
		sqBuilder.append(" CURR.CURR_CODE doviz_kodu, ");
		sqBuilder.append(" DECODE (sc.sec_class_code, ");
		sqBuilder.append(" 'DB', (SELECT (DECODE (dt.dovize_endeksli, ");
		sqBuilder.append(" '1', ");
		sqBuilder.append(" 'Dövize Endeksli', ");
		sqBuilder.append(" '0', ");
		sqBuilder.append(" DECODE (curr.curr_code, ");
		sqBuilder.append(" 'TRY', 'TL Ödemeli', ");
		sqBuilder.append(" 'Döviz Ödemeli') ");
		sqBuilder.append(" )) ");
		sqBuilder.append(" FROM dibs_desc dd, dibs_types dt ");
		sqBuilder.append(" WHERE    ");
		sqBuilder.append("  dd.record_status = 'A' ");
		sqBuilder.append(" AND dt.record_status = 'A' ");
		sqBuilder.append(" AND dd.dibs_turu = dt.objid ");
		sqBuilder.append(" AND dd.isin_oid = isn.objid), ");
		sqBuilder.append(" DECODE(isn.odeme_turu, 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli', 'TL', 'TL Ödemeli', isn.odeme_turu) ) ");
		sqBuilder.append(" odeme_turu, ");
		sqBuilder.append(" st.sec_type_code kiymet_turu, ");
		sqBuilder.append(" sad.add_def_code ek_tanim ");
		sqBuilder.append(" FROM DIBS_ODEME_BILGILERI DOB, DIBS_ODEME_YAPILACAK_KIYMET DOYK, ACCS_IN_MBRS AIM, ISINS_MICS ISMC, ");
		sqBuilder.append(" ISINS ISN, MICS MCS, MEMBERS MBR, MEMBER_TYPES MBRT, CURRENCIES CURR, ");
		sqBuilder.append(" SEC_TYPES ST,");
		sqBuilder.append(" SEC_CLASSES SC, ");
		sqBuilder.append(" SEC_ADDITIONAL_DEFS SAD ");
		sqBuilder.append(" WHERE DOB.RECORD_STATUS = 'A' ");
		sqBuilder.append(" AND DOYK.RECORD_STATUS = 'A' ");
		sqBuilder.append(" AND AIM.RECORD_STATUS = 'A' ");
		sqBuilder.append(" AND ISMC.RECORD_STATUS = 'A' ");
		sqBuilder.append(" AND ISN.RECORD_STATUS = 'A' ");
		sqBuilder.append(" AND MCS.RECORD_STATUS = 'A' ");
		sqBuilder.append(" AND CURR.RECORD_STATUS = 'A' ");
		sqBuilder.append(" AND ST.RECORD_STATUS = 'A' ");
		sqBuilder.append(" AND SC.RECORD_STATUS = 'A' ");
		sqBuilder.append(" AND SAD.RECORD_STATUS = 'A' ");
		sqBuilder.append(" AND DOB.ODEME_YAP_KIYMET_OID = DOYK.OBJID ");
		sqBuilder.append(" AND DOB.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
		sqBuilder.append(" AND AIM.MBR_ID_OID = MBR.OBJID ");
		sqBuilder.append(" AND MBR.MBR_TYPE_CODE_OID = MBRT.OBJID ");
		sqBuilder.append(" AND DOB.ISIN_MIC_OID = ISMC.OBJID ");
		sqBuilder.append(" AND ISMC.ISIN_OID = ISN.OBJID ");
		sqBuilder.append(" AND ISMC.MIC_OID = MCS.OBJID ");
		sqBuilder.append(" AND ISMC.CURR_CODE_OID = CURR.OBJID ");
		sqBuilder.append(" AND DOB.SEC_ADD_DEF_CODE_OID = sad.OBJID ");
		// sqBuilder.append(" AND DOB.ODEME_TUTARI IS NOT NULL ");
		// sqBuilder.append(" AND DOB.CORRBANK_ACC_TRANS_OID IS NOT NULL ");
		sqBuilder.append(" AND DOB.DIST_LIST_OID IS NULL ");
		sqBuilder.append(" AND DOB.BALANCE_OID IS NULL ");
		sqBuilder.append(" AND ST.SEC_CLASS_CODE_OID = SC.OBJID ");
		sqBuilder.append(" AND ST.SEC_TYPE_CODE = ISN.DET_CLASS_CODE ");
		sqBuilder.append(" AND doyk.ISLEM_TURU in ('I','K','E','T','A','O') ");
		sqBuilder.append(" AND DOB.OP_STAT='OY' ");

		if (bagIn.existsBagKey("UYE1") && !bagIn.get("UYE1").toString().equals("")) {
			sqBuilder.append(" AND MBR.MBR_ID >= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("UYE1").toString());
			index++;
		}
		if (bagIn.existsBagKey("UYE2") && !bagIn.get("UYE2").toString().equals("")) {
			sqBuilder.append(" AND MBR.MBR_ID <= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("UYE2").toString());
			index++;
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqBuilder.append(" AND DOYK.VADE_TARIHI >= TO_DATE(?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH1").toString());
			index++;
		}
		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqBuilder.append(" AND DOYK.VADE_TARIHI <= TO_DATE(?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH2").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISLEM_TURU") && !bagIn.get("ISLEM_TURU").toString().equals("")) {
			sqBuilder.append(" AND DOYK.ISLEM_TURU = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISLEM_TURU").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISIN1") && !bagIn.get("ISIN1").toString().equals("")) {
			sqBuilder.append(" AND ISN.ISIN >= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN1").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN2") && !bagIn.get("ISIN2").toString().equals("")) {
			sqBuilder.append(" AND ISN.ISIN <= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN2").toString());
			index++;
		}

		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			sqBuilder.append(" AND MCS.MIC = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}

		if (bagIn.existsBagKey("HESAP1") && !bagIn.get("HESAP1").toString().equals("")) {
			sqBuilder.append(" AND AIM.MBR_ACC_NO >= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("HESAP1").toString());
			index++;
		}
		if (bagIn.existsBagKey("HESAP2") && !bagIn.get("HESAP2").toString().equals("")) {
			sqBuilder.append(" AND AIM.MBR_ACC_NO <= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("HESAP2").toString());
			index++;
		}
		if (bagIn.existsBagKey("KIYMET_SINIFI") && !bagIn.get("KIYMET_SINIFI").toString().equals("")) {
			sqBuilder.append(" AND SC.SEC_CLASS_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_SINIFI").toString());
			index++;
		}

		if (bagIn.existsBagKey("KIYMET_TURU") && !bagIn.get("KIYMET_TURU").toString().equals("")) {
			sqBuilder.append(" AND st.sec_type_code = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_TURU").toString());
			index++;
		}

		if (bagIn.existsBagKey("ODEME_TURU") && !bagIn.get("ODEME_TURU").toString().equals("")) {
			StringBuilder sb = new StringBuilder("");
			sb.append(" AND (1=0 ");
			for (int i = 0; i < odemeTuru.length; i++) {
				if (StringUtils.isNotBlank(odemeTuru[i])) {
					sb.append(" OR isn.ODEME_TURU = ? ");
					sqlSp.put("PARAMS", index, "-1", odemeTuru[i]);
					index++;
				}
			}
			sb.append(" OR EXISTS ");
			sb.append(" (SELECT 1 ");
			sb.append(" FROM sec_classes ssc ");
			sb.append(" WHERE     ssc.sec_class_code = sc.sec_class_code ");
			sb.append(" AND sc.record_status = 'A' ");
			sb.append(" AND sc.sec_class_code = 'DB' ");
			sb.append(" AND isn.odeme_turu IS NULL) ");
			sb.append(" ) ");
			sqBuilder.append(sb.toString());
		}

		sqBuilder.append(" ) a ");
		if (bagIn.existsBagKey("ODEME_TURU") && !bagIn.get("ODEME_TURU").toString().equals("")) {
			StringBuilder sb = new StringBuilder("");
			sb.append(" where a.odeme_turu in ( ");
			for (int i = 0; i < odemeTuru.length; i++) {
				if (StringUtils.isNotBlank(odemeTuru[i])) {
					if (odemeTuru[i].equals("TL"))
						sb.append(" 'TL Ödemeli' ");
					else if (odemeTuru[i].equals("DO"))
						sb.append(" 'Döviz Ödemeli' ");
					else if (odemeTuru[i].equals("DE"))
						sb.append(" 'Dövize Endeksli' ");
					if (i != odemeTuru.length - 1)
						sb.append(", ");
				}
			}
			sb.append(" ) ");
			sqBuilder.append(sb.toString());
		}

		sqBuilder.append(" GROUP BY UYE, MIC, ISIN,ISLEM_TURU, FAIZ_ORANI, erken_itfa_orani, MUSTERI,ISLEM_TARIHI,ODEME_TARIHI, PARA_BIRIMI, KIYMET_SINIFI, DOVIZ_KODU, ODEME_TURU, KIYMET_TURU, EK_TANIM ");

		sqBuilder.append(" ORDER BY UYE ");

		sqlSp.put("SQL_STR", sqBuilder.toString());

		return sqlSp;
	}

}