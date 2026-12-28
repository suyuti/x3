package tr.com.mkk.ksp.redemption.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;

/**
 * Java class to produce the report SQL for RP288 report.
 * 
 * @author yyilmaz
 * 
 */
public class RP288 extends AbstractReport {
	public static final String Hepsi = "H";

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();

		String isin = bagIn.get("ISIN").toString();
		String member = bagIn.get("IHRACCI_UYE").toString();
		String kiymetSinifi = bagIn.get("KIYMET_SINIFI").toString();
		String kiymetTuru = bagIn.get("KIYMET_TURU").toString();
		String islemTipi = bagIn.get("ISLEM_TIPI").toString();
		String odemeTarihi1 = bagIn.get("ODEME_TARIHI1").toString();
		String odemeTarihi2 = bagIn.get("ODEME_TARIHI2").toString();

		StringBuilder strSql = new StringBuilder();
		if (Hepsi.equals(islemTipi))
			strSql.append(" SELECT ISIN, KIYMET_SINIFI, KIYMET_TURU, doviz_kodu,odeme_turu, ISLEM_TIPI,odeme_tarihi,faiz_orani, tarih,ihracci_uye, vadesi from (");
		if (Hepsi.equals(islemTipi) || RedemptionConstants.ISLEM_TURU_ITFA.equals(islemTipi)) {
			if (RedemptionConstants.ISLEM_TURU_ITFA.equals(islemTipi))
				strSql.append(" SELECT ISIN, KIYMET_SINIFI, KIYMET_TURU, doviz_kodu,odeme_turu, ISLEM_TIPI,odeme_tarihi,faiz_orani, tarih,ihracci_uye, vadesi from (");
			strSql.append(" SELECT /*RP288 Itfa ve Kupon Ödeme Tarihleri Raporu*/" +
					" i.isin ISIN,sc.SEC_CLASS_CODE KIYMET_SINIFI, st.SEC_TYPE_CODE KIYMET_TURU, cur.curr_code doviz_kodu, decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, 'Itfa' ISLEM_TIPI,to_char(i.vadesi, 'DD/MM/YYYY') odeme_tarihi,dd.faiz_orani, i.vadesi tarih, m.mbr_id ihracci_uye, i.vadesi vadesi ");
			strSql.append(" FROM isins i, isins_mics mic, currencies cur, sec_types st,sec_classes sc,dibs_desc dd,members m ");
			strSql.append(" WHERE st.sec_type_code = i.det_class_code");
			strSql.append(" AND st.sec_class_code_oid = sc.objid");
			strSql.append(" and mic.isin_oid = i.objid");
			strSql.append(" and mic.curr_code_oid= cur.objid");
			strSql.append(" and mic.record_status='A'");
			strSql.append(" and cur.record_status='A'");
			strSql.append(" AND i.record_status = 'A'");
			strSql.append(" AND sc.record_status = 'A'");
			strSql.append(" AND st.record_status = 'A'");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND (sc.sec_class_code = 'OST')");
			strSql.append(" AND dd.isin_oid = i.objid");
			strSql.append(" AND dd.record_status = 'A'");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" 	AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND i.vadesi >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND i.vadesi <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}
			strSql.append(" UNION ALL");
			strSql.append(" SELECT i.isin ISIN,sc.SEC_CLASS_CODE KIYMET_SINIFI, st.SEC_TYPE_CODE KIYMET_TURU, cur.curr_code doviz_kodu, " +
					"   DECODE(DT.DOVIZE_ENDEKSLI, '1', 'Dövize Endeksli', '0', DECODE(cur.CURR_CODE, 'TRY', 'TL Ödemeli', 'Döviz Ödemeli')) odeme_turu, 'Itfa' ISLEM_TIPI,to_char(i.vadesi, 'DD/MM/YYYY') odeme_tarihi,dd.faiz_orani, i.vadesi tarih, m.mbr_id ihracci_uye, i.vadesi vadesi");
			strSql.append(" FROM isins i, isins_mics mic, dibs_types dt, currencies cur, sec_types st,sec_classes sc,dibs_desc dd, members m  ");
			strSql.append(" WHERE st.sec_type_code = i.det_class_code");
			strSql.append(" AND st.sec_class_code_oid = sc.objid");
			strSql.append(" and dd.dibs_turu = dt.objid");
			strSql.append(" and dt.record_status = 'A'");
			strSql.append(" and mic.isin_oid = i.objid");
			strSql.append(" and mic.curr_code_oid= cur.objid");
			strSql.append(" and mic.record_status='A'");
			strSql.append(" and cur.record_status='A'");
			strSql.append(" AND i.record_status = 'A'");
			strSql.append(" AND sc.record_status = 'A'");
			strSql.append(" AND st.record_status = 'A'");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND (sc.sec_class_code = 'DB')");
			strSql.append(" AND dd.isin_oid = i.objid");
			strSql.append(" AND dd.record_status = 'A'");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" 	AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND i.vadesi >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND i.vadesi <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}
			strSql.append(" UNION ALL");
			strSql.append(
					" SELECT i.isin isin, sc.SEC_CLASS_CODE kiymet_sinifi,st.SEC_TYPE_CODE kiymet_turu, cur.curr_code doviz_kodu, decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, 'Itfa' islem_tipi,to_char(vd.itfa_vade_tarihi ,'DD/MM/YYYY') odeme_tarihi,vd.yatarc_kiym_deg_orani faiz_orani, vd.itfa_vade_tarihi tarih , m.mbr_id ihracci_uye, i.vadesi vadesi");
			strSql.append("	FROM isins i, isins_mics mic, currencies cur, sec_types st, sec_classes sc, varant_desc vd , members m ");
			strSql.append(" WHERE st.sec_type_code = i.det_class_code");
			strSql.append(" AND st.sec_class_code_oid = sc.objid");
			strSql.append(" and mic.isin_oid = i.objid");
			strSql.append(" and mic.curr_code_oid= cur.objid");
			strSql.append(" and mic.record_status='A'");
			strSql.append(" and cur.record_status='A'");
			strSql.append(" AND i.record_status = 'A'");
			strSql.append(" AND sc.record_status = 'A'");
			strSql.append(" AND st.record_status = 'A'");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND sc.sec_class_code = 'VR'");
			strSql.append(" AND vd.isin_oid = i.objid");
			strSql.append(" AND vd.op_stat = 'ON'");
			strSql.append(" AND vd.record_status = 'A'");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append(" AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND vd.ITFA_VADE_TARIHI >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND vd.ITFA_VADE_TARIHI <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}
			strSql.append(" UNION ALL ");
			strSql.append(" SELECT i.isin isin, ");
			strSql.append(" sc.SEC_CLASS_CODE kiymet_sinifi, ");
			strSql.append(" st.SEC_TYPE_CODE kiymet_turu, ");
			strSql.append(
					" cur.curr_code doviz_kodu, decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, ");
			strSql.append(" 'Itfa' islem_tipi, ");
			strSql.append(" TO_CHAR (fd.rdmp_pay_date, 'DD/MM/YYYY') odeme_tarihi, ");
			strSql.append(" fd.rdmp_pay_rate faiz_orani, ");
			strSql.append(" fd.rdmp_pay_date tarih, m.mbr_id ihracci_uye, i.vadesi vadesi ");
			strSql.append(" FROM  isins i, isins_mics mic, currencies cur, ");
			strSql.append(" sec_types st, ");
			strSql.append(" sec_classes sc,");
			strSql.append(" fon_desc fd , members m ");
			strSql.append(" WHERE  st.sec_type_code = i.det_class_code ");
			strSql.append(" AND st.sec_class_code_oid = sc.objid ");
			strSql.append(" and mic.isin_oid = i.objid");
			strSql.append(" and mic.curr_code_oid= cur.objid");
			strSql.append(" and mic.record_status='A'");
			strSql.append(" and cur.record_status='A'");
			strSql.append(" AND i.record_status = 'A' ");
			strSql.append(" AND sc.record_status = 'A' ");
			strSql.append(" AND st.record_status = 'A' ");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND sc.sec_class_code = 'Fon' ");
			strSql.append(" AND fd.isin_oid = i.objid ");
			strSql.append(" AND fd.record_status = 'A' ");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append(" AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND fd.rdmp_pay_date >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND fd.rdmp_pay_date <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}

			strSql.append(" UNION ALL ");
			strSql.append(" SELECT i.isin ISIN, ");
			strSql.append(" sc.SEC_CLASS_CODE KIYMET_SINIFI, ");
			strSql.append(" st.SEC_TYPE_CODE KIYMET_TURU, ");
			strSql.append(
					" cur.curr_code doviz_kodu, decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, ");
			strSql.append(" 'Itfa' ISLEM_TIPI, ");
			strSql.append(" TO_CHAR (i.vadesi, 'DD/MM/YYYY') odeme_tarihi, ");
			strSql.append(" VD.FAIZ_ORANI faiz_orani, ");
			strSql.append(" i.vadesi tarih, m.mbr_id ihracci_uye, i.vadesi vadesi ");
			strSql.append(" FROM isins i, isins_mics mic, currencies cur, ");
			strSql.append(" sec_types st, ");
			strSql.append(" sec_classes sc, ");
			strSql.append(" vdmk_desc vd , members m ");
			strSql.append(" WHERE st.sec_type_code = i.det_class_code ");
			strSql.append(" AND st.sec_class_code_oid = sc.objid ");
			strSql.append(" and mic.isin_oid = i.objid ");
			strSql.append(" and mic.curr_code_oid= cur.objid ");
			strSql.append(" and mic.record_status='A' ");
			strSql.append(" and cur.record_status='A' ");
			strSql.append(" AND i.record_status = 'A' ");
			strSql.append(" AND sc.record_status = 'A' ");
			strSql.append(" AND st.record_status = 'A' ");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND (sc.sec_class_code = 'VDK') ");
			strSql.append(" AND VD.isin_oid = i.objid ");
			strSql.append(" AND VD.record_status = 'A' ");
			strSql.append(" AND VD.OP_TYPE = 'A' ");
			strSql.append(" and vd.op_stat = 'ON' ");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" 	AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND i.vadesi >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND i.vadesi <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}
		}
		if (RedemptionConstants.ISLEM_TURU_ITFA.equals(islemTipi))
			strSql.append(") ORDER BY tarih,isin,islem_tipi asc");
		if (Hepsi.equals(islemTipi))
			strSql.append(" UNION ALL");

		if (Hepsi.equals(islemTipi) || RedemptionConstants.ISLEM_TURU_KUPON.equals(islemTipi)) {
			if (RedemptionConstants.ISLEM_TURU_KUPON.equals(islemTipi))
				strSql.append(" SELECT ISIN, KIYMET_SINIFI, KIYMET_TURU, doviz_kodu,odeme_turu, ISLEM_TIPI,odeme_tarihi,faiz_orani, tarih,ihracci_uye, vadesi from (");
			strSql.append(
					" SELECT   i.isin isin, sc.SEC_CLASS_CODE kiymet_sinifi, st.SEC_TYPE_CODE kiymet_turu, cur.curr_code doviz_kodu, decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, 'Kupon' islem_tipi,to_char(dc.FAIZ_ODEME_TARIHI,'DD/MM/YYYY') odeme_tarihi, dc.faiz_orani faiz_orani ,dc.FAIZ_ODEME_TARIHI tarih, m.mbr_id ihracci_uye, i.vadesi vadesi");
			strSql.append(" FROM isins i, isins_mics mic, currencies cur, sec_types st, sec_classes sc, dibs_coupons dc, members m ");
			strSql.append(" WHERE st.sec_type_code = i.det_class_code");
			strSql.append(" AND st.sec_class_code_oid = sc.objid");
			strSql.append(" and mic.isin_oid = i.objid");
			strSql.append(" and mic.curr_code_oid= cur.objid");
			strSql.append(" and mic.record_status='A'");
			strSql.append(" and cur.record_status='A'");
			strSql.append(" AND (sc.sec_class_code='VR'OR sc.sec_class_code='OST')");
			strSql.append(" AND i.record_status = 'A'");
			strSql.append(" AND sc.record_status = 'A'");
			strSql.append(" AND st.record_status = 'A'");
			strSql.append(" AND dc.record_status = 'A'");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND dc.isin_oid = i.objid");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" 	AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND dc.FAIZ_ODEME_TARIHI >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND dc.FAIZ_ODEME_TARIHI <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}
			strSql.append(" UNION ALL");
			strSql.append(" SELECT   i.isin isin, sc.SEC_CLASS_CODE kiymet_sinifi, st.SEC_TYPE_CODE kiymet_turu, cur.curr_code doviz_kodu, " +
					"DECODE(DT.DOVIZE_ENDEKSLI, '1', 'Dövize Endeksli', '0', DECODE(cur.CURR_CODE, 'TRY', 'TL Ödemeli', 'Döviz Ödemeli')) odeme_turu, 'Kupon' islem_tipi,to_char(dc.FAIZ_ODEME_TARIHI,'DD/MM/YYYY') odeme_tarihi, dc.faiz_orani faiz_orani ,dc.FAIZ_ODEME_TARIHI tarih, m.mbr_id ihracci_uye, i.vadesi vadesi");
			strSql.append(
					" FROM isins i, isins_mics mic, currencies cur, sec_types st, sec_classes sc, dibs_desc dd, dibs_types dt, dibs_coupons dc, members m ");
			strSql.append(" WHERE st.sec_type_code = i.det_class_code");
			strSql.append(" AND st.sec_class_code_oid = sc.objid");
			strSql.append(" and mic.isin_oid = i.objid");
			strSql.append(" and mic.curr_code_oid= cur.objid");
			strSql.append(" and dd.dibs_turu = dt.objid");
			strSql.append(" AND dc.isin_oid = dd.isin_oid");
			strSql.append(" and dt.record_status = 'A'");
			strSql.append(" and mic.record_status='A'");
			strSql.append(" and cur.record_status='A'");
			strSql.append(" AND (sc.SEC_CLASS_CODE='DB')");
			strSql.append(" AND i.record_status = 'A'");
			strSql.append(" AND sc.record_status = 'A'");
			strSql.append(" AND st.record_status = 'A'");
			strSql.append(" AND dc.record_status = 'A'");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND dc.isin_oid = i.objid");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" 	AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND dc.FAIZ_ODEME_TARIHI >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND dc.FAIZ_ODEME_TARIHI <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}
			strSql.append(" UNION ALL");
			strSql.append(" SELECT   i.isin isin,");
			strSql.append(" sc.SEC_CLASS_CODE kiymet_sinifi,");
			strSql.append(" st.SEC_TYPE_CODE kiymet_turu,");
			strSql.append(
					" cur.curr_code doviz_kodu, decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, ");
			strSql.append(" 'Kupon' islem_tipi,");
			strSql.append(" TO_CHAR (fcd.intr_pay_date, 'DD/MM/YYYY') odeme_tarihi,");
			strSql.append(" fcd.intr_rate faiz_orani,");
			strSql.append(" fcd.intr_pay_date tarih,  m.mbr_id ihracci_uye, i.vadesi vadesi ");
			strSql.append(" FROM   isins i, isins_mics mic, currencies cur, ");
			strSql.append(" sec_types st,");
			strSql.append(" sec_classes sc,");
			strSql.append(" fon_coupon_desc fcd, members m ");
			strSql.append(" WHERE   st.sec_type_code = i.det_class_code");
			strSql.append(" AND st.sec_class_code_oid = sc.objid");
			strSql.append(" and mic.isin_oid = i.objid");
			strSql.append(" and mic.curr_code_oid= cur.objid");
			strSql.append(" and mic.record_status='A'");
			strSql.append(" and cur.record_status='A'");
			strSql.append(" AND (sc.sec_class_code = 'Fon')");
			strSql.append(" AND i.record_status = 'A'");
			strSql.append(" AND sc.record_status = 'A'");
			strSql.append(" AND st.record_status = 'A'");
			strSql.append(" AND fcd.record_status = 'A'");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND fcd.isin_oid = i.objid");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" 	AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND fcd.intr_pay_date >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND fcd.intr_pay_date <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}

