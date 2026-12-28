/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.redemption.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP197_3 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder sqlStr = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;

		String[] odemeTuru = null;

		if (!bagIn.get("ODEME_TURU").toString().equals(""))
			odemeTuru = bagIn.get("ODEME_TURU").toString().split("\\,");

		sqlStr.append(" SELECT /* RP197 YATIRIMCI DETAY */ uye, mic, isin, doviz_kodu, odeme_turu, alt_hesap, islem_turu, faiz_orani, islem_tarihi, ");
		sqlStr.append(" musteri, REHIN_UYE, REHIN_HESAP_NO, SUM (nominal) nominal, para_birimi, kiymet_sinifi, kiymet_turu, ek_tanim ");
		sqlStr.append(" FROM (SELECT /* RP197 YATIRIMCI DETAY */ mbr.mbr_id uye, mcs.mic mic, ");
		sqlStr.append(" isn.isin isin, sac.sub_acc_code alt_hesap, ");
		sqlStr.append(" DECODE (doyk.islem_turu, 'I', 'ITFA', 'K', 'KUPON','E','ERKEN ITFA','T','TAKSITLI ITFA','A','ANAPARA' , 'O','EK ODEME') islem_turu, ");
		sqlStr.append(" CASE  ");
		sqlStr.append(" WHEN (doyk.islem_turu ='I' and sc.sec_class_code != 'VR' AND sc.sec_class_code != 'VDK' AND sc.sec_class_code != 'Fon')");
		sqlStr.append(" THEN (SELECT MAX (faiz_orani)  FROM dibs_desc dd WHERE dd.isin_oid = isn.objid AND record_status = 'A') ");
		sqlStr.append(" WHEN (doyk.islem_turu = 'I' AND sc.sec_class_code = 'VDK') ");
		sqlStr.append(" THEN (SELECT MAX (faiz_orani) FROM vdmk_desc WHERE isin_oid = isn.objid AND record_status = 'A' AND op_stat='ON' AND op_type='A') ");
		sqlStr.append(" WHEN (doyk.islem_turu ='I' and sc.sec_class_code = 'VR'  )");
		sqlStr.append(" THEN (SELECT MAX (vd.YATARC_KIYM_DEG_ORANI) FROM varant_desc vd WHERE vd.isin_oid = isn.objid AND vd.record_status = 'A' AND vd.OP_STAT = 'ON') ");
		sqlStr.append(" WHEN (doyk.islem_turu = 'I' AND sc.sec_class_code = 'Fon') ");
		sqlStr.append(" THEN (SELECT MAX (fd.rdmp_pay_rate) FROM fon_desc fd WHERE fd.isin_oid = isn.objid AND fd.record_status = 'A') ");
		sqlStr.append(" WHEN (doyk.islem_turu = 'K' AND sc.sec_class_code = 'VDK') ");
		sqlStr.append(
				" THEN (SELECT MAX (faiz_orani) FROM vdmk_coupon_desc WHERE isin_oid = isn.objid AND record_status = 'A' AND op_stat='ON' AND op_type='A' AND doyk.vade_tarihi = faiz_odeme_tarihi) ");
		sqlStr.append(" WHEN (doyk.islem_turu = 'K' AND sc.sec_class_code = 'Fon') ");
		sqlStr.append(" THEN (SELECT MAX (fcd.intr_rate) FROM fon_coupon_desc fcd WHERE fcd.isin_oid = isn.objid AND fcd.record_status = 'A' AND doyk.vade_tarihi = fcd.INTR_PAY_DATE) ");
		sqlStr.append(" WHEN (doyk.islem_turu ='K' ) ");
		sqlStr.append(" THEN (SELECT MAX (faiz_orani) FROM dibs_coupons dc WHERE dc.isin_oid = isn.objid AND dc.faiz_odeme_tarihi = doyk.vade_tarihi AND record_status = 'A')");
		sqlStr.append(" WHEN (doyk.islem_turu ='T') ");
		sqlStr.append(" THEN (SELECT MAX (ti.odeme_orani) FROM taksitli_itfa ti WHERE ti.isin_oid = isn.objid AND ti.odeme_tarihi = doyk.vade_tarihi AND record_status = 'A')");
		sqlStr.append(" WHEN (doyk.islem_turu ='A' and sc.sec_class_code = 'DB' )");
		sqlStr.append(" THEN (SELECT MAX (payment_rate)  FROM DIBS_ANUITE_DESC da WHERE da.isin_oid = isn.objid AND da.payment_date = doyk.vade_tarihi AND record_status = 'A') ");
		sqlStr.append(" WHEN (doyk.islem_turu ='E') ");
		sqlStr.append(" THEN (SELECT od.erken_itfa_orani ");
		sqlStr.append(" FROM ost_desc od,dibs_desc dd ");
		sqlStr.append(" WHERE dd.ostdesc_oid = od.objid ");
		sqlStr.append(" AND od.record_status = 'A' AND dd.record_status = 'A' ");
		sqlStr.append(" AND od.isin_oid  = isn.objid ) ");
		sqlStr.append(" WHEN (doyk.islem_turu = 'O' AND sc.sec_class_code = 'VDK') ");
		sqlStr.append(
				" THEN (SELECT MAX (ek_odeme_orani) FROM vdmk_coupon_desc  WHERE isin_oid = isn.objid  AND record_status = 'A' AND op_stat = 'ON' AND op_type = 'A' AND doyk.vade_tarihi = ek_odeme_tarihi)");
		sqlStr.append(" WHEN (doyk.islem_turu = 'O'  AND sc.sec_class_code = 'OST') ");
		sqlStr.append(
				" THEN (SELECT MAX (ek_odeme_orani) FROM dibs_coupons dc  WHERE dc.isin_oid = isn.objid AND dc.ek_odeme_tarihi = doyk.vade_tarihi AND  record_status = 'A')");
		sqlStr.append(" END as faiz_orani, ");
		sqlStr.append("	DECODE(DOYK.ISLEM_TURU,'E',TO_CHAR((SELECT od.ERKEN_ITFA_ODEME_TARIHI ");
		sqlStr.append(" FROM ost_desc od,dibs_desc dd ");
		sqlStr.append(" WHERE dd.ostdesc_oid = od.objid ");
		sqlStr.append(" AND od.record_status = 'A' AND dd.record_status = 'A' ");
		sqlStr.append(" AND od.isin_oid  = isn.objid),'DD/MM/YYYY'), ");
		sqlStr.append(" TO_CHAR (doyk.vade_tarihi, 'DD/MM/YYYY') ) islem_tarihi, ");
		sqlStr.append(" aim.mbr_acc_no musteri, ");
		sqlStr.append(" RD_MBR.MBR_ID REHIN_UYE, ");
		sqlStr.append(" RD_AIM.MBR_ACC_NO REHIN_HESAP_NO, ");
		sqlStr.append(" DECODE(RD_MBR.MBR_ID,NULL,DOB.ISIN_NOMINAL_AMT,RD.PL_AMOUNT) NOMINAL, ");
		sqlStr.append(" DECODE (sc.sec_class_code, ");
		sqlStr.append(" 'DB', (SELECT (DECODE (dt.dovize_endeksli, ");
		sqlStr.append(" '1', ");
		sqlStr.append(" 'TRY', ");
		sqlStr.append(" '0', ");
		sqlStr.append(" curr.curr_code ");
		sqlStr.append(" )) ");
		sqlStr.append(" FROM dibs_desc dd, dibs_types dt ");
		sqlStr.append(" WHERE  ");
		sqlStr.append("  dd.record_status = 'A' ");
		sqlStr.append(" AND dt.record_status = 'A' ");
		sqlStr.append(" AND dd.dibs_turu = dt.objid ");
		sqlStr.append(" AND dd.isin_oid = isn.objid), ");
		sqlStr.append(" DECODE (isn.odeme_turu, 'DE', 'TRY', curr.curr_code)) ");
		sqlStr.append(" para_birimi, ");
		sqlStr.append(" CURR.CURR_CODE doviz_kodu, ");
		sqlStr.append(" DECODE (sc.sec_class_code, ");
		sqlStr.append(" 'DB', (SELECT (DECODE (dt.dovize_endeksli, ");
		sqlStr.append(" '1', ");
		sqlStr.append(" 'Dövize Endeksli', ");
		sqlStr.append(" '0', ");
		sqlStr.append(" DECODE (curr.curr_code, ");
		sqlStr.append(" 'TRY', 'TL Ödemeli', ");
		sqlStr.append(" 'Döviz Ödemeli') ");
		sqlStr.append(" )) ");
		sqlStr.append(" FROM dibs_desc dd, dibs_types dt ");
		sqlStr.append(" WHERE    ");
		sqlStr.append("  dd.record_status = 'A' ");
		sqlStr.append(" AND dt.record_status = 'A' ");
		sqlStr.append(" AND dd.dibs_turu = dt.objid ");
		sqlStr.append(" AND dd.isin_oid = isn.objid), ");
		sqlStr.append(" DECODE(isn.odeme_turu, 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli', 'TL', 'TL Ödemeli', isn.odeme_turu)) ");
		sqlStr.append(" odeme_turu, ");
		sqlStr.append(" st.sec_type_code kiymet_turu, ");
		sqlStr.append(" sc.sec_class_code kiymet_sinifi, ");
		sqlStr.append(" sad.add_def_code ek_tanim ");
		sqlStr.append(" FROM dibs_odeme_bilgileri dob, ");
		sqlStr.append(" dibs_odeme_yapilacak_kiymet doyk, ");
		sqlStr.append(" DIBS_ITFA_REHIN_DETAYLARI RD, ");
		sqlStr.append(" MEMBERS RD_MBR, ");
		sqlStr.append(" ACCS_IN_MBRS RD_AIM, ");
		sqlStr.append(" accs_in_mbrs aim, ");
		sqlStr.append(" isins_mics ismc, ");
		sqlStr.append(" isins isn, ");
		sqlStr.append(" mics mcs, ");
		sqlStr.append(" sub_accounts sac, ");
		sqlStr.append(" members mbr, ");
		sqlStr.append(" member_types mbrt, ");
		sqlStr.append(" member_classes mbrc, ");
		sqlStr.append(" currencies curr, ");
		sqlStr.append(" sec_types st,");
		sqlStr.append(" sec_classes sc, ");
		sqlStr.append(" sec_additional_defs sad ");
		sqlStr.append(" WHERE dob.record_status = 'A' ");
		sqlStr.append(" AND doyk.record_status = 'A' ");
		sqlStr.append(" AND aim.record_status = 'A' ");
		sqlStr.append(" AND ismc.record_status = 'A' ");
		sqlStr.append(" AND isn.record_status = 'A' ");
		sqlStr.append(" AND mcs.record_status = 'A' ");
		sqlStr.append(" AND sac.record_status = 'A' ");
		sqlStr.append(" AND mbrt.record_status = 'A' ");
		sqlStr.append(" AND mbrc.record_status = 'A' ");
		sqlStr.append(" AND curr.record_status = 'A' ");
		sqlStr.append(" AND sad.record_status = 'A' ");
		sqlStr.append(" AND RD.record_status(+) = 'A' ");
		sqlStr.append(" AND rd_mbr.record_status(+) = 'A' ");
		sqlStr.append(" AND rd_aim.record_status(+) = 'A' ");
		sqlStr.append(" AND st.record_status = 'A' ");
		sqlStr.append(" AND sc.record_status = 'A' ");
		sqlStr.append(" AND dob.odeme_yap_kiymet_oid = doyk.objid ");
		sqlStr.append(" AND dob.csd_acc_id_oid = aim.csd_acc_id_oid ");
		sqlStr.append(" AND aim.mbr_id_oid = mbr.objid ");
		sqlStr.append(" AND DOB.OBJID = RD.DIBS_ODEME_BILGILERI_OID (+) ");
		sqlStr.append(" AND RD.SDR_MBR_ID_OID = RD_MBR.OBJID (+) ");
		sqlStr.append(" AND RD.CSD_ACC_ID_OID = RD_AIM.CSD_ACC_ID_OID (+) ");
		sqlStr.append(" AND mbr.mbr_type_code_oid = mbrt.objid ");
		sqlStr.append(" AND mbr.mbr_class_code_oid = mbrc.objid ");
		sqlStr.append(" AND dob.isin_mic_oid = ismc.objid ");
		sqlStr.append(" AND ismc.isin_oid = isn.objid ");
		sqlStr.append(" AND ismc.mic_oid = mcs.objid ");
		sqlStr.append(" AND ismc.curr_code_oid = curr.objid ");
		sqlStr.append(" AND dob.sub_acc_code_oid = sac.objid ");
		sqlStr.append(" AND st.sec_class_code_oid = sc.objid ");
		sqlStr.append(" AND st.sec_type_code = isn.det_class_code ");
		sqlStr.append(" AND dob.sec_add_def_code_oid = sad.objid ");
		sqlStr.append(" AND doyk.islem_turu in ('I', 'K','E','T','A','O') ");

		if (bagIn.existsBagKey("UYE1") && !bagIn.get("UYE1").toString().equals("")) {
			sqlStr.append(" AND MBR.MBR_ID >= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("UYE1").toString());
			index++;
		}
		if (bagIn.existsBagKey("UYE2") && !bagIn.get("UYE2").toString().equals("")) {
			sqlStr.append(" AND MBR.MBR_ID <= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("UYE2").toString());
			index++;
		}

		if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")) {
			sqlStr.append(" AND DOYK.VADE_TARIHI >= TO_DATE(?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH1").toString());
			index++;
		}
		if (bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
			sqlStr.append(" AND DOYK.VADE_TARIHI <= TO_DATE(?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("TARIH2").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISLEM_TURU") && !bagIn.get("ISLEM_TURU").toString().equals("")) {
			sqlStr.append(" AND DOYK.ISLEM_TURU = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISLEM_TURU").toString());
			index++;
		}

		if (bagIn.existsBagKey("ISIN1") && !bagIn.get("ISIN1").toString().equals("")) {
			sqlStr.append(" AND ISN.ISIN >= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN1").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN2") && !bagIn.get("ISIN2").toString().equals("")) {
			sqlStr.append(" AND ISN.ISIN <= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN2").toString());
			index++;
		}

		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			sqlStr.append(" AND MCS.MIC = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}

		if (bagIn.existsBagKey("UYE_TURU") && !bagIn.get("UYE_TURU").toString().equals("") && !bagIn.get("UYE_TURU").toString().equals("H")) {
			sqlStr.append(" AND MBRC.MBR_CLASS_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("UYE_TURU").toString());
			index++;
		}

		if (bagIn.existsBagKey("UYE_TIPI") && !bagIn.get("UYE_TIPI").toString().equals("") && !bagIn.get("UYE_TIPI").toString().equals("H")) {
			sqlStr.append(" AND MBRT.MBR_TYPE_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("UYE_TIPI").toString());
			index++;
		}

		if (bagIn.existsBagKey("HESAP1") && !bagIn.get("HESAP1").toString().equals("")) {
			sqlStr.append(" AND AIM.MBR_ACC_NO >= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("HESAP1").toString());
			index++;
		}
		if (bagIn.existsBagKey("HESAP2") && !bagIn.get("HESAP2").toString().equals("")) {
			sqlStr.append(" AND AIM.MBR_ACC_NO <= ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("HESAP2").toString());
			index++;
		}

		if (bagIn.existsBagKey("ALT_HESAP") && !bagIn.get("ALT_HESAP").toString().equals("")) {
			sqlStr.append(" AND SAC.SUB_ACC_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ALT_HESAP").toString());
			index++;
		}

		if (bagIn.existsBagKey("KIYMET_SINIFI") && !bagIn.get("KIYMET_SINIFI").toString().equals("")) {
			sqlStr.append(" AND SC.SEC_CLASS_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_SINIFI").toString());
			index++;
		}

		if (bagIn.existsBagKey("KIYMET_TURU") && !bagIn.get("KIYMET_TURU").toString().equals("")) {
			sqlStr.append(" AND st.sec_type_code = ? ");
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
			sqlStr.append(sb.toString());
		}

		sqlStr.append(" ) a ");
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
			sqlStr.append(sb.toString());
		}

		sqlStr.append(" GROUP BY UYE, MIC, ISIN, MUSTERI ,ALT_HESAP,ISLEM_TURU,ISLEM_TARIHI,PARA_BIRIMI,FAIZ_ORANI , REHIN_UYE, REHIN_HESAP_NO, kiymet_sinifi, DOVIZ_KODU, ODEME_TURU, KIYMET_TURU, EK_TANIM  ");

		sqlStr.append(" ORDER BY UYE ");

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}

}