/*
 * Created on 25.Sub.2004
 *
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import java.math.BigDecimal;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Kupur Giris Ekranı
 * 
 * @author ergul
 */
public class TM20AU extends AuroraScreenUI {

	private static final String TM20_PURPOSE = "MENKUL_KIYMET_KUPUR_TANIM";

	/**
	 * Kupur Girisi yapılır, ilgili servis cagırılır Servis AdÄ±: MKK_NEW_KUPUR
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_NEW_KUPUR)
 public static CSBag newKupur(CSBag inBag) throws CSException {
		SP spOut = new SP();
		CSBag outBag = new CSBag();
		SP spMessageRegister = null;
		try {
			// Mesaj kayıt islemi..
			spMessageRegister = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, TM20_PURPOSE);
		}
		catch (KSPException e1) {
			ExceptionHandler.throwCSException(e1);
		}

		// mesajın ms10 a gonderilmesi

		// mesajın kaydından donen bilgilerin kaydedilmesi
		spOut.putAll(spMessageRegister);

		// mesajın islenmesi
		try {

			if (inBag.get("ISIN") == null || inBag.get("ISIN").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Isin alanı boş bırakılamaz");
			if (inBag.get("ILKSERINO") == null || inBag.get("ILKSERINO").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Başlangıç Seri No boş bırakılamaz");
			if (inBag.get("SONSERINO") == null || inBag.get("SONSERINO").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Bitiş Seri No alanı boş bırakılamaz");
			if (inBag.get("TERTIBI") == null || inBag.get("TERTIBI").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Tertip alanı boş bırakılamaz");
			if (inBag.get("KUPUR") == null || inBag.get("KUPUR").toString().trim().equals("") || inBag.get("KUPUR").toString().trim().equals("0.000"))
				ExceptionHandler.throwCSException("Küpür alanı boş bırakılamaz");
			if (inBag.get("KAYDILESMEDURUMU") == null || inBag.get("KAYDILESMEDURUMU").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Kaydileşme Durumu boş bırakılamaz");

			if (inBag.get("EKTANIMKODU") == null || inBag.get("EKTANIMKODU").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Ek Tanım boş bırakılamaz");
			if (inBag.get("SONSERINO") == null || inBag.get("SONSERINO").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Bitiş Seri No alanı boş bırakılamaz");
			if (inBag.get("HAMILMINAMILMI") == null || inBag.get("HAMILMINAMILMI").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Nama/Hamiline alanı boş bırakılamaz");
			if (inBag.get("TEMETTUKUPONNO") == null || inBag.get("TEMETTUKUPONNO").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Temettü Kupon no alanı boş bırakılamaz");
			if (inBag.get("IPTALDURUMU") == null || inBag.get("IPTALDURUMU").toString().trim().equals(""))
				ExceptionHandler.throwCSException("İptal Durumu boş bırakılamaz");

			if (inBag.get("IMHADURUMU") == null || inBag.get("IMHADURUMU").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Imha Durumu boş bırakılamaz");
			if (inBag.get("SPKKAYITDURUMU") == null || inBag.get("SPKKAYITDURUMU").toString().trim().equals(""))
				ExceptionHandler.throwCSException("SPK Kayıt Durumu boş bırakılamaz");
			if (inBag.get("OPPOSEDURUMU") == null || inBag.get("OPPOSEDURUMU").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Kıymet Durumu alanı boş bırakılamaz");
			if (inBag.get("PARABIRIMI") == null || inBag.get("PARABIRIMI").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Döviz Kodu alanı boş bırakılamaz");
			if (inBag.get("RUCHANKUPONNO") == null || inBag.get("RUCHANKUPONNO").toString().trim().equals(""))
				ExceptionHandler.throwCSException("Rüchan Kupon no alanı boş bırakılamaz");

			if (inBag.get("EKTANIMKODU").toString().trim().equals("K") || inBag.get("EKTANIMKODU").toString().trim().equals("X"))
				ExceptionHandler.throwCSException("Ek Tanım Kodu K ve X girilemez.");

			spOut.put("ISIN", inBag.get("ISIN").toString());
			spOut.put("EKTANIMKODU", inBag.get("EKTANIMKODU").toString());
			spOut.put("ILKSERINO", inBag.get("ILKSERINO").toString());
			spOut.put("SONSERINO", inBag.get("SONSERINO").toString());
			spOut.put("TERTIBI", inBag.get("TERTIBI").toString());
			if (inBag.existsBagKey("TERTIPGRUBU") && inBag.get("TERTIPGRUBU") != null) {
				spOut.put("TERTIPGRUBU", inBag.get("TERTIPGRUBU").toString());
			}
			spOut.put("KUPUR", inBag.get("KUPUR").toString());
			spOut.put("ADET", inBag.get("ADET").toString());
			spOut.put("HAMILMINAMILMI", inBag.get("HAMILMINAMILMI").toString());
			spOut.put("TEMETTUKUPONNO", inBag.get("TEMETTUKUPONNO").toString());
			spOut.put("RUCHANKUPONNO", inBag.get("RUCHANKUPONNO").toString());
			spOut.put("IPTALDURUMU", inBag.get("IPTALDURUMU").toString());
			spOut.put("IMHADURUMU", inBag.get("IMHADURUMU").toString());
			spOut.put("KAYDILESMEDURUMU", inBag.get("KAYDILESMEDURUMU").toString());
			spOut.put("SPKKAYITDURUMU", inBag.get("SPKKAYITDURUMU").toString());
			spOut.put("OPPOSEDURUMU", inBag.get("OPPOSEDURUMU").toString());
			spOut.put("PARABIRIMI", inBag.get("PARABIRIMI").toString());
			spOut.put("NOMINAL", inBag.get("NOMINAL").toString());
			// spin.put("ORDER_INDEX", 0);
			spOut.setServiceName(MksServiceEnum.SECURITIES_NEW_KUPUR);
			SP sp = ServiceExecuter.execute(spOut);

			outBag.put("REF_NO", sp.getAsString("REF_NO"));
			createScreenMessage(outBag, "Mesajınız " + spOut.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmistir.");
			

			// SecuritiesMyUtil.call_NOTIFICATION(spOut, "1",
			// ErrorConstants._0000_errorCode,
			// KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (KSPException e) {
			handleException(e);
		}

		createScreenMessage(outBag, "Isleminiz basarıyla gerceklestirildi");
		

		return outBag;
	}

	/**
	 * NOMINAL HESABI YAPAR: YTL ise (kupur * adet)/1000000 , TL ise kupur * adet Servis Adı: NOMINAL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.NOMINAL, messagePurpose = AuroraPurposeEnum.PURPOSE_NOMINAL)
 public static CSBag nominal(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String paraBirimi = inBag.get("PARABIRIMI").toString();
			BigDecimal nominal = new BigDecimal("0").setScale(6);
			if (paraBirimi.equals("TRL")) // TL
			{
				BigDecimal nom = (inBag.get("ADET").toBigDecimal().multiply(inBag.get("KUPUR").toBigDecimal()).setScale(3));
				nominal = normalize(nom.divide(new BigDecimal("1000000").setScale(3), BigDecimal.ROUND_HALF_DOWN));
				// nominal = normalize(nom.divide(new
				// BigDecimal("1000000").setScale(3), BigDecimal.ROUND_DOWN));
			}

			if (paraBirimi.equals("TRY")) // YTL
			{
				nominal = (inBag.get("ADET").toBigDecimal().multiply(inBag.get("KUPUR").toBigDecimal()));
			}
			outBag.put("NOMINAL", nominal.setScale(3, BigDecimal.ROUND_HALF_DOWN).toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static BigDecimal normalize(BigDecimal bd) {
		while (true) {
			try {
				bd = bd.setScale(bd.scale() - 1);
			}
			catch (ArithmeticException e) {
				return bd;
			}
		}

	}
}