			strSql.append(" union all ");
			strSql.append(" select   i.isin isin, ");
			strSql.append(" sc.sec_class_code kiymet_sinifi, ");
			strSql.append(" st.sec_type_code kiymet_turu, ");
			strSql.append(
					" cur.curr_code doviz_kodu, decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, ");
			strSql.append(" 'Kupon' islem_tipi, ");
			strSql.append(" to_char (vcd.faiz_odeme_tarihi, 'DD/MM/YYYY') odeme_tarihi, ");
			strSql.append(" vcd.faiz_orani faiz_orani, ");
			strSql.append(" vcd.faiz_odeme_tarihi tarih, m.mbr_id ihracci_uye, i.vadesi vadesi ");
			strSql.append(" from   isins i, isins_mics mic, currencies cur, ");
			strSql.append(" sec_types st, ");
			strSql.append(" sec_classes sc, ");
			strSql.append(" vdmk_coupon_desc vcd , members m ");
			strSql.append(" where  st.sec_type_code = i.det_class_code ");
			strSql.append(" and st.sec_class_code_oid = sc.objid ");
			strSql.append(" and mic.isin_oid = i.objid ");
			strSql.append(" and mic.curr_code_oid= cur.objid ");
			strSql.append(" and mic.record_status='A' ");
			strSql.append(" and cur.record_status='A' ");
			strSql.append(" and (sc.sec_class_code = 'VDK') ");
			strSql.append(" and i.record_status = 'A' ");
			strSql.append(" and sc.record_status = 'A' ");
			strSql.append(" and st.record_status = 'A' ");
			strSql.append(" and vcd.record_status = 'A' ");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" and vcd.isin_oid = i.objid ");
			strSql.append(" AND vcd.OP_TYPE = 'A' ");
			strSql.append(" and vcd.op_stat = 'ON' ");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND vcd.faiz_odeme_tarihi >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND vcd.faiz_odeme_tarihi <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}
		}

		if (RedemptionConstants.ISLEM_TURU_KUPON.equals(islemTipi))
			strSql.append(") ORDER BY tarih,isin,islem_tipi asc");

		if (Hepsi.equals(islemTipi))
			strSql.append(" UNION ALL");

		if (Hepsi.equals(islemTipi) || RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(islemTipi)) {
			if (RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(islemTipi))
				strSql.append(" SELECT ISIN, KIYMET_SINIFI, KIYMET_TURU, doviz_kodu,odeme_turu, ISLEM_TIPI,odeme_tarihi,faiz_orani, tarih,ihracci_uye, vadesi from (");
			strSql.append(" SELECT /*RP288 Itfa ve Kupon Ödeme Tarihleri Raporu*/" +
					" i.isin ISIN,sc.SEC_CLASS_CODE KIYMET_SINIFI, st.SEC_TYPE_CODE KIYMET_TURU, cur.curr_code doviz_kodu, "
					+ " decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, 'Taksitli Itfa' ISLEM_TIPI,to_char(dd.odeme_tarihi, 'DD/MM/YYYY') odeme_tarihi,"
					+ " dd.odeme_orani faiz_orani, dd.odeme_tarihi tarih, m.mbr_id ihracci_uye, i.vadesi vadesi ");
			strSql.append(" FROM isins i, isins_mics mic, currencies cur, sec_types st,sec_classes sc,taksitli_itfa dd,members m ");
			strSql.append(" WHERE st.sec_type_code = i.det_class_code");
			strSql.append(" AND st.sec_class_code_oid = sc.objid");
			strSql.append(" and mic.isin_oid = i.objid");
			strSql.append(" and mic.curr_code_oid= cur.objid");
			strSql.append(" and mic.record_status='A'");
			strSql.append(" and cur.record_status='A'");
			strSql.append(" AND i.record_status = 'A'");
			strSql.append(" AND sc.record_status = 'A'");
			strSql.append(" AND st.record_status = 'A'");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND dd.isin_oid = i.objid");
			strSql.append(" AND dd.record_status = 'A'");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" 	AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND dd.odeme_tarihi >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND dd.odeme_tarihi <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}

		}
		if (RedemptionConstants.ISLEM_TURU_TAKSITLI_ITFA.equals(islemTipi))
			strSql.append(") ORDER BY tarih,isin,islem_tipi asc");
		if (Hepsi.equals(islemTipi))
			strSql.append(" UNION ALL");

		if (Hepsi.equals(islemTipi) || RedemptionConstants.ISLEM_TURU_ERKEN_ITFA.equals(islemTipi)) {
			if (RedemptionConstants.ISLEM_TURU_ERKEN_ITFA.equals(islemTipi))
				strSql.append(" SELECT ISIN, KIYMET_SINIFI, KIYMET_TURU, doviz_kodu,odeme_turu, ISLEM_TIPI,odeme_tarihi,faiz_orani, tarih,ihracci_uye, vadesi from (");

			strSql.append(" SELECT  i.isin isin, sc.sec_class_code kiymet_sinifi, ");
			strSql.append(
					" st.sec_type_code kiymet_turu, cur.curr_code doviz_kodu, decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, 'Erken Itfa' islem_tipi, ");
			strSql.append(
					" TO_CHAR (od.erken_itfa_odeme_tarihi,'DD/MM/YYYY') odeme_tarihi, od.erken_itfa_orani faiz_orani,od.erken_itfa_odeme_tarihi tarih , m.mbr_id ihracci_uye, i.vadesi vadesi");
			strSql.append(" FROM dibs_desc dd, ost_desc od, isins i, isins_mics mic, currencies cur, sec_classes sc, sec_types st, members m  ");
			strSql.append(" WHERE dd.ostdesc_oid = od.objid ");
			strSql.append(" AND dd.isin_oid = i.objid ");
			strSql.append(" AND st.sec_class_code_oid = sc.objid ");
			strSql.append(" and mic.isin_oid = i.objid ");
			strSql.append(" and mic.curr_code_oid= cur.objid ");
			strSql.append(" and mic.record_status='A' ");
			strSql.append(" and cur.record_status='A' ");
			strSql.append(" AND i.det_class_code = st.sec_type_code ");
			strSql.append(" AND sc.sec_class_code = 'OST' ");
			strSql.append(" AND dd.record_status = 'A' ");
			strSql.append(" AND i.record_status = 'A' ");
			strSql.append(" AND sc.record_status = 'A' ");
			strSql.append(" AND st.record_status = 'A' ");
			strSql.append(" AND OD.RECORD_STATUS='A' ");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND od.op_stat = 'ON' ");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			strSql.append(" AND od.erken_itfa_odeme_tarihi is not null ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" 	AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND od.erken_itfa_odeme_tarihi >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND od.erken_itfa_odeme_tarihi <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}

			strSql.append(" union all ");
			strSql.append(" select i.isin isin, ");
			strSql.append(" sc.sec_class_code kiymet_sinifi, ");
			strSql.append(" st.sec_type_code kiymet_turu, ");
			strSql.append(
					" cur.curr_code doviz_kodu, decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, ");
			strSql.append(" 'Erken Itfa' islem_tipi, ");
			strSql.append(" to_char (vd.erken_itfa_odeme_tarihi, 'DD/MM/YYYY') odeme_tarihi, ");
			strSql.append(" vd.erken_itfa_orani faiz_orani, ");
			strSql.append(" vd.erken_itfa_odeme_tarihi tarih , m.mbr_id ihracci_uye, i.vadesi vadesi");
			strSql.append(" from   vdmk_desc vd, ");
			strSql.append(" isins i, isins_mics mic, currencies cur, ");
			strSql.append(" sec_classes sc, ");
			strSql.append(" sec_types st , members m ");
			strSql.append(" where   vd.isin_oid = i.objid ");
			strSql.append(" and st.sec_class_code_oid = sc.objid ");
			strSql.append(" and mic.isin_oid = i.objid ");
			strSql.append(" and mic.curr_code_oid= cur.objid ");
			strSql.append(" and mic.record_status='A' ");
			strSql.append(" and cur.record_status='A' ");
			strSql.append(" and i.det_class_code = st.sec_type_code ");
			strSql.append(" and sc.sec_class_code = 'VDK' ");
			strSql.append(" and i.record_status = 'A' ");
			strSql.append(" and sc.record_status = 'A' ");
			strSql.append(" and st.record_status = 'A' ");
			strSql.append(" and vd.record_status = 'A' ");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" and vd.op_stat = 'ON' ");
			strSql.append(" and vd.op_TYPE = 'A' ");
			strSql.append(" and vd.op_stat = 'ON' ");
			strSql.append(" and vd.erken_itfa_odeme_tarihi is not null ");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" 	AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND vd.erken_itfa_odeme_tarihi >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND vd.erken_itfa_odeme_tarihi <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}
			if (RedemptionConstants.ISLEM_TURU_ERKEN_ITFA.equals(islemTipi))
				strSql.append(") ORDER BY tarih,isin,islem_tipi asc");
			if (Hepsi.equals(islemTipi))
				strSql.append(" UNION ALL");
		}
		if (Hepsi.equals(islemTipi) || RedemptionConstants.ISLEM_TURU_EK_ODEME.equals(islemTipi)) {
			if (RedemptionConstants.ISLEM_TURU_EK_ODEME.equals(islemTipi))
				strSql.append(" SELECT ISIN, KIYMET_SINIFI, KIYMET_TURU, doviz_kodu,odeme_turu, ISLEM_TIPI,odeme_tarihi,faiz_orani, tarih,ihracci_uye, vadesi from (");
			strSql.append(" SELECT /*RP288 Itfa ve Kupon Ödeme Tarihleri Raporu*/" +
					" i.isin ISIN,sc.SEC_CLASS_CODE KIYMET_SINIFI, st.SEC_TYPE_CODE KIYMET_TURU, cur.curr_code doviz_kodu, "
					+ " decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, 'Ek Odeme' ISLEM_TIPI,to_char(vd.EK_ODEME_TARIHI, 'DD/MM/YYYY') odeme_tarihi,"
					+ " vd.EK_ODEME_ORANI  FAIZ_ORANI, vd.EK_ODEME_TARIHI TARIH, m.mbr_id ihracci_uye , i.vadesi vadesi");
			strSql.append(" FROM vdmk_coupon_desc vd, isins i, isins_mics mic, currencies cur, sec_types st,sec_classes sc, members m ");
			strSql.append(" WHERE vd.isin_oid = i.objid");
			strSql.append(" AND st.sec_class_code_oid = sc.objid");
			strSql.append(" and mic.isin_oid = i.objid");
			strSql.append(" and mic.curr_code_oid= cur.objid");
			strSql.append(" and mic.record_status='A'");
			strSql.append(" and cur.record_status='A'");
			strSql.append(" AND i.det_class_code = st.sec_type_code");
			strSql.append(" AND sc.sec_class_code = 'VDK'");
			strSql.append(" AND i.record_status = 'A'");
			strSql.append(" AND sc.record_status = 'A'");
			strSql.append(" AND st.record_status = 'A'");
			strSql.append(" AND vd.record_status = 'A'");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND vd.op_stat = 'ON'");
			strSql.append(" AND vd.op_TYPE = 'A'");
			strSql.append(" AND VD.EK_ODEME_TARIHI IS NOT NULL");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" 	AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND vd.EK_ODEME_TARIHI >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND vd.EK_ODEME_TARIHI <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}
			strSql.append(" UNION ALL");
			strSql.append(" SELECT /*RP288 Itfa ve Kupon Ödeme Tarihleri Raporu*/" +
					" i.isin ISIN,sc.SEC_CLASS_CODE KIYMET_SINIFI, st.SEC_TYPE_CODE KIYMET_TURU, cur.curr_code doviz_kodu, "
					+ " decode(i.odeme_turu, 'TL', 'TL Ödemeli', 'DE', 'Dövize Endeksli', 'DO', 'Döviz Ödemeli') odeme_turu, 'Ek Odeme' ISLEM_TIPI,to_char(D.EK_ODEME_TARIHI, 'DD/MM/YYYY') odeme_tarihi,"
					+ " D.EK_ODEME_ORANI FAIZ_ORANI, D.EK_ODEME_TARIHI TARIH, m.mbr_id ihracci_uye, i.vadesi vadesi ");
			strSql.append(" FROM dibs_coupons D, isins i, isins_mics mic, currencies cur, sec_types st,sec_classes sc, members m ");
			strSql.append(" WHERE D.isin_oid = i.objid");
			strSql.append(" AND st.sec_class_code_oid = sc.objid");
			strSql.append(" and mic.isin_oid = i.objid");
			strSql.append(" and mic.curr_code_oid= cur.objid");
			strSql.append(" and mic.record_status='A'");
			strSql.append(" and cur.record_status='A'");
			strSql.append(" AND i.det_class_code = st.sec_type_code");
			strSql.append(" AND sc.sec_class_code = 'OST'");
			strSql.append(" AND i.record_status = 'A'");
			strSql.append(" AND sc.record_status = 'A'");
			strSql.append(" AND st.record_status = 'A'");
			strSql.append(" AND D.record_status = 'A'");
			strSql.append(" AND m.record_status = 'A'");
			strSql.append(" AND D.EK_ODEME_TARIHI IS NOT NULL");
			strSql.append(" AND i.mbr_id_oid = m.objid ");

			if (!StringUtils.isEmpty(isin)) {
				strSql.append(" 	AND i.isin = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}
			if (!StringUtils.isEmpty(member)) {
				strSql.append(" 	AND m.mbr_id = ?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", member);
			}
			if (!StringUtils.isEmpty(kiymetSinifi)) {
				strSql.append("  AND sc.sec_class_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetSinifi);
			}
			if (!StringUtils.isEmpty(kiymetTuru)) {
				strSql.append(" AND st.sec_type_code=?");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kiymetTuru);
			}
			if (!StringUtils.isEmpty(odemeTarihi1)) {
				strSql.append(" AND i.vadesi >= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi1);
			}
			if (!StringUtils.isEmpty(odemeTarihi2)) {
				strSql.append(" AND i.vadesi <= TO_DATE(?,'YYYYMMDD')");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", odemeTarihi2);
			}
		}
		if (RedemptionConstants.ISLEM_TURU_EK_ODEME.equals(islemTipi))
			strSql.append(") ORDER BY tarih,isin,islem_tipi asc");
		if (Hepsi.equals(islemTipi))
			strSql.append(") ORDER BY tarih,isin,islem_tipi asc");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
