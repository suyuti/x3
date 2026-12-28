
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP362 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String uyeKodu = bagIn.get("UYE_KODU").toString();
		String sicilNo = bagIn.get("SICIL_NO").toString();
		String baslangicTarihi = bagIn.get("BASLANGIC_TARIHI").toString();
		String bitisTarihi = bagIn.get("BITIS_TARIHI").toString();

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		strSql.append("select /* RP362 İçsel Bilgilere Erişimi Olanlar Bilgi*/ ");
		strSql.append("mem.mbr_id uye_kodu, ");
		strSql.append("mem.title uye_unvani, ");
		strSql.append("inv.mernis tc_kimlik_no, ");
		strSql.append("inv.registry_no sicil_no, ");
		strSql.append("inv.first_name || ' ' || inv.last_name ad_soyad, ");
		strSql.append("ind.title unvan, ");
		strSql.append("decode(ind.responsible,'Y','Evet','N','Hayır') IDARI_SORUMLULUGU_BULUNAN_KISI , ");
		strSql.append("ind.insider_reason neden, ");
		strSql.append("to_char(ind.process_start_date, 'DD/MM/YYYY') baslangic_tarihi, ");
		strSql.append("to_char(ind.process_end_date, 'DD/MM/YYYY') bitis_tarihi, ");
		strSql.append("to_char(ind.process_update_date, 'DD/MM/YYYY') guncelleme_tarihi ");
		strSql.append("from insiders ind, members mem, investors inv ");
		strSql.append("where ind.mbr_id_oid=mem.objid ");
		strSql.append("and ind.registry_no_oid=inv.objid ");
		strSql.append("and ind.record_status='A' ");
		strSql.append("and mem.record_status='A' ");
		strSql.append("and inv.record_status='A' ");

		if (!"".equals(uyeKodu)) {
			strSql.append("and mem.mbr_id = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", uyeKodu);
		}

		if (!"".equals(sicilNo)) {
			strSql.append("and inv.registry_no = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sicilNo);
		}

		if (!"".equals(baslangicTarihi)) {
			strSql.append("and trunc(ind.process_start_date)=to_date(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", baslangicTarihi);
		}

		if (!"".equals(bitisTarihi)) {
			strSql.append("and trunc(ind.process_end_date)=to_date(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bitisTarihi);
		}

		strSql.append("order by sicil_no, baslangic_tarihi ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
