
package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP363 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String uyeKodu = bagIn.get("UYE_KODU").toString();
		String sicilNo = bagIn.get("SICIL_NO").toString();
		String baslangicTarihi = bagIn.get("BASLANGIC_TARIHI").toString();
		String bitisTarihi = bagIn.get("BITIS_TARIHI").toString();
		String guncellemeTarihi = bagIn.get("GUNCELLEME_TARIHI").toString();
		String islemTarihi = bagIn.get("ISLEM_TARIHI").toString();
		String islemTipi = bagIn.get("ISLEM_TIPI").toString();

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();
		strSql.append("SELECT   A.uye_kodu, A.uye_unvani, A.sicil_no, A.ad_soyad, A.unvan,A.IDARI_SORUMLULUGU_BULUNAN_KISI, ");
		strSql.append("A.neden, A.aciklama, A.baslangic_tarihi, A.bitis_tarihi, A.guncelleme_tarihi, ");
		strSql.append("TO_CHAR (A.islem_tarihi, 'DD/MM/YYYY') islem_tarihi, A.islem_tipi, ");
		strSql.append("A.bildirilen_sicil_no, A.bildirilen_ad_soyad ");
		strSql.append("FROM   (  SELECT   DISTINCT ");
		strSql.append("mem.mbr_id uye_kodu, ");
		strSql.append("mem.title uye_unvani, ");
		strSql.append("decode(inde.responsible,'Y','Evet','N','Hayır') IDARI_SORUMLULUGU_BULUNAN_KISI, ");
		strSql.append("inv.registry_no sicil_no, ");
		strSql.append("inv.first_name || ' ' || inv.last_name ad_soyad, ");
		strSql.append("inde.insider_oid objid, ");
		strSql.append("inde.title unvan, ");
		strSql.append("inde.insider_reason neden, ");
		strSql.append("inde.insider_desc aciklama, ");
		strSql.append("TO_CHAR (inde.process_start_date, 'DD/MM/YYYY') baslangic_tarihi, ");
		strSql.append("TO_CHAR (inde.process_end_date, 'DD/MM/YYYY') bitis_tarihi, ");
		strSql.append("TO_CHAR (inde.process_update_date, 'DD/MM/YYYY') guncelleme_tarihi, ");
		strSql.append("msg.creation_date islem_tarihi, ");
		strSql.append("DECODE (inde.op_stat, ");
		strSql.append("'ON', 'Onay', 'SL', 'Silme Onay', 'GO', 'Güncelleme Onay') islem_tipi, ");
		strSql.append("ind.declared_registry_no bildirilen_sicil_no, ");
		strSql.append("ind.declared_first_name || ' ' || ind.declared_last_name bildirilen_ad_soyad ");
		strSql.append("FROM insider_entries inde, ");
		strSql.append("insiders ind, ");
		strSql.append("members mem, ");
		strSql.append("investors inv, ");
		strSql.append("messages msg ");
		strSql.append("WHERE inde.mbr_id_oid = mem.objid ");
		strSql.append("AND ind.registry_no_oid = inv.objid ");
		strSql.append("AND inde.insider_oid = ind.objid ");
		strSql.append("AND inde.msg_id_oid = msg.objid ");
		strSql.append("AND inde.record_status = 'A' ");
		strSql.append("AND mem.record_status = 'A' ");
		strSql.append("AND inv.record_status = 'A' ");
		strSql.append("AND msg.record_status = 'A' ");
		strSql.append("AND inde.op_stat NOT IN ('GR', 'GN', 'SG', 'IP') ");

		if (!"".equals(uyeKodu)) {
			strSql.append("and mem.mbr_id = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", uyeKodu);
		}

		if (!"".equals(sicilNo)) {
			strSql.append("and inv.registry_no = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", sicilNo);
		}

		if (!"".equals(baslangicTarihi)) {
			strSql.append("and trunc(inde.process_start_date)=to_date(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", baslangicTarihi);
		}

		if (!"".equals(bitisTarihi)) {
			strSql.append("and trunc(inde.process_end_date)=to_date(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bitisTarihi);
		}

		if (!"".equals(guncellemeTarihi)) {
			strSql.append("and trunc(inde.process_update_date)=to_date(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", guncellemeTarihi);
		}

		if (!"".equals(islemTarihi)) {
			strSql.append("and trunc(msg.received_date)=to_date(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemTarihi);
		}

		if (!"".equals(islemTipi)) {
			strSql.append("and inde.op_stat = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemTipi);
		}
		strSql.append("ORDER BY   3,5,12,9,10,11 ");

		strSql.append(") A  ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
