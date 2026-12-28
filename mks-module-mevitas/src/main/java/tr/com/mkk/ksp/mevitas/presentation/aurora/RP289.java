
package tr.com.mkk.ksp.mevitas.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP289 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		// Sorgu ekran icin yapiliyorsa bosuna tum kayitlari getirmesin
		// Zip icin isteniyorsa tuım kayitlari getirmeli.
		// final String FROM_SCREEN = "0";

		String uyeKodu = bagIn.get("UYE_KODU").toString();
		String raporKonusu = bagIn.get("RAPOR_KONUSU").toString();
		String kullaniciKodu = bagIn.get("KULLANICI_KODU").toString();
		String startDate = bagIn.get("TARIH1").toString();
		String endDate = bagIn.get("TARIH2").toString();
		String iletimDurumu = bagIn.get("ILETIM_DURUMU").toString();
		String dizin = bagIn.get("DIZIN").toString();
		int index = 0;
		SP spOut = new SP();

		StringBuilder strSql = new StringBuilder();

		strSql.append("SELECT mur.report_id rapor_iletim_no, ");
		strSql.append("decode(mur.op_stat,'GR','Giriş','ON','Onay','IP','İptal') iletim_durumu, ");
		strSql.append("(m.mbr_id||'-'||m.TITLE) gonderilen_uye, mf.folder_name dizin, ");
		strSql.append("mur.report_title rapor_konusu, (mu1.mbr_usercode||' '||mu1.FIRST_NAME||' '||mu1.LAST_NAME) giris_yapan_kullanici, ");
		strSql.append(
				"(mu2.mbr_usercode||' '||mu2.FIRST_NAME||' '||mu2.LAST_NAME) onaylayan_kullanici,TO_CHAR (mur.entrance_date,'dd/MM/yyyy hh24:mi:ss') giris_tarihi, ");
		strSql.append("TO_CHAR (mur.approval_date,'dd/MM/yyyy hh24:mi:ss') onay_tarihi ");
		strSql.append("FROM mevitas_unsolicited_reports mur, ");
		strSql.append("members m, ");
		strSql.append("member_folders mf, ");
		strSql.append("mbr_users mu1, ");
		strSql.append("mbr_users mu2 ");
		strSql.append("WHERE mur.RECORD_STATUS='A' ");
		strSql.append("AND m.RECORD_STATUS='A' ");
		strSql.append("AND mf.RECORD_STATUS='A' ");
		strSql.append("AND mu1.RECORD_STATUS='A' ");
		strSql.append("AND mu2.RECORD_STATUS (+)='A' ");
		strSql.append("AND m.objid = mur.mbr_id_oid ");
		strSql.append("AND mur.folder_id_oid = mf.objid ");
		strSql.append("AND mur.ent_usercode_oid = mu1.objid ");
		strSql.append("AND mur.app_usercode_oid = mu2.objid(+) ");

		if (!uyeKodu.equals("")) {
			strSql.append("AND M.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", uyeKodu);
		}
		if (!raporKonusu.equals("")) {
			strSql.append("AND mur.report_title like ? ");
			spOut.put("PARAMS", index++, "-1", raporKonusu + "%");
		}
		if (!kullaniciKodu.equals("")) {
			strSql.append("AND mu2.mbr_usercode = ? ");
			spOut.put("PARAMS", index++, "-1", kullaniciKodu);
		}
		if (!(("".equals(startDate)) && ("".equals(endDate)))) {
			strSql.append("AND ((TRUNC(mur.approval_date) BETWEEN TO_DATE(? ,'YYYYMMDD') AND TO_DATE(? ,'YYYYMMDD')))  ");
			spOut.put("PARAMS", index++, "-1", startDate);
			spOut.put("PARAMS", index++, "-1", endDate);

		}
		if (!iletimDurumu.equals("")) {
			strSql.append("AND mur.op_stat like ? ");
			spOut.put("PARAMS", index++, "-1", iletimDurumu);
		}
		if (!dizin.equals("")) {
			strSql.append("AND mf.folder_name = ? ");
			spOut.put("PARAMS", index++, "-1", dizin);
		}

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}
