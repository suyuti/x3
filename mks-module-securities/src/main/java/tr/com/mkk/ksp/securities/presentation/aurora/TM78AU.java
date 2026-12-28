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
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class TM78AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM78_NEW_DEN_DEST_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM78_NEW_DEN_DEST_INFO)
 public static CSBag newDenDestInfo(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP demDestSp = new SP();
		SP messageSP = null;
		String errorMessage = "";

		validateBag(inBag);

		try {
			String purpose = SecuritiesConstants.PURPOSE_ENTRY_DENOMINATION_DESTRUCTION;
			messageSP = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				demDestSp.setServiceName(MksServiceEnum.SECURITIES_ADD_DENOMINATION_DESTRUCTION);
				demDestSp.put("ISIN", inBag.get("ISIN").toString());
				demDestSp.put("SEC_ADD_DEF_CODE", inBag.get("SEC_ADD_DEF_CODE").toString());
				demDestSp.put("START_SERIAL_NO", inBag.get("TABLE", i, "START_SERIAL_NO").toString());
				demDestSp.put("END_SERIAL_NO", inBag.get("TABLE", i, "END_SERIAL_NO").toString());
				demDestSp.put("SERIES", inBag.get("TABLE", i, "SERIES").toString());
				demDestSp.put("SERIES_GROUP", inBag.get("TABLE", i, "SERIES_GROUP").toString());
				demDestSp.put("KUPUR", inBag.get("TABLE", i, "KUPUR").toString());
				demDestSp.put("AMOUNT", inBag.get("TABLE", i, "AMOUNT").toString());
				demDestSp.put("NOMINEE_BEARER", inBag.get("TABLE", i, "NOMINEE_BEARER").toString());
				demDestSp.put("CURRENCY_CODE", inBag.get("CURRENCY_CODE").toString());
				demDestSp.put("MSG_ID_OID", messageSP.getAsString("MESSAGE_OID"));
				demDestSp.put("MSG_ID", messageSP.getAsString("MESSAGE_ID"));
				demDestSp.put("TYPE", KSPConstants.KIYMET_TANIMLAMA);
				demDestSp.put("SENDER", messageSP.getAsString("SENDER"));
				demDestSp.put("SENDER_MEMBER", messageSP.getAsString("SENDER_MEMBER"));
				demDestSp.put("SENDER_TYPE", messageSP.getAsString("SENDER_TYPE"));
				demDestSp.put("PURPOSE", purpose);
				demDestSp.put("MSQ_SEQ_NO", i + 1);
				try {
					ServiceExecuter.executeInNewTx(demDestSp);
				}
				catch (KSPException e) {
					errorMessage += "Emir Sıra No : " + (i + 1) + ", Alınan Hata : " + e.getMessage() + "\n";
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
			}

			if (errorMessage.equals("")) {
				createScreenMessage(outBag, "Mesajınız " + messageSP.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");

			}
			else {
				createScreenMessage(outBag, "Mesajınız " + messageSP.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.\n" +
						"Hatalar Mesajları :\n" + errorMessage);

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static CSBag validateBag(CSBag inBag) throws CSException {

		if (inBag.existsBagKey("ISIN") && inBag.get("ISIN").toString().equals(""))
			ExceptionHandler.throwCSException("ISIN Bilgisi Dolu Olmalıdır");
		if (inBag.existsBagKey("SEC_ADD_DEF_CODE") && inBag.get("SEC_ADD_DEF_CODE").toString().equals(""))
			ExceptionHandler.throwCSException("Ek tanım Bilgisi Dolu Olmalıdır");
		if (inBag.existsBagKey("CURRENCY_CODE") && inBag.get("CURRENCY_CODE").toString().equals(""))
			ExceptionHandler.throwCSException("Döviz Kodu Bilgisi Dolu olmalıdır");
		if (inBag.getSize("TABLE") == 0)
			ExceptionHandler.throwCSException("Tabloya kayıt girilmelidir.");

		for (int i = 0; i < inBag.getSize("TABLE"); i++) {
			if (inBag.get("TABLE", i, "SERIES").toString().equals(""))
				ExceptionHandler.throwCSException("Tertip Bilgisi Dolu Olmalıdır");
			if (inBag.get("TABLE", i, "KUPUR").toString().equals(""))
				ExceptionHandler.throwCSException("Küpür Bilgisi Dolu Olmalıdır");
			if (inBag.get("TABLE", i, "START_SERIAL_NO").toString().equals(""))
				ExceptionHandler.throwCSException("Başlangıç Seri No Dolu Olmalıdır");
			if (inBag.get("TABLE", i, "END_SERIAL_NO").toString().equals(""))
				ExceptionHandler.throwCSException("Bitiş Seri No Dolu Olmalıdır.");
			if (inBag.get("TABLE", i, "AMOUNT").toString().equals(""))
				ExceptionHandler.throwCSException("Adet Bilgisi Dolu olmalıdır");
		}

		if (inBag.existsBagKey("KUPON_SIKLIGI") && inBag.get("KUPON_SIKLIGI").toString().equals(""))
			ExceptionHandler.throwCSException("Kupon Sıklığı Bilgisi Dolu olmalıdır");
		if (inBag.existsBagKey("IHALE_NO") && !inBag.get("IHALE_NO").toString().equals("")) {
			int ihaleNo = Integer.parseInt(inBag.get("IHALE_NO").toString());
			if (ihaleNo == 0)
				ExceptionHandler.throwCSException("İhale Numarası Bilgisi Girilmiş İse Sıfırdan Büyük Olmalıdır");
		}
		return new CSBag();
	}
}
