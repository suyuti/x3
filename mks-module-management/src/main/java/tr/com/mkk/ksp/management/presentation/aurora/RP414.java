package tr.com.mkk.ksp.management.presentation.aurora;

import java.time.LocalDate;
import java.time.Period;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class RP414 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		String uyeKodu = bagIn.existsBagKey("UYE_KODU") ? bagIn.get("UYE_KODU").toString() : "";
		String mesajDurumu = bagIn.existsBagKey("MESAJ_DURUMU") ? bagIn.get("MESAJ_DURUMU").toString() : "";
		String baslangicTarihi = bagIn.existsBagKey("BASLANGIC_TARIHI") ? bagIn.get("BASLANGIC_TARIHI").toString() : "";
		String bitisTarihi = bagIn.existsBagKey("BITIS_TARIHI") ? bagIn.get("BITIS_TARIHI").toString() : "";

		if (StringUtils.isEmpty(baslangicTarihi))
			ExceptionHandler.throwCSException("Başlangıç Tarihi girilmelidir.");
		if (StringUtils.isEmpty(bitisTarihi))
			ExceptionHandler.throwCSException("Bitiş Tarihi girilmelidir.");
		if ((!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(baslangicTarihi), MKKDateTimeUtil.addDays(new MKKDateTime(bitisTarihi), 1))))
			ExceptionHandler.throwCSException("Başlangıç tarihi bitiş tarihinden küçük olmalıdır.");

		Period period = Period.between(LocalDate.parse(MKKDateTimeUtil.formatAsMKKDateDash(new MKKDateTime(baslangicTarihi).getTime())),
		        LocalDate.parse(MKKDateTimeUtil.formatAsMKKDateDash(new MKKDateTime().getTime())));
		int mounth = period.getMonths();

		int days = period.getDays();
		if (mounth == 2)
			mounth = days != 0 ? (mounth + 1) : mounth;
		if (mounth > 2)
			ExceptionHandler.throwCSException("Başlangıç Tarihi en fazla Güncel Tarih - 2 Ay girilebilir");


		StringBuilder strSql = new StringBuilder();
		SP spOut = new SP();

		strSql.append("SELECT /*RP414 Gönderilen Online Entegrasyon Mesajları Durum Sorgulama Raporu*/ ");

		strSql.append(" TO_CHAR (OI.PROCESS_DATE, 'DD/MM/YYYY') TARIH, ");
		strSql.append(" OI.MEMBER_CODE UYE_KODU, ");
		strSql.append(" OI.SERVICE_NAME SERVIS_ADI, ");
		strSql.append(" DECODE (NVL (OI.MESSAGE_ID, '0'), '0', 'Hatalı', 'Hatasız') MESAJ_DURUMU, ");
		strSql.append(" OI.SENDER_REF GONDEREN_REFERANS_NO ");

		strSql.append(" FROM OI_MESSAGES OI ");
		strSql.append(" WHERE ");
		strSql.append(" OI.RECORD_STATUS='A' ");

		if (StringUtils.isNotBlank(uyeKodu)) {
			strSql.append("AND OI.MEMBER_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", uyeKodu);
		}

		if (StringUtils.equals(mesajDurumu, KSPConstants.HATALI))
			strSql.append("AND   OI.MESSAGE_ID IS  NULL ");

		else if (StringUtils.equals(mesajDurumu, KSPConstants.HATASIZ))
			strSql.append("AND   OI.MESSAGE_ID IS NOT  NULL ");

		if (StringUtils.isNotBlank(baslangicTarihi) && StringUtils.isNotBlank(bitisTarihi)) {
			strSql.append("AND OI.PROCESS_DATE BETWEEN  TO_DATE (?, 'YYYYMMDD') AND   TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", baslangicTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bitisTarihi);
		}

		strSql.append(" ORDER BY TARIH ,UYE_KODU,SERVIS_ADI,MESAJ_DURUMU,GONDEREN_REFERANS_NO ");
		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
