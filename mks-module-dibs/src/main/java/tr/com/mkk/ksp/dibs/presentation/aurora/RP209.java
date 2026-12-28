package tr.com.mkk.ksp.dibs.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * Java class to produce the report SQL for RP209 report.
 * 
 * @author yyilmaz
 * @see https://jira.mkk.com.tr/browse/PRT-17083
 * @category Rapor;Dibs,OST ve VDK ve tüm kıymet türlerine ait detaylı bilgi
 *           raporlar.
 */

public class RP209 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		StringBuilder sqlStr = new StringBuilder();
		SP sqlSp = new SP();
		int index = 0;
		String kiymetSinifi = bagIn.get("KIYMET_SINIFI").toString();
		if (StringUtils.isNotBlank(kiymetSinifi) && kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {

			sqlStr.append("SELECT /*RP209 FOR VDK*/ mcs.mic mic,isn.isin isin,isn2.isin strip_isin,  ");
			sqlStr.append("sc.sec_class_desc kiymet_sinifi,st.SEC_TYPE_CODE||' - '||st.sec_type_desc KIYMET_TURU, ");
			sqlStr.append("DECODE (vd.kiymet_nevi,'TUM', 'TÜM KIYMET','ANP', 'ANAPARA','KPN', 'KUPON') kiymet_nevi,'' DIBS_TURU, ");
			sqlStr.append("TO_CHAR (isn.exp_date, 'dd/mm/yyyy') ihrac_tarihi,   ");
			sqlStr.append("decode(isn.sale_place, 'YI', 'Yurtiçi', 'YD', ' Yurtdışı') SATIS_YERI,   ");
			sqlStr.append(
					"DECODE (isn.PRIV_PLACEMENT_FLAG, 'E','Tahsisli Satış','H','Halka arz','N','Nitelikli Yatırımcılara Satış','Y','Yurt Dışı Satış','K','Kitle Fonlaması') satis_sekli, ");
			sqlStr.append("m.mbr_id ihracci_uye, ");
			sqlStr.append("isn.ISIN_DESC KIYMET_ADI, ");
			sqlStr.append("TO_CHAR (isn.vadesi, 'dd/mm/yyyy') vade, ");
			sqlStr.append("TO_CHAR (isn.VADE_BASLANGIC_TARIHI, 'dd/mm/yyyy') VADE_BASLANGIC_TARIHI, ");
			sqlStr.append("DECODE (isn.odeme_turu, 'TL', 'TL Ödemeli', 'DO', 'Döviz Ödemeli', 'DE', 'Dövize Endeksli') odeme_turu, ");
			sqlStr.append(
					"vd.faiz_orani itfa_pirim_orani, decode(vd.faiz_orani_turu, 'S', 'Sabit Faiz/Getiri', 'D', 'Değişken Faiz Getiri', 'I','İskontolu') faiz_getiri_orani_turu, vd.faiz_dagitim_orani faiz_dagitim_orani,  ");
			sqlStr.append(
					"isn.kupon_sayisi kupon_sayisi,TO_CHAR(vd.erken_itfa_odeme_tarihi,'dd/mm/yyyy') erken_itfa_odeme_tarihi, curr.curr_code doviz_kodu, vd.KAYNAK_KURULUS KAYNAK_KURULUS, VD.KURUCU_KURULUS KURUCU_KURULUS, VD.YETKILI_KURULUS YETKILI_KURULUS, ");
			sqlStr.append("decode(isn.kaydi_ihrac, 'Y', 'Evet', 'N', 'Hayır') KAYDI_IHRAC, vd.FON_UNVANI FON_UNVANI, ");
			sqlStr.append("vd.COLL_MANAGER TEMINAT_YONETICISI, vd.COLL_RATE TEMINAT_ORANI, vd.COLL_ASET_TYPE TEMINATA_KONU_VARLIK_BILGISI, vd.FLOAT_RATE_REF DEGISKEN_FAIZ_REFERANSI, vd.IS_COLL_ASET_TYPE_VALUE TEMINATA_KONU_VR_DEGERLEME_YAPILDIMI,  ");
			sqlStr.append("vd.FON_KULLANICISI FON_KULLANICISI                    ");
			sqlStr.append("FROM isins isn,isins isn2,mics mcs,isins_mics ismc,sec_types st,sec_classes sc,vdmk_desc vd,members m, currencies curr ");
			if (bagIn.existsBagKey("PORTAL_TRANSACTION_ID")) {
				sqlStr.append(" ,mbr_issue_class mi ");
			}
			sqlStr.append("WHERE isn.record_status = 'A' AND mcs.record_status = 'A' AND ismc.record_status = 'A' AND st.record_status = 'A' ");
			sqlStr.append("AND sc.record_status = 'A' AND vd.record_status = 'A' AND m.record_status = 'A' AND curr.record_status = 'A' ");
			sqlStr.append(
					"AND vd.isin_oid = isn.objid AND ismc.isin_oid = isn.objid AND ismc.mic_oid = mcs.objid and ismc.CURR_CODE_OID = curr.objid ");
			sqlStr.append(
					"AND isn.det_class_code = st.sec_type_code AND isn2.objid(+) = vd.strip_ust_isin_oid AND sc.objid = st.sec_class_code_oid AND m.objid = isn.mbr_id_oid ");
			sqlStr.append("AND vd.op_type='A' ");

			if (bagIn.existsBagKey("IHRACCI_UYE") && !bagIn.get("IHRACCI_UYE").toString().equals("")) {
				sqlStr.append(" AND M.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_UYE").toString());
				index++;
			}

			if (bagIn.existsBagKey("DIBS_TURU") && !bagIn.get("DIBS_TURU").toString().equals("")) {
				sqlStr.append(" AND VD.IHRAC_TURU = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("DIBS_TURU").toString());
				index++;
			}

			if (bagIn.existsBagKey("KIYMET_NEVI") && !bagIn.get("KIYMET_NEVI").toString().equals("")) {
				sqlStr.append(" AND VD.KIYMET_NEVI = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_NEVI").toString());
				index++;
			}

			if (bagIn.existsBagKey("IHRAC_TARIHI") && !bagIn.get("IHRAC_TARIHI").toString().equals("")) {
				sqlStr.append(" AND trunc(isn.exp_date) = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRAC_TARIHI").toString());
				index++;
			}

			if (bagIn.existsBagKey("SATIS_SEKLI") && !bagIn.get("SATIS_SEKLI").toString().equals("")) {
				sqlStr.append(" AND isn.PRIV_PLACEMENT_FLAG = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_SEKLI").toString().toUpperCase());
				index++;
			}
			if (bagIn.existsBagKey("SATIS_YERI") && !bagIn.get("SATIS_YERI").toString().equals("")) {
				sqlStr.append(" AND isn.sale_place = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_YERI").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
				sqlStr.append(" AND UPPER( ISN.ISIN ) = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
				sqlStr.append(" AND UPPER( MCS.MIC) =  ?  ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("VADESI") && !bagIn.get("VADESI").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI >=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI").toString());
				index++;
			}
			if (bagIn.existsBagKey("VADESI2") && !bagIn.get("VADESI2").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI <=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI2").toString());
				index++;
			}
			if (bagIn.existsBagKey("KIYMET_SINIFI") && !bagIn.get("KIYMET_SINIFI").toString().equals("")) {
				sqlStr.append(" AND SC.SEC_CLASS_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_SINIFI").toString());
				index++;
			}

			if (bagIn.existsBagKey("KIYMET_TURU") && !bagIn.get("KIYMET_TURU").toString().equals("")) {
				sqlStr.append(" AND ST.SEC_TYPE_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_TURU").toString());
				index++;
			}

			if (bagIn.existsBagKey("ODEME_TURU") && !bagIn.get("ODEME_TURU").toString().equals("")) {
				if (bagIn.get("ODEME_TURU").toString().equals("TL") || bagIn.get("ODEME_TURU").toString().equals("DO")
						|| bagIn.get("ODEME_TURU").toString().equals("DE")) {
					sqlStr.append(" AND ISN.ODEME_TURU = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("ODEME_TURU").toString());
					index++;
				}
				else if (bagIn.get("ODEME_TURU").toString().equals("TLDO"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'DE' ");
				else if (bagIn.get("ODEME_TURU").toString().equals("TLDE"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'DO' ");
				else if (bagIn.get("ODEME_TURU").toString().equals("DODE"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'TL' ");
			}

			if (bagIn.existsBagKey("PORTAL_TRANSACTION_ID")) {
				sqlStr.append(" AND ISN.MBR_ID_OID      = MI.MBR_ID_OID ");
				sqlStr.append(" AND MI.TEST           = 'N' ");
			}
		}

		else if (StringUtils.isNotBlank(kiymetSinifi) && kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {

			sqlStr.append("SELECT /*RP209 FOR OST*/ mcs.mic mic,isn.isin isin,isn2.isin strip_isin,  ");
			sqlStr.append("sc.sec_class_desc kiymet_sinifi, st.SEC_TYPE_CODE||' - '||st.sec_type_desc KIYMET_TURU, ");
			sqlStr.append("DECODE (od.kiymet_nevi,'TUM', 'TÜM KIYMET','ANP', 'ANAPARA','KPN', 'KUPON') kiymet_nevi,'' DIBS_TURU, ");
			sqlStr.append("TO_CHAR (isn.exp_date, 'dd/mm/yyyy') ihrac_tarihi,   ");
			sqlStr.append("decode(isn.sale_place, 'YI', 'Yurtiçi', 'YD', ' Yurtdışı') SATIS_YERI,   ");
			sqlStr.append(
					"DECODE (isn.PRIV_PLACEMENT_FLAG, 'E','Tahsisli Satış','H','Halka arz','N','Nitelikli Yatırımcılara Satış','Y','Yurt Dışı Satış','K','Kitle Fonlaması') satis_sekli, ");
			sqlStr.append("m.mbr_id ihracci_uye, ");
			sqlStr.append("isn.ISIN_DESC KIYMET_ADI, ");
			sqlStr.append("isn.capital toplam_ihrac_nominali, ");
			sqlStr.append("TO_CHAR (isn.vadesi, 'dd/mm/yyyy') vade, ");
			sqlStr.append("TO_CHAR (isn.VADE_BASLANGIC_TARIHI, 'dd/mm/yyyy') VADE_BASLANGIC_TARIHI, ");
			sqlStr.append("DECODE (isn.odeme_turu, 'TL', 'TL Ödemeli', 'DO', 'Döviz Ödemeli', 'DE', 'Dövize Endeksli') odeme_turu, ");
			sqlStr.append(
					"od.faiz_orani itfa_pirim_orani, decode(od.faiz_orani_turu, 'S', 'Sabit Faiz/Getiri', 'D', 'Değişken Faiz Getiri', 'I','İskontolu') faiz_getiri_orani_turu, od.faiz_dagitim_orani faiz_dagitim_orani, ");
			sqlStr.append(
					"isn.kupon_sayisi kupon_sayisi,TO_CHAR(od.erken_itfa_odeme_tarihi,'dd/mm/yyyy') erken_itfa_odeme_tarihi, curr.curr_code doviz_kodu , '' KAYNAK_KURULUS, '' KURUCU_KURULUS, '' YETKILI_KURULUS,  ");
			sqlStr.append("decode(isn.kaydi_ihrac, 'Y', 'Evet', 'N', 'Hayır') KAYDI_IHRAC, '' FON_UNVANI, ");
			sqlStr.append("od.COLL_MANAGER TEMINAT_YONETICISI, od.COLL_RATE TEMINAT_ORANI, od.COLL_ASET_TYPE TEMINATA_KONU_VARLIK_BILGISI, od.FLOAT_RATE_REF DEGISKEN_FAIZ_REFERANSI, od.IS_COLL_ASET_TYPE_VALUE TEMINATA_KONU_VR_DEGERLEME_YAPILDIMI,  ");
			sqlStr.append("'' FON_KULLANICISI            ");
			sqlStr.append("FROM isins isn,isins isn2, mics mcs,isins_mics ismc,sec_types st,sec_classes sc,OST_DESC od,dibs_desc dd,dibs_types dt,members m, currencies curr ");
			sqlStr.append("WHERE isn.record_status = 'A' AND mcs.record_status = 'A' AND ismc.record_status = 'A' AND st.record_status = 'A' ");
			sqlStr.append("AND sc.record_status = 'A'  AND m.record_status = 'A' AND curr.record_status = 'A' ");
			sqlStr.append("AND dt.record_status(+) = 'A' AND dd.record_status = 'A'  and OD.RECORD_STATUS='A' ");
			sqlStr.append("AND dd.dibs_turu = dt.objid(+) AND dd.isin_oid = isn.objid AND ismc.isin_oid = isn.objid AND ismc.mic_oid = mcs.objid ");
			sqlStr.append("AND isn.det_class_code = st.sec_type_code AND isn2.objid(+) = dd.strip_isin_oid and SC.OBJID=ST.SEC_CLASS_CODE_OID ");
			sqlStr.append("and DD.OSTDESC_OID=OD.OBJID AND isn.MBR_ID_OID=M.OBJID and ismc.CURR_CODE_OID = curr.objid ");

			if (bagIn.existsBagKey("IHRACCI_UYE") && !bagIn.get("IHRACCI_UYE").toString().equals("")) {
				sqlStr.append(" AND M.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_UYE").toString());
				index++;
			}

			if (bagIn.existsBagKey("DIBS_TURU") && !bagIn.get("DIBS_TURU").toString().equals("")) {
				sqlStr.append(" AND OD.IHRAC_TURU = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("DIBS_TURU").toString());
				index++;
			}

			if (bagIn.existsBagKey("KIYMET_NEVI") && !bagIn.get("KIYMET_NEVI").toString().equals("")) {
				sqlStr.append(" AND OD.KIYMET_NEVI = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_NEVI").toString());
				index++;
			}

			if (bagIn.existsBagKey("IHRAC_TARIHI") && !bagIn.get("IHRAC_TARIHI").toString().equals("")) {
				sqlStr.append(" AND trunc(isn.exp_date) = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRAC_TARIHI").toString());
				index++;
			}

			if (bagIn.existsBagKey("SATIS_SEKLI") && !bagIn.get("SATIS_SEKLI").toString().equals("")) {
				sqlStr.append(" AND isn.PRIV_PLACEMENT_FLAG = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_SEKLI").toString().toUpperCase());
				index++;
			}
			if (bagIn.existsBagKey("SATIS_YERI") && !bagIn.get("SATIS_YERI").toString().equals("")) {
				sqlStr.append(" AND isn.sale_place = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_YERI").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
				sqlStr.append(" AND UPPER( ISN.ISIN ) = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
				sqlStr.append(" AND UPPER( MCS.MIC ) = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("VADESI") && !bagIn.get("VADESI").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI >=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI").toString());
				index++;
			}
			if (bagIn.existsBagKey("VADESI2") && !bagIn.get("VADESI2").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI <=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI2").toString());
				index++;
			}
			if (bagIn.existsBagKey("KIYMET_SINIFI") && !bagIn.get("KIYMET_SINIFI").toString().equals("")) {
				sqlStr.append(" AND SC.SEC_CLASS_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_SINIFI").toString());
				index++;
			}

			if (bagIn.existsBagKey("KIYMET_TURU") && !bagIn.get("KIYMET_TURU").toString().equals("")) {
				sqlStr.append(" AND ST.SEC_TYPE_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_TURU").toString());
				index++;
			}

			if (bagIn.existsBagKey("ODEME_TURU") && !bagIn.get("ODEME_TURU").toString().equals("")) {
				if (bagIn.get("ODEME_TURU").toString().equals("TL") || bagIn.get("ODEME_TURU").toString().equals("DO")
						|| bagIn.get("ODEME_TURU").toString().equals("DE")) {
					sqlStr.append(" AND ISN.ODEME_TURU = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("ODEME_TURU").toString());
					index++;
				}
				else if (bagIn.get("ODEME_TURU").toString().equals("TLDO"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'DE' ");
				else if (bagIn.get("ODEME_TURU").toString().equals("TLDE"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'DO' ");
				else if (bagIn.get("ODEME_TURU").toString().equals("DODE"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'TL' ");
			}

		}

		else if (StringUtils.isNotBlank(kiymetSinifi) && !kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) && !kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {

			sqlStr.append("SELECT /*RP209 DIBS*/ mcs.mic mic,ISN.ISIN ISIN, ISN2.ISIN STRIP_ISIN, ");
			sqlStr.append("SC.sec_class_desc kiymet_sinifi, ");
			sqlStr.append("	st.SEC_TYPE_CODE||' - '||ST.SEC_TYPE_DESC KIYMET_TURU, ");
			sqlStr.append(" DECODE (dd.kiymet_nevi,'TUM', 'TÜM KIYMET','ANP', 'ANAPARA', 'KPN', 'KUPON') kiymet_nevi, ");
			sqlStr.append(" DT.DIBS_TYPE_DESC DIBS_TURU, ");
			sqlStr.append(" TO_CHAR(isn.exp_date,'dd/mm/yyyy') IHRAC_TARIHI, ");
			sqlStr.append("decode(isn.sale_place, 'YI', 'Yurtiçi', 'YD', ' Yurtdışı') SATIS_YERI,   ");
			sqlStr.append(
					" DECODE (isn.PRIV_PLACEMENT_FLAG, 'E','Tahsisli Satış','H','Halka arz','N','Nitelikli Yatırımcılara Satış','Y','Yurt Dışı Satış','K','Kitle Fonlaması') satis_sekli, ");
			sqlStr.append(" M.MBR_ID ihracci_uye, ");
			sqlStr.append(" DD.KIYMET_ADI KIYMET_ADI, ");
			sqlStr.append(" NULL toplam_ihrac_nominali, ");
			sqlStr.append(" TO_CHAR (isn.vadesi, 'dd/mm/yyyy') vade, ");
			sqlStr.append("TO_CHAR (isn.VADE_BASLANGIC_TARIHI, 'dd/mm/yyyy') VADE_BASLANGIC_TARIHI, ");
			sqlStr.append(" '' odeme_turu, ");
			sqlStr.append(" DD.FAIZ_ORANI itfa_pirim_orani, decode(DD.FAIZ_ORANI_TURU, 'S', 'Sabit Faiz/Getiri', 'D', 'Değişken Faiz Getiri', 'I','İskontolu') faiz_getiri_orani_turu, '' faiz_dagitim_orani, ");
			sqlStr.append(" ISN.KUPON_SAYISI KUPON_SAYISI, ");
			sqlStr.append(" '' erken_itfa_odeme_tarihi, curr.curr_code doviz_kodu , '' KAYNAK_KURULUS, '' KURUCU_KURULUS, '' YETKILI_KURULUS,  ");
			sqlStr.append("decode(isn.kaydi_ihrac, 'Y', 'Evet', 'N', 'Hayır') KAYDI_IHRAC, '' FON_UNVANI, ");
			sqlStr.append(" DD.COLL_MANAGER TEMINAT_YONETICISI, DD.COLL_RATE TEMINAT_ORANI, DD.COLL_ASET_TYPE TEMINATA_KONU_VARLIK_BILGISI, DD.FLOAT_RATE_REF DEGISKEN_FAIZ_REFERANSI, DD.IS_COLL_ASET_TYPE_VALUE TEMINATA_KONU_VR_DEGERLEME_YAPILDIMI,  ");
			sqlStr.append(" '' FON_KULLANICISI        ");
			sqlStr.append(" FROM  DIBS_DESC DD, ISINS ISN, ISINS ISN2, MICS MCS, ISINS_MICS ISMC, SEC_TYPES ST, DIBS_TYPES DT,SEC_CLASSES sc,MEMBERS m, CURRENCIES curr ");
			sqlStr.append(" WHERE DD.RECORD_STATUS = 'A' ");
			sqlStr.append(" AND ISN.RECORD_STATUS = 'A' ");
			sqlStr.append(" AND MCS.RECORD_STATUS = 'A' ");
			sqlStr.append(" AND ISMC.RECORD_STATUS = 'A' ");
			sqlStr.append(" AND ST.RECORD_STATUS = 'A' ");
			sqlStr.append(" AND DT.RECORD_STATUS(+) = 'A' ");
			sqlStr.append(" AND SC.RECORD_STATUS='A' ");
			sqlStr.append(" AND M.RECORD_STATUS='A' ");
			sqlStr.append(" AND curr.RECORD_STATUS='A' ");
			sqlStr.append(" AND DD.DIBS_TURU = DT.OBJID(+) ");
			sqlStr.append(" AND DD.ISIN_OID = ISN.OBJID ");
			sqlStr.append(" AND ISMC.ISIN_OID = ISN.OBJID ");
			sqlStr.append(" AND ISMC.curr_code_oid = curr.OBJID ");
			sqlStr.append(" AND ISMC.MIC_OID = MCS.OBJID ");
			sqlStr.append(" AND ISN.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
			sqlStr.append(" AND ISN2.OBJID(+) = DD.STRIP_ISIN_OID ");
			sqlStr.append(" AND SC.OBJID=ST.SEC_CLASS_CODE_OID ");
			sqlStr.append(" AND M.OBJID=ISN.MBR_ID_OID ");

			if (bagIn.existsBagKey("IHRACCI_UYE") && !bagIn.get("IHRACCI_UYE").toString().equals("")) {
				sqlStr.append(" AND M.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_UYE").toString());
				index++;
			}

			if (bagIn.existsBagKey("DIBS_TURU") && !bagIn.get("DIBS_TURU").toString().equals("")) {
				sqlStr.append(" AND DD.IHRAC_TURU = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("DIBS_TURU").toString());
				index++;
			}

			if (bagIn.existsBagKey("KIYMET_NEVI") && !bagIn.get("KIYMET_NEVI").toString().equals("")) {
				sqlStr.append(" AND DD.KIYMET_NEVI = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_NEVI").toString());
				index++;
			}

			if (bagIn.existsBagKey("IHRAC_TARIHI") && !bagIn.get("IHRAC_TARIHI").toString().equals("")) {
				sqlStr.append(" AND trunc(isn.exp_date) = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRAC_TARIHI").toString());
				index++;
			}

			if (bagIn.existsBagKey("SATIS_SEKLI") && !bagIn.get("SATIS_SEKLI").toString().equals("")) {
				sqlStr.append(" AND isn.PRIV_PLACEMENT_FLAG = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_SEKLI").toString().toUpperCase());
				index++;
			}
			if (bagIn.existsBagKey("SATIS_YERI") && !bagIn.get("SATIS_YERI").toString().equals("")) {
				sqlStr.append(" AND isn.sale_place = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_YERI").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
				sqlStr.append(" AND UPPER(ISN.ISIN) = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
				sqlStr.append(" AND UPPER(MCS.MIC) = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("VADESI") && !bagIn.get("VADESI").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI >=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI").toString());
				index++;
			}
			if (bagIn.existsBagKey("VADESI2") && !bagIn.get("VADESI2").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI <=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI2").toString());
				index++;
			}
			if (bagIn.existsBagKey("KIYMET_SINIFI") && !bagIn.get("KIYMET_SINIFI").toString().equals("")) {
				sqlStr.append(" AND SC.SEC_CLASS_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_SINIFI").toString());
				index++;
			}
			if (bagIn.existsBagKey("KIYMET_TURU") && !bagIn.get("KIYMET_TURU").toString().equals("")) {
				sqlStr.append(" AND ST.SEC_TYPE_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_TURU").toString());
				index++;
			}

		}

		else {// kiymet sinifi bossa
			sqlStr.append("SELECT /*RP209 FULL*/ mcs.mic mic,ISN.ISIN ISIN, ISN2.ISIN STRIP_ISIN, ");
			sqlStr.append("SC.sec_class_desc kiymet_sinifi, ");
			sqlStr.append("	st.SEC_TYPE_CODE||' - '||ST.SEC_TYPE_DESC KIYMET_TURU, ");
			sqlStr.append(" DECODE (dd.kiymet_nevi,'TUM', 'TÜM KIYMET','ANP', 'ANAPARA', 'KPN', 'KUPON') kiymet_nevi, ");
			sqlStr.append(" DT.DIBS_TYPE_DESC DIBS_TURU, ");
			sqlStr.append(" TO_CHAR(isn.exp_date,'dd/mm/yyyy') IHRAC_TARIHI, ");
			sqlStr.append("decode(isn.sale_place, 'YI', 'Yurtiçi', 'YD', ' Yurtdışı') SATIS_YERI,   ");
			sqlStr.append(" DECODE (isn.PRIV_PLACEMENT_FLAG, 'E','Tahsisli Satış','H','Halka arz','N','Nitelikli Yatırımcılara Satış','Y','Yurt Dışı Satış','K','Kitle Fonlaması') satis_sekli, ");
			sqlStr.append(" M.MBR_ID ihracci_uye, ");
			sqlStr.append(" DD.KIYMET_ADI KIYMET_ADI, ");
			sqlStr.append(" NULL toplam_ihrac_nominali, ");
			sqlStr.append(" TO_CHAR (isn.vadesi, 'dd/mm/yyyy') vade, ");
			sqlStr.append(" TO_CHAR (isn.VADE_BASLANGIC_TARIHI, 'dd/mm/yyyy') VADE_BASLANGIC_TARIHI, ");
			sqlStr.append(" '' odeme_turu, ");
			sqlStr.append(" DD.FAIZ_ORANI itfa_pirim_orani, DECODE(DD.FAIZ_ORANI_TURU, 'S', 'Sabit Faiz/Getiri', 'D', 'Değişken Faiz Getiri', 'I','İskontolu') faiz_getiri_orani_turu, '' faiz_dagitim_orani, ");
			sqlStr.append(" ISN.KUPON_SAYISI KUPON_SAYISI, ");
			sqlStr.append(" '' erken_itfa_odeme_tarihi, curr.curr_code doviz_kodu, '' KAYNAK_KURULUS, '' KURUCU_KURULUS, '' YETKILI_KURULUS,   ");
			sqlStr.append("decode(isn.kaydi_ihrac, 'Y', 'Evet', 'N', 'Hayır') KAYDI_IHRAC, '' FON_UNVANI, ");
			sqlStr.append(" DD.COLL_MANAGER TEMINAT_YONETICISI, DD.COLL_RATE TEMINAT_ORANI, DD.COLL_ASET_TYPE TEMINATA_KONU_VARLIK_BILGISI, DD.FLOAT_RATE_REF DEGISKEN_FAIZ_REFERANSI, DD.IS_COLL_ASET_TYPE_VALUE TEMINATA_KONU_VR_DEGERLEME_YAPILDIMI, ");
			sqlStr.append(" '' FON_KULLANICISI        ");
			sqlStr.append(" FROM DIBS_DESC DD, ISINS ISN, ISINS ISN2, MICS MCS, ISINS_MICS ISMC, SEC_TYPES ST, DIBS_TYPES DT,SEC_CLASSES sc,MEMBERS m, currencies curr ");
			sqlStr.append(" WHERE DD.RECORD_STATUS = 'A' ");
			sqlStr.append(" AND ISN.RECORD_STATUS = 'A' ");
			sqlStr.append(" AND MCS.RECORD_STATUS = 'A' ");
			sqlStr.append(" AND ISMC.RECORD_STATUS = 'A' ");
			sqlStr.append(" AND ST.RECORD_STATUS = 'A' ");
			sqlStr.append(" AND DT.RECORD_STATUS(+) = 'A' ");
			sqlStr.append(" AND SC.RECORD_STATUS='A' ");
			sqlStr.append(" AND M.RECORD_STATUS='A' ");
			sqlStr.append(" AND curr.RECORD_STATUS='A' ");
			sqlStr.append(" AND DD.DIBS_TURU = DT.OBJID(+) ");
			sqlStr.append(" AND ismc.curr_code_oid = curr.OBJID ");
			sqlStr.append(" AND DD.ISIN_OID = ISN.OBJID ");
			sqlStr.append(" AND ISMC.ISIN_OID = ISN.OBJID ");
			sqlStr.append(" AND ISMC.MIC_OID = MCS.OBJID ");
			sqlStr.append(" AND ISN.DET_CLASS_CODE = ST.SEC_TYPE_CODE ");
			sqlStr.append(" AND ISN2.OBJID(+) = DD.STRIP_ISIN_OID ");
			sqlStr.append(" AND SC.OBJID=ST.SEC_CLASS_CODE_OID ");
			sqlStr.append(" AND M.OBJID=ISN.MBR_ID_OID ");
			sqlStr.append(" AND sc.sec_class_code!='OST' ");

			if (bagIn.existsBagKey("IHRACCI_UYE") && !bagIn.get("IHRACCI_UYE").toString().equals("")) {
				sqlStr.append(" AND M.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_UYE").toString());
				index++;
			}

			if (bagIn.existsBagKey("DIBS_TURU") && !bagIn.get("DIBS_TURU").toString().equals("")) {
				sqlStr.append(" AND DD.IHRAC_TURU = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("DIBS_TURU").toString());
				index++;
			}

			if (bagIn.existsBagKey("KIYMET_NEVI") && !bagIn.get("KIYMET_NEVI").toString().equals("")) {
				sqlStr.append(" AND DD.KIYMET_NEVI = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_NEVI").toString());
				index++;
			}

			if (bagIn.existsBagKey("IHRAC_TARIHI") && !bagIn.get("IHRAC_TARIHI").toString().equals("")) {
				sqlStr.append(" AND trunc(isn.exp_date) = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRAC_TARIHI").toString());
				index++;
			}

			if (bagIn.existsBagKey("SATIS_SEKLI") && !bagIn.get("SATIS_SEKLI").toString().equals("")) {
				sqlStr.append(" AND isn.PRIV_PLACEMENT_FLAG = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_SEKLI").toString().toUpperCase());
				index++;
			}
			if (bagIn.existsBagKey("SATIS_YERI") && !bagIn.get("SATIS_YERI").toString().equals("")) {
				sqlStr.append(" AND isn.sale_place = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_YERI").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
				sqlStr.append(" AND UPPER(ISN.ISIN) = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
				sqlStr.append(" AND UPPER(MCS.MIC) = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("VADESI") && !bagIn.get("VADESI").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI >=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI").toString());
				index++;
			}
			if (bagIn.existsBagKey("VADESI2") && !bagIn.get("VADESI2").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI <=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI2").toString());
				index++;
			}
			if (bagIn.existsBagKey("KIYMET_SINIFI") && !bagIn.get("KIYMET_SINIFI").toString().equals("")) {
				sqlStr.append(" AND SC.SEC_CLASS_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_SINIFI").toString());
				index++;
			}
			if (bagIn.existsBagKey("KIYMET_TURU") && !bagIn.get("KIYMET_TURU").toString().equals("")) {
				sqlStr.append(" AND ST.SEC_TYPE_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_TURU").toString());
				index++;
			}

			sqlStr.append("UNION ALL ");

			sqlStr.append("SELECT /*RP209 FOR OST*/ mcs.mic mic,isn.isin isin,isn2.isin strip_isin,  ");
			sqlStr.append("sc.sec_class_desc kiymet_sinifi,st.SEC_TYPE_CODE||' - '||st.sec_type_desc KIYMET_TURU, ");
			sqlStr.append("DECODE (od.kiymet_nevi,'TUM', 'TÜM KIYMET','ANP', 'ANAPARA','KPN', 'KUPON') kiymet_nevi,'' DIBS_TURU, ");
			sqlStr.append("TO_CHAR (isn.exp_date, 'dd/mm/yyyy') ihrac_tarihi, ");
			sqlStr.append("decode(isn.sale_place, 'YI', 'Yurtiçi', 'YD', ' Yurtdışı') SATIS_YERI,   ");
			sqlStr.append(
					"DECODE (isn.PRIV_PLACEMENT_FLAG, 'E','Tahsisli Satış','H','Halka arz','N','Nitelikli Yatırımcılara Satış','Y','Yurt Dışı Satış','K','Kitle Fonlaması') satis_sekli, ");
			sqlStr.append("m.mbr_id ihracci_uye, ");
			sqlStr.append("isn.ISIN_DESC KIYMET_ADI, ");
			sqlStr.append("isn.capital toplam_ihrac_nominali, ");
			sqlStr.append("TO_CHAR (isn.vadesi, 'dd/mm/yyyy') vade, ");
			sqlStr.append("TO_CHAR (isn.VADE_BASLANGIC_TARIHI, 'dd/mm/yyyy') VADE_BASLANGIC_TARIHI, ");
			sqlStr.append("DECODE (isn.odeme_turu, 'TL', 'TL Ödemeli', 'DO', 'Döviz Ödemeli', 'DE', 'Dövize Endeksli') odeme_turu, ");
			sqlStr.append(
					"od.faiz_orani itfa_pirim_orani, DECODE(od.faiz_orani_turu, 'S', 'Sabit Faiz/Getiri', 'D', 'Değişken Faiz Getiri', 'I','İskontolu') faiz_getiri_orani_turu, od.faiz_dagitim_orani faiz_dagitim_orani, ");
			sqlStr.append(
					"isn.kupon_sayisi kupon_sayisi,TO_CHAR(od.erken_itfa_odeme_tarihi,'dd/mm/yyyy') erken_itfa_odeme_tarihi, curr.curr_code doviz_kodu, '' KAYNAK_KURULUS,'' KURUCU_KURULUS, '' YETKILI_KURULUS,   ");
			sqlStr.append("decode(isn.kaydi_ihrac, 'Y', 'Evet', 'N', 'Hayır') KAYDI_IHRAC, '' FON_UNVANI, ");
			sqlStr.append(" od.COLL_MANAGER TEMINAT_YONETICISI, od.COLL_RATE TEMINAT_ORANI, od.COLL_ASET_TYPE TEMINATA_KONU_VARLIK_BILGISI, od.FLOAT_RATE_REF DEGISKEN_FAIZ_REFERANSI, od.IS_COLL_ASET_TYPE_VALUE TEMINATA_KONU_VR_DEGERLEME_YAPILDIMI,  ");
			sqlStr.append(" '' FON_KULLANICISI     ");
			sqlStr.append("FROM  isins isn,isins isn2,mics mcs,isins_mics ismc,sec_types st,sec_classes sc,OST_DESC od,dibs_desc dd,dibs_types dt,members m, currencies curr ");
			sqlStr.append("WHERE isn.record_status = 'A' AND mcs.record_status = 'A' AND ismc.record_status = 'A' AND st.record_status = 'A' ");
			sqlStr.append("AND sc.record_status = 'A' AND m.record_status = 'A' AND curr.record_status = 'A' ");
			sqlStr.append("AND dt.record_status(+) = 'A' AND dd.record_status = 'A'  and OD.RECORD_STATUS='A' ");
			sqlStr.append("AND dd.dibs_turu = dt.objid(+) AND dd.isin_oid = isn.objid AND ismc.isin_oid = isn.objid AND ismc.mic_oid = mcs.objid ");
			sqlStr.append("AND isn.det_class_code = st.sec_type_code AND isn2.objid(+) = dd.strip_isin_oid and SC.OBJID=ST.SEC_CLASS_CODE_OID ");
			sqlStr.append("and DD.OSTDESC_OID=OD.OBJID AND isn.MBR_ID_OID=M.OBJID  AND ismc.CURR_CODE_OID = curr.objid ");

			if (bagIn.existsBagKey("IHRACCI_UYE") && !bagIn.get("IHRACCI_UYE").toString().equals("")) {
				sqlStr.append(" AND M.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_UYE").toString());
				index++;
			}

			if (bagIn.existsBagKey("DIBS_TURU") && !bagIn.get("DIBS_TURU").toString().equals("")) {
				sqlStr.append(" AND OD.IHRAC_TURU = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("DIBS_TURU").toString());
				index++;
			}

			if (bagIn.existsBagKey("KIYMET_NEVI") && !bagIn.get("KIYMET_NEVI").toString().equals("")) {
				sqlStr.append(" AND OD.KIYMET_NEVI = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_NEVI").toString());
				index++;
			}

			if (bagIn.existsBagKey("IHRAC_TARIHI") && !bagIn.get("IHRAC_TARIHI").toString().equals("")) {
				sqlStr.append(" AND trunc(isn.exp_date) = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRAC_TARIHI").toString());
				index++;
			}

			if (bagIn.existsBagKey("SATIS_SEKLI") && !bagIn.get("SATIS_SEKLI").toString().equals("")) {
				sqlStr.append(" AND isn.PRIV_PLACEMENT_FLAG = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_SEKLI").toString().toUpperCase());
				index++;
			}
			if (bagIn.existsBagKey("SATIS_YERI") && !bagIn.get("SATIS_YERI").toString().equals("")) {
				sqlStr.append(" AND isn.sale_place = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_YERI").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
				sqlStr.append(" AND UPPER(ISN.ISIN) = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
				sqlStr.append(" AND UPPER(MCS.MIC) = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("VADESI") && !bagIn.get("VADESI").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI >=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI").toString());
				index++;
			}
			if (bagIn.existsBagKey("VADESI2") && !bagIn.get("VADESI2").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI <=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI2").toString());
				index++;
			}
			if (bagIn.existsBagKey("KIYMET_SINIFI") && !bagIn.get("KIYMET_SINIFI").toString().equals("")) {
				sqlStr.append(" AND SC.SEC_CLASS_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_SINIFI").toString());
				index++;
			}
			if (bagIn.existsBagKey("KIYMET_TURU") && !bagIn.get("KIYMET_TURU").toString().equals("")) {
				sqlStr.append(" AND ST.SEC_TYPE_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_TURU").toString());
				index++;
			}

			if (bagIn.existsBagKey("ODEME_TURU") && !bagIn.get("ODEME_TURU").toString().equals("")) {
				if (bagIn.get("ODEME_TURU").toString().equals("TL") || bagIn.get("ODEME_TURU").toString().equals("DO")
						|| bagIn.get("ODEME_TURU").toString().equals("DE")) {
					sqlStr.append(" AND ISN.ODEME_TURU = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("ODEME_TURU").toString());
					index++;
				}
				else if (bagIn.get("ODEME_TURU").toString().equals("TLDO"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'DE' ");
				else if (bagIn.get("ODEME_TURU").toString().equals("TLDE"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'DO' ");
				else if (bagIn.get("ODEME_TURU").toString().equals("DODE"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'TL' ");
			}

			sqlStr.append("UNION ALL ");

			sqlStr.append("SELECT /*RP209 FOR VDK*/ mcs.mic mic,isn.isin isin,isn2.isin strip_isin,  ");
			sqlStr.append("sc.sec_class_desc kiymet_sinifi,st.SEC_TYPE_CODE||' - '||st.sec_type_desc KIYMET_TURU, ");
			sqlStr.append("DECODE (vd.kiymet_nevi,'TUM', 'TÜM KIYMET','ANP', 'ANAPARA','KPN', 'KUPON') kiymet_nevi,'' DIBS_TURU, ");
			sqlStr.append("TO_CHAR (isn.exp_date, 'dd/mm/yyyy') ihrac_tarihi,  ");
			sqlStr.append("decode(isn.sale_place, 'YI', 'Yurtiçi', 'YD', ' Yurtdışı') SATIS_YERI,  ");
			sqlStr.append(
					"DECODE (isn.PRIV_PLACEMENT_FLAG, 'E','Tahsisli Satış','H','Halka arz','N','Nitelikli Yatırımcılara Satış','Y','Yurt Dışı Satış','K','Kitle Fonlaması') satis_sekli, ");
			sqlStr.append("m.mbr_id ihracci_uye, ");
			sqlStr.append("isn.ISIN_DESC KIYMET_ADI, ");
			sqlStr.append("isn.capital toplam_ihrac_nominali, ");
			sqlStr.append("TO_CHAR (isn.vadesi, 'dd/mm/yyyy') vade, ");
			sqlStr.append("TO_CHAR (isn.VADE_BASLANGIC_TARIHI, 'dd/mm/yyyy') VADE_BASLANGIC_TARIHI, ");
			sqlStr.append("DECODE (isn.odeme_turu, 'TL', 'TL Ödemeli', 'DO', 'Döviz Ödemeli', 'DE', 'Dövize Endeksli') odeme_turu, ");
			sqlStr.append(
					"vd.faiz_orani itfa_pirim_orani, DECODE (vd.faiz_orani_turu, 'S', 'Sabit Faiz/Getiri', 'D', 'Değişken Faiz Getiri', 'I','İskontolu') faiz_getiri_orani_turu, vd.faiz_dagitim_orani faiz_dagitim_orani, ");
			sqlStr.append(
					"isn.kupon_sayisi kupon_sayisi,TO_CHAR(vd.erken_itfa_odeme_tarihi,'dd/mm/yyyy') erken_itfa_odeme_tarihi, curr.curr_code doviz_kodu, vd.KAYNAK_KURULUS KAYNAK_KURULUS, VD.KURUCU_KURULUS KURUCU_KURULUS, VD.YETKILI_KURULUS YETKILI_KURULUS, ");
			sqlStr.append("decode(isn.kaydi_ihrac, 'Y', 'Evet', 'N', 'Hayır') KAYDI_IHRAC, vd.FON_UNVANI FON_UNVANI,  ");
			sqlStr.append("vd.COLL_MANAGER TEMINAT_YONETICISI, vd.COLL_RATE TEMINAT_ORANI, vd.COLL_ASET_TYPE TEMINATA_KONU_VARLIK_BILGISI, vd.FLOAT_RATE_REF DEGISKEN_FAIZ_REFERANSI, vd.IS_COLL_ASET_TYPE_VALUE TEMINATA_KONU_VR_DEGERLEME_YAPILDIMI,  ");
			sqlStr.append(" vd.FON_KULLANICISI FON_KULLANICISI    ");
			sqlStr.append("FROM isins isn,isins isn2,mics mcs,isins_mics ismc,sec_types st,sec_classes sc,vdmk_desc vd,members m, currencies curr ");
			sqlStr.append("WHERE isn.record_status = 'A' AND mcs.record_status = 'A' AND ismc.record_status = 'A' AND st.record_status = 'A' ");
			sqlStr.append("AND sc.record_status = 'A' AND vd.record_status = 'A' AND m.record_status = 'A' AND curr.record_status = 'A' ");
			sqlStr.append(
					"AND vd.isin_oid = isn.objid AND ismc.isin_oid = isn.objid AND ismc.mic_oid = mcs.objid and ismc.CURR_CODE_OID = curr.objid ");
			sqlStr.append(
					"AND isn.det_class_code = st.sec_type_code AND isn2.objid(+) = vd.strip_ust_isin_oid AND sc.objid = st.sec_class_code_oid AND m.objid = isn.mbr_id_oid ");
			sqlStr.append("AND vd.op_type='A' ");

			if (bagIn.existsBagKey("IHRACCI_UYE") && !bagIn.get("IHRACCI_UYE").toString().equals("")) {
				sqlStr.append(" AND M.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRACCI_UYE").toString());
				index++;
			}

			if (bagIn.existsBagKey("DIBS_TURU") && !bagIn.get("DIBS_TURU").toString().equals("")) {
				sqlStr.append(" AND VD.IHRAC_TURU = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("DIBS_TURU").toString());
				index++;
			}

			if (bagIn.existsBagKey("KIYMET_NEVI") && !bagIn.get("KIYMET_NEVI").toString().equals("")) {
				sqlStr.append(" AND VD.KIYMET_NEVI = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_NEVI").toString());
				index++;
			}

			if (bagIn.existsBagKey("IHRAC_TARIHI") && !bagIn.get("IHRAC_TARIHI").toString().equals("")) {
				sqlStr.append(" AND trunc(isn.exp_date) = TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("IHRAC_TARIHI").toString());
				index++;
			}

			if (bagIn.existsBagKey("SATIS_SEKLI") && !bagIn.get("SATIS_SEKLI").toString().equals("")) {
				sqlStr.append(" AND isn.PRIV_PLACEMENT_FLAG = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_SEKLI").toString().toUpperCase());
				index++;
			}
			if (bagIn.existsBagKey("SATIS_YERI") && !bagIn.get("SATIS_YERI").toString().equals("")) {
				sqlStr.append(" AND isn.sale_place = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("SATIS_YERI").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
				sqlStr.append(" AND UPPER(ISN.ISIN) = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
				sqlStr.append(" AND UPPER(MCS.MIC) = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString().toUpperCase());
				index++;
			}

			if (bagIn.existsBagKey("VADESI") && !bagIn.get("VADESI").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI >=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI").toString());
				index++;
			}
			if (bagIn.existsBagKey("VADESI2") && !bagIn.get("VADESI2").toString().equals("")) {
				sqlStr.append(" AND ISN.VADESI <=  TO_DATE(?, 'YYYYMMDD') ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("VADESI2").toString());
				index++;
			}
			if (bagIn.existsBagKey("KIYMET_SINIFI") && !bagIn.get("KIYMET_SINIFI").toString().equals("")) {
				sqlStr.append(" AND SC.SEC_CLASS_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_SINIFI").toString());
				index++;
			}

			if (bagIn.existsBagKey("KIYMET_TURU") && !bagIn.get("KIYMET_TURU").toString().equals("")) {
				sqlStr.append(" AND ST.SEC_TYPE_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_TURU").toString());
				index++;
			}
			if (bagIn.existsBagKey("ODEME_TURU") && !bagIn.get("ODEME_TURU").toString().equals("")) {
				if (bagIn.get("ODEME_TURU").toString().equals("TL") || bagIn.get("ODEME_TURU").toString().equals("DO")
						|| bagIn.get("ODEME_TURU").toString().equals("DE")) {
					sqlStr.append(" AND ISN.ODEME_TURU = ? ");
					sqlSp.put("PARAMS", index, "-1", bagIn.get("ODEME_TURU").toString());
					index++;
				}
				else if (bagIn.get("ODEME_TURU").toString().equals("TLDO"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'DE' ");
				else if (bagIn.get("ODEME_TURU").toString().equals("TLDE"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'DO' ");
				else if (bagIn.get("ODEME_TURU").toString().equals("DODE"))
					sqlStr.append(" AND ISN.ODEME_TURU != 'TL' ");
			}

		} // sec_class_empty

		if (bagIn.existsBagKey("KIYMET_TURU") && !bagIn.get("KIYMET_TURU").toString().equals("")) {
			sqlStr.append(" AND ST.SEC_TYPE_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_TURU").toString());			
		}

		sqlStr.append("ORDER BY MIC,ISIN ");

		sqlSp.put("SQL_STR", sqlStr.toString());

		return sqlSp;
	}
}