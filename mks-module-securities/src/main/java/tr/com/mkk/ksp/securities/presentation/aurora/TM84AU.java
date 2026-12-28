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
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

public class TM84AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM84_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM84_GET_LIST)
 public static CSBag getList(CSBag inBag) throws CSException {

		String uyeKodu = inBag.get("UYE_KODU").toString();
		if (uyeKodu.equals(""))
			ExceptionHandler.throwCSException("Üye kodu zorunludur!");

		String islemTuru = inBag.get("ISLEM_TURU").toString();
		if (!islemTuru.equals("A") && !islemTuru.equals("B"))
			ExceptionHandler.throwCSException("İşlem türü seçiniz!");

		CSBag outBag = null;
		try {

			SP sp = new SP();

			sp.setServiceName(MksServiceEnum.SECURITIES_TM84_GET_LIST);

			sp.put("STRIP_UST_ISIN", inBag.get("STRIP_UST_ISIN").toString());
			sp.put("ISLEM_TURU", islemTuru);
			sp.put("UYE_KODU", uyeKodu);
			sp.put("HESAP_NO", inBag.get("HESAP_NO").toString());
			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));

		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}
		return outBag;
	}

	// {EKTANIM,ISIN,MIC,ISLEM_TURU,UYE_KODU,ACC_OID,MSG_OID,ISLEM_ADEDI}
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM84_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP sp = new SP();

		boolean acceptableRecord = false, errorMessage = false;
		String screenMessage = "";

		try {
			{
				String purpose = "";
				if ("A".equals(inBag.get("ISLEM_TURU").toString()))
					purpose = SecuritiesConstants.PURPOSE_STRIPED_OST_DECOMPOSITION_ENTRY;
				else if ("B".equals(inBag.get("ISLEM_TURU").toString()))
					purpose = SecuritiesConstants.PURPOSE_STRIPED_OST_JOINING_ENTRY;

				/** Mesajlaşma işlemi yapılıyor */
				sp = sp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose));
			}

			/** TM84 Döngü içinde servisi çağır */
			boolean isSelected = false;
			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				/** Geçerli satırlar için işlemler yapılıyor. */

				isSelected = inBag.get("TABLE", i, "SELECT").toString().equals("1");
				if (isSelected && rowCount > i) {

					BigDecimal transAmount = new BigDecimal(inBag.get("TABLE", i, "ISLEM_ADEDI").toString());
					if (transAmount.compareTo(new BigDecimal(0)) <= 0)
						ExceptionHandler.throwCSException("İşlem adedi sıfırdan büyük olmalıdır!");

					acceptableRecord = true;
					try {
						/** Servise Gönderilecek parametreler set ediliyor. */
						// {EKTANIM,ISIN,MIC,ISLEM_TURU,UYE,ACC_OID,MESSAGE_OID,ISLEM_ADEDI}
						sp.setServiceName(MksServiceEnum.SECURITIES_TM84_PROCESS);
						sp.put("EKTANIM", inBag.get("TABLE", i, "EKTANIM").toString());
						sp.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						sp.put("MIC", inBag.get("TABLE", i, "MIC").toString());
						sp.put("UYE", inBag.get("TABLE", i, "UYE").toString());
						sp.put("HESAP", inBag.get("TABLE", i, "HESAP").toString());
						sp.put("ISLEM_ADEDI", inBag.get("TABLE", i, "ISLEM_ADEDI").toString());
						sp.put("ISLEM_TURU", inBag.get("ISLEM_TURU").toString());
						sp.put("BAKIYE", inBag.get("TABLE", i, "BAKIYE").toString());

						ServiceExecuter.execute(sp);

					}
					catch (Exception cse) {

						/**
						 * İşlenmekte olan satırlardan kaynaklanan hatalar ekran mesajına append edilir.
						 */
						screenMessage += String.valueOf(i + 1)
								+ ". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:"
								+ cse.getLocalizedMessage() + "\n";
						errorMessage = true;
					}
				}
			}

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

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM84_OST_DETAILS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM84_OST_DETAILS)
 public static CSBag getOSTDetails(CSBag inBag) throws CSException {

		String uye = inBag.get("UYE").toString();
		String hesap = inBag.get("HESAP").toString();
		String mic = inBag.get("MIC").toString();
		String isin = inBag.get("ISIN").toString();
		String ekTanim = inBag.get("EKTANIM").toString();

		CSBag outBag = null;
		try {

			SP sp = new SP();

			sp.setServiceName(MksServiceEnum.SECURITIES_TM84_GET_STRIP_DETAILS);

			sp.put("UYE", uye);
			sp.put("HESAP", hesap);
			sp.put("MIC", mic);
			sp.put("ISIN", isin);
			sp.put("EKTANIM", ekTanim);
			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));

		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}

		return outBag;
	}
}
