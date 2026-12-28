package tr.com.mkk.ksp.rightusing.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author yyilmaz
 *
 */

public class RP319 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		String talepSahibiUyeKodu = bagIn.get("TALEP_SAHIBI_UYE_KODU").toString();
		String hesapNo = bagIn.get("HESAP_NO").toString();
		String talepNo = bagIn.get("TALEP_NO").toString();
		String islemTipi = bagIn.get("ISLEM_TIPI").toString();
		String islemTarihi = bagIn.get("ISLEM_TARIHI").toString();
		String takasTarihi = bagIn.get("TAKAS_TARIHI").toString();
		String hisseISIN = bagIn.get("HISSE_ISIN").toString();
		String talepTuru = bagIn.get("TALEP_TURU").toString();
		String talepIletilenUyeKodu = bagIn.get("TALEP_ILETILEN_UYE_KODU").toString();
		String karsiMusteriNo = bagIn.get("KARSI_MUSTERI_NO_VEYA_ISMI").toString();
		String kaydinOlusmaTarihi = bagIn.get("KAYIT_OLUSTURMA_TARIHI").toString();
		String durumKodu = bagIn.get("DURUM_KODU").toString();
		String kayitDurumu = bagIn.get("KAYIT_DURUMU").toString();

		StringBuilder strSql = new StringBuilder();
		strSql.append("/**RP319 Üyeler Arası Hak Kullanım Kaynaklı Talep Raporu*/");
		strSql.append("SELECT ");
		strSql.append("l.request_no TALEP_NO, ");
		strSql.append("M1.MBR_ID TALEP_SAHIBI_UYE_KODU,M1.TITLE TALEP_SAHIBI_UYE_UNVANI, ");
		strSql.append("AIM.MBR_ACC_NO HESAP_NO, ");
		strSql.append("l.tax_id TAX_ID, ");
		strSql.append("DECODE(l.trans_type,'PARALI','Paralı Alış/Satış','PARASIZ','Parasız Alış/Satış','YOK','Yok','') ISLEM_TIPI, ");
		strSql.append("TO_CHAR(l.trans_date,'DD/MM/YYYY') ISLEM_TARIHI, ");
		strSql.append("TO_CHAR(l.exc_date,'DD/MM/YYYY') TAKAS_TARIHI, ");
		strSql.append("I.ISIN HISSE_ISIN,l.trans_amount ISLEM_MIKTARI,l.trans_tl_amount ISLEM_TL_TUTARI, ");
		strSql.append(
				"DECODE(l.request_type,'SERMAYE_ARTISI','Bedelli-Bedelsiz Sermaye Artışı','SERMAYE_AZALTIM','Sermaye Azaltımı','TEMETTU','Temettü','SIRKET_BIRLESME','Şirket Birleşmesi','DONUSUM_YENI','Dönüşüm(Yeni)','DONUSUM_MAKBUZ','Dönüşüm(Makbuz)','DIGER','Diğer','') TALEP_TURU, ");
		strSql.append("l.REQUEST_AMOUNT TALEP_MIKTARI, ");
		strSql.append("M2.MBR_ID TALEP_ILETILEN_UYE_KODU,M2.TITLE TALEP_ILETILEN_UYE_UNVANI, ");
		strSql.append("l.customer_no KARSI_MUSTERI_NO_VEYA_ISMI,l.customer_ref MUSTERI_REFERANSI, ");
		strSql.append("REPLACE (l.note, CHR(13) || CHR (10) , ' ') AS ACIKLAMA, ");
		strSql.append(
				"DECODE(l.op_stat,'GR','Giriş','ON','Onay','IP','İptal','CL','Çalışılıyor','TMG','Tamamlandı Giriş','TMO','Tamamlandı Onay','IAG','İade Giriş','IAO','İade Onay','KPG','Kapatma Giriş','KPO','Kapatma Onay','') DURUM_KODU, ");

		if (!kayitDurumu.equals("A")) {
			strSql.append("DECODE ((SELECT MAX (TO_CHAR(log2.gen_date,'YYYYMMDD') || log2.gen_time) ");
			strSql.append("FROM mbr_transmissions_logs log2 ");
			strSql.append("WHERE log2.mbr_trans_oid = l.mbr_trans_oid ");
			strSql.append("AND log2.request_no = l.request_no ");
			strSql.append("AND log2.record_status = 'A'), ");
			strSql.append("(TO_CHAR (l.gen_date, 'YYYYMMDD') || l.gen_time ");
			strSql.append("), 'Aktif','Pasif' ");
			strSql.append(") KAYIT_DURUMU, ");
		}
		else if (kayitDurumu.equals("A")) {
			strSql.append("'Aktif' KAYIT_DURUMU, ");
		}

		strSql.append("TO_CHAR(l.gen_date,'DD/MM/YYYY') KAYIT_OLUSTURMA_TARIHI, ");
		strSql.append("to_char(TO_DATE(l.gen_time,'HH24MISS'),'HH24:MI:SS') KAYIT_OLUSTURMA_SAATI ");

		strSql.append("FROM ");
		if (kayitDurumu.equals("A")) {
			strSql.append("MBR_TRANSMISSIONS l, ");
		}
		else if (!kayitDurumu.equals("A")) {
			strSql.append("MBR_TRANSMISSIONS_LOGS l,");
		}
		strSql.append("MEMBERS m1,MEMBERS m2,ACCS_IN_MBRS aim,ISINS_MICS im,ISINS i ");
		strSql.append("WHERE ");
		strSql.append("l.sdr_mbr_id_oıd=M1.OBJID ");
		strSql.append("and l.rcv_mbr_id_oid=M2.OBJID ");
		strSql.append("and l.sdr_csd_acc_id_oid=AIM.CSD_ACC_ID_OID ");
		strSql.append("and l.isin_mic_oid=im.objid ");
		strSql.append("and IM.ISIN_OID =i.objid ");
		strSql.append("and l.record_status='A' ");
		strSql.append("and m1.RECORD_STATUS='A' and M2.RECORD_STATUS='A' ");
		strSql.append("and AIM.RECORD_STATUS='A' ");
		strSql.append("and IM.RECORD_STATUS='A' ");
		strSql.append("and I.RECORD_STATUS='A' ");

		if (!StringUtils.isEmpty(talepSahibiUyeKodu)) {
			strSql.append(" AND M1.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", talepSahibiUyeKodu);

		}

		if (!StringUtils.isEmpty(hesapNo)) {
			strSql.append(" AND AIM.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", index++, "-1", hesapNo);
		}

		if (!StringUtils.isEmpty(talepNo)) {
			strSql.append(" AND l.request_no = ? ");
			spOut.put("PARAMS", index++, "-1", talepNo);
		}

		if (!StringUtils.isEmpty(islemTipi)) {
			strSql.append(" AND l.trans_type = ? ");
			spOut.put("PARAMS", index++, "-1", islemTipi);
		}

		if (!StringUtils.isEmpty(islemTarihi)) {
			strSql.append(" AND l.trans_date  = TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", islemTarihi);
		}

		if (!StringUtils.isEmpty(takasTarihi)) {
			strSql.append(" AND l.exc_date  = TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", takasTarihi);
		}

		if (!StringUtils.isEmpty(hisseISIN)) {
			strSql.append(" AND I.ISIN = ? ");
			spOut.put("PARAMS", index++, "-1", hisseISIN);
		}

		if (!StringUtils.isEmpty(talepTuru)) {
			strSql.append(" AND l.request_type = ? ");
			spOut.put("PARAMS", index++, "-1", talepTuru);

		}
		if (!StringUtils.isEmpty(talepIletilenUyeKodu)) {

			strSql.append(" AND M2.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", talepIletilenUyeKodu);
		}

		if (!StringUtils.isEmpty(karsiMusteriNo)) {

			strSql.append(" AND UPPER(l.customer_no) LIKE UPPER(?) ");
			spOut.put("PARAMS", index++, "-1", "%" + karsiMusteriNo + "%");
		}

		if (!StringUtils.isEmpty(kaydinOlusmaTarihi)) {
			strSql.append(" AND TRUNC(l.gen_date) = TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", kaydinOlusmaTarihi);

		}

		if (!StringUtils.isEmpty(durumKodu)) {
			strSql.append(" AND l.op_stat = ? ");
			spOut.put("PARAMS", index++, "-1", durumKodu);
		}

		strSql.append("ORDER BY l.request_no,l.gen_date desc,l.gen_time desc ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}
}
