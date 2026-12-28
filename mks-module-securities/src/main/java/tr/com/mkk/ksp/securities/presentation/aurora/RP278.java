package tr.com.mkk.ksp.securities.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP278 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sqlBuffer = new StringBuilder();

		sqlBuffer.append(" SELECT /* RP278*/ i.isin ISIN,  ");
		sqlBuffer.append(" st.sec_type_desc KIYMET_TURU, ");
		sqlBuffer.append(" DECODE(vd.VARANT_TIPI,'1','Amerikan Tipi','2','Avrupa Tipi',' ') VARANT_TIPI, ");
		sqlBuffer.append(" I.ISIN_DESC KIYMET_ADI, ");
		sqlBuffer.append(" im.EXCH_CODE BORSA_KODU, ");
		sqlBuffer.append(" (mbr.mbr_id || ' - '|| mbr.TITLE) IHRACCI_UYE, ");
		sqlBuffer.append(" I.CAPITAL IHRAC_NOMINAL, ");
		sqlBuffer.append(" vd.kullanim_fiyati KULLANIM_FIYATI, ");
		sqlBuffer.append(" TO_CHAR(vd.kurul_kaygec_suresi,'DD/MM/YYYY') KURUL_KAYIT_GECERLILIK_SURESI, ");
		sqlBuffer.append(" I.SPAN_REF TERTIP_ONAY_TARIHI_REFERANSI, ");
		if (bagIn.existsBagKey("FROM_IVR"))
			sqlBuffer.append(" TO_CHAR(vd.itfa_vade_tarihi,'YYYY/MM/DD') ITFA_ODEME_TARIHI, ");
		else
			sqlBuffer.append(" TO_CHAR(vd.itfa_vade_tarihi,'DD/MM/YYYY') ITFA_ODEME_TARIHI, ");
		sqlBuffer.append(" TO_CHAR(vd.halka_arz_tarihi,'DD/MM/YYYY') HALKA_ARZ_TARIHI, ");
		sqlBuffer.append(" TO_CHAR(vd.son_islem_tarihi,'DD/MM/YYYY') SON_ISLEM_TARIHI, ");
		sqlBuffer.append(" TO_CHAR(i.vadesi,'DD/MM/YYYY') VADE_TARIHI, ");
		sqlBuffer.append(" vd.yatarc_kiym_deg_orani NAKDI_UZLASI_KATSAYISI, ");
		sqlBuffer.append(
				" DECODE(vd.itfa_yont_cesit, 'KO', 'Kıymet Ödeme', 'NO', 'Nakit Ödeme','NK','Nakit+Kıymet Ödeme', vd.itfa_yont_cesit) UZLASI_YONTEMI, ");
		sqlBuffer.append(" CASE ");
		sqlBuffer.append(" WHEN i2.isin is not null ");
		sqlBuffer.append(" THEN i2.isin ");
		sqlBuffer.append(" WHEN e1.endeks_code is not null ");
		sqlBuffer.append(" THEN e1.endeks_code ");
		sqlBuffer.append(" WHEN curr.curr_code is not null ");
		sqlBuffer.append(" THEN curr.curr_code ");
		sqlBuffer.append(" WHEN emt.emtia_code is not null ");
		sqlBuffer.append(" THEN emt.emtia_code ");
		sqlBuffer.append(" ELSE '-' ");
		sqlBuffer.append(" END DAYANAK_ISIN,");
		sqlBuffer.append(" vd.dayanak_varlik DAYANAK_VARLIK, ");
		sqlBuffer.append(" vd.deg_fiyat_matris DEGERLEME_FIYAT_MATRISI, ");
		sqlBuffer.append(" piyasaMbr.mbr_id PIYASA_YAPICI, ");
		sqlBuffer.append(" vkid.ratio KIYMET_DEGISIM_ORANI, ");
		sqlBuffer.append(" vd.bariyer BARIYER, ");
		sqlBuffer.append(" TO_CHAR(vd.nakavt_tarihi, 'DD/MM/YYYY') NAKAVT_TARIHI, ");
		sqlBuffer.append(" vd.ust_limit UST_LIMIT ");
		sqlBuffer.append(" FROM varant_desc vd, ");
		sqlBuffer.append(" sec_types st, ");
		sqlBuffer.append(" isins i,isins i2, ");
		sqlBuffer.append(" members mbr,members mbr2,members piyasaMbr, ");
		sqlBuffer.append(" isins_mics im, ");
		sqlBuffer.append(" VARANT_KIYMET_ITFA_DETAYI vkid, ");
		sqlBuffer.append(" mbr_issue_class micc, ");
		sqlBuffer.append(" ACCS_IN_MBRS aim, ");
		sqlBuffer.append(" MIC_ENDEKS e1, CURRENCIES curr , EMTIA emt ");
		sqlBuffer.append(" WHERE st.sec_type_code = I.DET_CLASS_CODE ");
		sqlBuffer.append(" AND i.objid = vd.isin_oid ");
		sqlBuffer.append(" AND micc.MBR_ID_OID = i.mbr_id_oid ");
		sqlBuffer.append(" AND micc.test = 'N' ");
		sqlBuffer.append(" AND micc.record_status='A' ");
		sqlBuffer.append(" AND mbr.objid = i.MBR_ID_OID ");
		sqlBuffer.append(" AND im.isin_oid = i.objid ");
		sqlBuffer.append(" AND vkid.varant_desc_oid (+)= vd.objid ");
		sqlBuffer.append(" AND vkid.distribution_mbr_id_oid=mbr2.objid(+)  ");
		sqlBuffer.append(" AND VKID.DISTRIBUTION_ACC_OID=AIM.CSD_ACC_ID_OID(+)  ");
		sqlBuffer.append(" AND i2.OBJID(+) = vkid.REDEMPTION_ISIN_OID ");
		sqlBuffer.append(" AND e1.OBJID(+) = vkid.REDEMPTION_ENDEKS_OID ");
		sqlBuffer.append(" AND curr.OBJID(+) = vkid.REDEMPTION_CURRENCY_OID ");
		sqlBuffer.append(" AND emt.OBJID(+) = vkid.REDEMPTION_EMTIA_OID ");
		sqlBuffer.append(" AND vd.PIYASA_YAPICI=piyasaMbr.objid(+) ");
		sqlBuffer.append(" AND vd.op_stat = 'ON' ");
		sqlBuffer.append(" AND vd.record_status = 'A' ");
		sqlBuffer.append(" AND st.record_status = 'A' ");
		sqlBuffer.append(" AND mbr.record_status = 'A' ");
		sqlBuffer.append(" AND im.record_status = 'A' ");
		sqlBuffer.append(" AND vkid.record_status (+)= 'A' ");
		sqlBuffer.append(" AND I.RECORD_STATUS='A'      ");
		sqlBuffer.append(" AND i2.record_status (+)= 'A' ");
		sqlBuffer.append(" AND e1.record_status (+)= 'A' ");
		sqlBuffer.append(" AND curr.record_status (+)= 'A' ");
		sqlBuffer.append(" AND mbr2.record_status (+)= 'A' ");
		sqlBuffer.append(" AND piyasaMbr.record_status(+) = 'A' ");
		sqlBuffer.append(" AND AIM.RECORD_STATUS (+)= 'A'      ");

		if (!StringUtils.isEmpty(bagIn.get("KIYMET_TURU").toString())) {
			sqlBuffer.append(" AND ST.SEC_TYPE_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("KIYMET_TURU").toString());
			index++;
		}

		if (!StringUtils.isEmpty(bagIn.get("VARANT_TIPI").toString())) {
			sqlBuffer.append(" AND vd.VARANT_TIPI = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("VARANT_TIPI").toString());
			index++;
		}

		if (!StringUtils.isEmpty(bagIn.get("ISIN").toString())) {
			sqlBuffer.append(" AND I.ISIN = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
			sqlBuffer.append(" AND mbr.mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}

		if (!StringUtils.isEmpty(bagIn.get("HA_TARIH1").toString())) {
			sqlBuffer.append(" AND VD.HALKA_ARZ_TARIHI >= TO_DATE(?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("HA_TARIH1").toString());
			index++;
		}

		if (!StringUtils.isEmpty(bagIn.get("HA_TARIH2").toString())) {
			sqlBuffer.append(" AND VD.HALKA_ARZ_TARIHI <= TO_DATE(?, 'YYYYMMDD') + .99999 ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("HA_TARIH2").toString());
			index++;
		}

		if (!StringUtils.isEmpty(bagIn.get("ITFA_TARIH1").toString())) {
			sqlBuffer.append(" AND VD.ITFA_VADE_TARIHI >= TO_DATE(?, 'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ITFA_TARIH1").toString());
			index++;
		}

		if (!StringUtils.isEmpty(bagIn.get("ITFA_TARIH2").toString())) {
			sqlBuffer.append(" AND VD.ITFA_VADE_TARIHI <= TO_DATE(?, 'YYYYMMDD') + .99999 ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ITFA_TARIH2").toString());
			index++;
		}

		if (bagIn.existsBagKey("MBR_ID")) {
			if (!StringUtils.isEmpty(bagIn.get("MBR_ID").toString())) {
				sqlBuffer.append(" AND MBR.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
				index++;
			}
		}

		sqlSp.put("SQL_STR", sqlBuffer.toString());
		return sqlSp;
	}

}
