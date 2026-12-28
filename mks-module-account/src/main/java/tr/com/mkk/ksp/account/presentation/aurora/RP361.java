
package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP361 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String kimlikBildirimTarihi1 = bagIn.get("KIMLIK_BILDIRIM_TARIHI1").toString();
		String kimlikBildirimTarihi2 = bagIn.get("KIMLIK_BILDIRIM_TARIHI2").toString();
		String uyeKodu = bagIn.get("UYE_KODU").toString();
		String tcknYkn = bagIn.get("TCKN_YKN").toString();
		String vergiNo = bagIn.get("VERGI_NO").toString();
		String ad = bagIn.get("AD").toString();
		String soyad = bagIn.get("SOYAD").toString();
		String unvan = bagIn.get("UNVAN").toString();
		String dogumTarihi = bagIn.get("DOGUM_TARIHI").toString();
		String durumKodu = bagIn.get("DURUM_KODU").toString();
		String mesajID = bagIn.get("MESAJ_ID").toString();

		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		strSql.append("select /* RP361 Hesaptan Bağımsız Kimlik İletim Durum Raporu*/ ");
		strSql.append("mem.mbr_id uye_kodu, ");
		strSql.append("inv.registry_no sicil_no, ");
		strSql.append("wa.mernis tckn_ykn, ");
		strSql.append("wa.tax_no vergi_no, ");
		strSql.append("wa.first_name || ' ' || wa.last_name || ' ' || wa.title ad_soyad_unvan, ");
		strSql.append("to_char(wa.birth_date, 'DD/MM/YYYY') dogum_tarihi, ");
		strSql.append("to_char(wa.match_date, 'DD/MM/YYYY HH24:MI:SS') kimlik_bildirim_tarihi, ");
		strSql.append("decode(wa.op_stat, 'GR', 'Giriş', 'ON', 'Onay', 'DZ', 'Düzeltme', 'OK', 'Yaratılan Kimlik' ) durum_kodu, ");
		strSql.append("wa.inv_stat kimlik_statu, ");
		strSql.append("wa.maliye_stat maliye_statu, ");
		strSql.append("wa.mernis_stat_reason hata_nedeni, ");
		strSql.append("wa.online_check online_kontrol ");
		strSql.append("from temp_inv_without_account wa, members mem, investors inv ");

		if (!"".equals(bagIn.get("MESAJ_ID").toString())) {
			strSql.append(", messages msg ");
		}

		strSql.append("where wa.mbr_id_oid=mem.objid ");
		strSql.append("and inv.objid(+)=wa.reg_no_oid ");
		strSql.append("and wa.record_status='A' ");
		strSql.append("and mem.record_status='A' ");
		strSql.append("and wa.op_stat!='IP' ");
		strSql.append("and wa.op_stat!='GN' ");

		if (!"".equals(mesajID)) {
			strSql.append("and wa.entry_msg_id_oid=msg.objid ");
			strSql.append("and msg.record_status='A' ");
			strSql.append("and msg.message_id= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mesajID);
		}

		if (!StringUtils.isEmpty(kimlikBildirimTarihi1) && !StringUtils.isEmpty(kimlikBildirimTarihi2)) {
			strSql.append("and trunc(wa.match_date) between  to_date(?,'YYYYMMDD') and to_date(?,'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kimlikBildirimTarihi1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", kimlikBildirimTarihi2);
		}

		if (!"".equals(uyeKodu)) {
			strSql.append("and mem.mbr_id = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", uyeKodu);
		}

		if (!"".equals(tcknYkn)) {
			strSql.append("and wa.mernis = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", tcknYkn);
		}

		if (!"".equals(vergiNo)) {
			strSql.append("and wa.tax_no = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", vergiNo);
		}

		if (!"".equals(ad)) {
			strSql.append("and wa.first_name = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ad);
		}

		if (!"".equals(soyad)) {
			strSql.append("and wa.last_name = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", soyad);
		}

		if (!"".equals(unvan)) {
			strSql.append("and wa.title = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", unvan);
		}

		if (!"".equals(dogumTarihi)) {
			strSql.append("and trunc(wa.birth_date) = to_date(?,'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dogumTarihi);
		}

		if (!"".equals(durumKodu)) {
			strSql.append("and wa.op_stat = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", durumKodu);
		}

		strSql.append("order by 7 desc ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

	@AuroraService(serviceName = AuroraServiceEnum.RPT_RP361_VALIDATE_DATE, messagePurpose = AuroraPurposeEnum.PURPOSE_RPT_RP361_VALIDATE_DATE)
 public static CSBag validateRP361Date(CSBag bagIn) throws CSException {
		String date1 = bagIn.get("KIMLIK_BILDIRIM_TARIHI1").toString();
		String date2 = bagIn.get("KIMLIK_BILDIRIM_TARIHI2").toString();

		MKKDateTime mkkDate1 = null;
		MKKDateTime mkkDate2 = null;

		try {
			if (!"".equals(date1))
				mkkDate1 = new MKKDateTime(date1);
			if (!"".equals(date2))
				mkkDate2 = new MKKDateTime(date2);

			// ilk tarih boş ikincisi değil
			if (null == mkkDate1) {
				if (null != mkkDate2) {
					ExceptionHandler.throwCSException("İkinci tarih girildi ise ilk tarihinde girilmesi gerekmektedir.");
				}
			}
			// iki tarih birden girildi limite göre kontrol yapılıyor
			if (null != mkkDate1) {
				if (null != mkkDate2) {
					if (MKKDateTimeUtil.isBeforeDate(mkkDate2, mkkDate1))
						ExceptionHandler.throwCSException(
								"İlk Tarih değeri İkinci Tarihten küçük olmalıdır.");
				}
			}
			// ilk tarih dolu ikincisi değil
			if (null != mkkDate1) {
				if (null == mkkDate2) {
					ExceptionHandler.throwCSException("İlk tarih girildi ise ikinci tarihinde girilmesi gerekmektedir.");
				}
			}

		}
		catch (KSPException parseEx) {
			ExceptionHandler.throwCSException("Lütfen geçerli bir tarih giriniz.");
		}
		CSBag outBag = new CSBag();
		return outBag;

	}

}
