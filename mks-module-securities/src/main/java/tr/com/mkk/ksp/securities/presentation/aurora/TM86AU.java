package tr.com.mkk.ksp.securities.presentation.aurora;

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
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

public class TM86AU extends AuroraScreenUI {

	/*
	 * inBag STRIP_UST_ISIN ISLEM_TURU UYE_KODU HESAP_NO
	 * 
	 * outBag: TABLE
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM86_LISTELE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM86_LISTELE)
 public static CSBag listele(CSBag inBag) throws CSException {

		String uyeKodu = inBag.get("UYE_KODU").toString();
		if (uyeKodu.equals(""))
			ExceptionHandler.throwCSException("Üye kodu zorunludur!");

		String islemTuru = inBag.get("ISLEM_TURU").toString();
		if (!islemTuru.equals("A") && !islemTuru.equals("B"))
			ExceptionHandler.throwCSException("İşlem türü seçiniz!");

		CSBag outBag = null;
		try {

			SP sp = new SP();
			sp.setServiceName(MksServiceEnum.SECURITIES_TM86_STRIPED_OST_REQUESTS_LIST);
			sp.put("STRIP_UST_ISIN", inBag.get("STRIP_UST_ISIN").toString());
			sp.put("ISLEM_TURU", inBag.get("ISLEM_TURU").toString());
			sp.put("UYE_KODU", inBag.get("UYE_KODU").toString());
			sp.put("HESAP_NO", inBag.get("HESAP_NO").toString());
			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute((sp)));

		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM86_ONAYLA)
 public static CSBag onayla(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();

		boolean acceptableRecord = false, errorMessage = false;
		String screenMessage = "";

		try {

			/*
			 * YETKI VE MESAJ
			 */
			{
				String purpose = "";
				if ("A".equals(inBag.get("ISLEM_TURU").toString()))
					purpose = SecuritiesConstants.PURPOSE_APPROVE_STRIPED_OST_DECOMPOSITION;
				else if ("B".equals(inBag.get("ISLEM_TURU").toString()))
					purpose = SecuritiesConstants.PURPOSE_APPROVE_STRIPED_OST_JOINING;

				/** Mesajlaşma işlemi yapılıyor */
				sp = sp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose));
			}

			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			StringBuilder sb = new StringBuilder("");
			/*
			 * TABLODAKI SATIRLARI ISLE
			 */
			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {

				/** Geçerli satırlar için işlemler yapılıyor. **/
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1") && (rowCount > i)) {

					/** ilgili kayit ile servisi cagir **/
					acceptableRecord = true;
					try {
						sp.setServiceName(MksServiceEnum.SECURITIES_TM86_STRIPED_OST_REQUESTS_APPROVE);

						sp.put("HESAP", inBag.get("TABLE", i, "HESAP").toString());
						sp.put("MIC", inBag.get("TABLE", i, "MIC").toString());
						sp.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						sp.put("EKTANIM", inBag.get("TABLE", i, "EKTANIM").toString());
						sp.put("ISLEMADEDI", inBag.get("TABLE", i, "ISLEMADEDI").toString());
						sp.put("ISLEM_TURU", inBag.get("ISLEM_TURU").toString());
						sp.put("SIO_OID", inBag.get("TABLE", i, "SIO_OID").toString());

						ServiceExecuter.execute(sp);
					}
					catch (Exception cse) {

						/**
						 * İşlenmekte olan satırlardan kaynaklanan hatalar ekran mesajına append edilir.
						 */
						sb.append(String.valueOf(i + 1)
								+ ". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:"
								+ cse.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			} /** İşlenmiş kayıtlar için olumlu cevap dönülür */
			screenMessage = sb.toString();
			if (acceptableRecord)
				screenMessage = "İşleminiz " + sp.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir." + "\n"
						+ screenMessage;
			/** Hiç Bir Kayıt işlenememişse */
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");
		}
		catch (Exception cse) {
			/** Satırlardan kaynaklanmayan hatalar buradan fırlatılır. */
			ExceptionHandler.throwCSException(cse);
		}
		/** İşlemler sonucu oluşan çıktı mesajı ekrana gönderilir. */
		if (!errorMessage) {
			/** Hiç hatalı mesaj yoksa info message popup çıkar. */
			createScreenMessage(outBag, screenMessage);
		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return outBag;

	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM86_IPTAL)
 public static CSBag iptal(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP sp = new SP();

		boolean acceptableRecord = false, errorMessage = false;
		String screenMessage = "";

		try {
			String purpose = "";
			if ("A".equals(inBag.get("ISLEM_TURU").toString()))
				purpose = SecuritiesConstants.PURPOSE_CANCEL_STRIPED_OST_DECOMPOSITION;
			else if ("B".equals(inBag.get("ISLEM_TURU").toString()))
				purpose = SecuritiesConstants.PURPOSE_CANCEL_STRIPED_OST_JOINING;

			/** Mesajlaşma işlemi yapılıyor */
			sp = sp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose));

			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			StringBuilder sb = new StringBuilder("");

			// tabloda don
			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {

				/** Geçerli satırlar için işlemler yapılıyor. **/
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1") && (rowCount > i)) {

					/* ilgili oid ile servisi cagir */
					acceptableRecord = true;
					try {
						sp.setServiceName(MksServiceEnum.SECURITIES_TM86_STRIPED_OST_REQUESTS_CANCEL);
						sp.put("SIO_OID", inBag.get("TABLE", i, "SIO_OID").toString());

						ServiceExecuter.execute(sp);
					}
					catch (Exception cse) {

						/**
						 * İşlenmekte olan satırlardan kaynaklanan hatalar ekran mesajına append edilir.
						 */
						sb.append(String.valueOf(i + 1)
								+ ". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:"
								+ cse.getLocalizedMessage() + "\n");
						errorMessage = true;
					}
				}
			}
			screenMessage = sb.toString();
			/** İşlenmiş kayıtlar için olumlu cevap dönülür */
			if (acceptableRecord)
				screenMessage = "İşleminiz " + sp.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir." + "\n"
						+ screenMessage;
			/** Hiç Bir Kayıt işlenememişse */
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");

		}
		catch (Exception cse) {
			/** Satırlardan kaynaklanmayan hatalar buradan fırlatılır. */
			ExceptionHandler.throwCSException(cse);
		}
		/** İşlemler sonucu oluşan çıktı mesajı ekrana gönderilir. */
		if (!errorMessage) {
			/** Hiç hatalı mesaj yoksa info message popup çıkar. */
			createScreenMessage(outBag, screenMessage);
		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return outBag;

	}

}
