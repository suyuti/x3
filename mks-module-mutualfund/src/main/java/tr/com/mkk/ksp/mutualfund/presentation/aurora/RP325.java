package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP325 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();
		StringBuilder strSql = new StringBuilder();

		String mbrId = bagIn.existsBagKey("MBR_ID") ? bagIn.get("MBR_ID").toString() : null;
		String isin = bagIn.existsBagKey("ISIN") ? bagIn.get("ISIN").toString() : null;
		String dateStart = bagIn.existsBagKey("DATE_START") ? bagIn.get("DATE_START").toString() : null;
		String dateEnd = bagIn.existsBagKey("DATE_END") ? bagIn.get("DATE_END").toString() : null;

		int index = 0;

		strSql.append(" /*RP325*/ SELECT mbr.mbr_id uye_kodu, mbr.title uye_unvani, ");
		strSql.append(" isin.isin fon_isin,");
		strSql.append(" TO_CHAR (map.start_date, 'DD/MM/YYYY') giris_guncelleme_tarihi,");
		strSql.append(" map.title yatirim_fonun_unvani,ST.SEC_TYPE_DESC kiymet_turu, ");
		strSql.append(" map.man_payment_ratio_daily yonetim_ucreti_orani_gunluk,");
		strSql.append(" map.man_payment_ratio_yearly yonetim_ucreti_orani_yillik,");
		strSql.append(" map.app_man_payment_ratio_daily uyg_yonetim_ucreti_gunluk,");
		strSql.append(" map.app_man_payment_ratio_yearly uyg_yonetim_ucreti_yillik,");
		strSql.append(" map.entrance_commission giris_komisyonu,");
		strSql.append(" TRIM (map.entrance_commission_comment) giris_komisyonu_aciklama,");
		strSql.append(" map.exit_commission cikis_komisyonu,");
		strSql.append(" TO_CHAR (map.end_date, 'DD/MM/YYYY') bitis_tarihi,");
		strSql.append(" TRIM (map.exit_commission_comment) cikis_komisyonu_aciklama");
		strSql.append(" FROM mf_app_pay_declarations map,");
		strSql.append(" members mbr,");
		strSql.append(" isins isin,");
		strSql.append(" isins_mics im, sec_types st ");
		strSql.append(" WHERE mbr.record_status = 'A'");
		strSql.append(" AND st.record_status = 'A'");
		strSql.append(" AND map.record_status = 'A'");
		strSql.append(" AND isin.record_status = 'A'");
		strSql.append(" AND im.record_status = 'A'");
		strSql.append(" AND im.isin_oid = isin.objid");
		strSql.append(" AND map.isin_mic_oid = im.objid");
		strSql.append(" AND map.mbr_id_oid = mbr.objid");
		strSql.append(" AND isin.det_class_code = ST.SEC_TYPE_CODE");

		if (isin != null && !isin.equals("")) {
			strSql.append(" AND isin.isin = ?");
			spOut.put("PARAMS", index, "-1", isin);
			index++;
		}
		if (mbrId != null && !mbrId.equals("")) {
			strSql.append(" AND mbr.mbr_id = ?");
			spOut.put("PARAMS", index, "-1", mbrId);
			index++;
		}

		if (dateStart != null && !dateStart.equals("") && dateEnd != null && !dateEnd.equals("")) {
			strSql.append(" AND ((");
			strSql.append(" map.start_date >= TO_DATE (?, 'YYYYMMDD')");
			spOut.put("PARAMS", index, "-1", dateStart);
			index++;

			strSql.append(" AND (map.end_date <= TO_DATE (?, 'YYYYMMDD') or map.start_date <= TO_DATE (?, 'YYYYMMDD'))");
			spOut.put("PARAMS", index, "-1", dateEnd);
			index++;
			spOut.put("PARAMS", index, "-1", dateEnd);
			index++;

			strSql.append(" )");

			strSql.append(" OR (map.start_date <= TO_DATE (?, 'YYYYMMDD') and map.end_date is null");
			spOut.put("PARAMS", index, "-1", dateEnd);
			index++;

			strSql.append(" )");

			strSql.append(
					" OR (map.end_date <=  TO_DATE (?, 'YYYYMMDD') and   map.end_date >=  TO_DATE (?, 'YYYYMMDD') and map.end_date is not NULL) ");
			spOut.put("PARAMS", index, "-1", dateEnd);
			index++;
			spOut.put("PARAMS", index, "-1", dateStart);
			index++;

			strSql.append(" )");
		}

		strSql.append(" ORDER BY uye_kodu ASC, giris_guncelleme_tarihi ASC, isin ASC ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
