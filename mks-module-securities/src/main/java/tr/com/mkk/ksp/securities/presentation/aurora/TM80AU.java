package tr.com.mkk.ksp.securities.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

/**
 * TM80-Kıymet İşlem Durumu Tanımlama,Güncelleme ve Silme Ekranı
 * 
 * @author yyilmaz
 */
public class TM80AU extends AuroraScreenUI {

	/**
	 * @service MKK_SECURITIES_TM80_LOAD
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM80_LOAD, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM80_LOAD)
 public static CSBag load(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP inSp = new SP();

		/** TM80 Seçilen Isin için işlem durumu kontrol servisi çağırılıyor */
		inSp
				.setServiceName(MksServiceEnum.SECURITIES_TM80_LOAD_SEC_OP_STATE_BY_ISIN);
		inSp.put("ISIN", inBag.get("ISIN").toString());
		inSp.put("MIC", inBag.get("MIC").toString());

		try {
			inSp = ServiceExecuter.execute(inSp);
			if (inSp.existsKey("OP_STAT")) {
				outBag.put("ISIN", inBag.get("ISIN").toString());
				outBag.put("MIC", inBag.get("MIC").toString());
				outBag
						.put("EXCHANGE_STATE", inSp
								.getAsString("EXCHANGE_STATE"));
				outBag.put("OF_EXCHANGE_STATE", inSp
						.getAsString("OF_EXCHANGE_STATE"));
				outBag.put("LEGAL_STATE", inSp.getAsString("LEGAL_STATE"));
				outBag
						.put("BUTTON_CONTROL", inSp
								.getAsString("BUTTON_CONTROL"));
			}
			else {
				outBag.put("EXCHANGE_STATE", "");
				outBag.put("OF_EXCHANGE_STATE", "");
				outBag.put("LEGAL_STATE", "");
				outBag
						.put("BUTTON_CONTROL", inSp
								.getAsString("BUTTON_CONTROL"));
			}
		}
		catch (Exception e) {

			handleException(e);
		}
		return outBag;
	}

	/**
	 * @service MKK_SECURITIES_TM80_CREATE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM80_CREATE)
 public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP inSp = new SP();

		try {
			/** Mesajlaşma işlemi yapılıyor */
			inSp = inSp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_NEW_SEC_OP_STATE));

			/** TM80 Kıymet İşlem Durum Tanımlama Servisi Çağırılıyor */
			inSp.setServiceName(MksServiceEnum.SECURITIES_TM80_NEW_SEC_OP_STATE);
			inSp.put("ISIN", inBag.get("ISIN").toString());
			inSp.put("MIC", inBag.get("MIC").toString());
			inSp.put("EXCHANGE_STATE", inBag.get("EXCHANGE_STATE").toString());
			inSp.put("OF_EXCHANGE_STATE", inBag.get("OF_EXCHANGE_STATE").toString());
			inSp.put("LEGAL_STATE", inBag.get("LEGAL_STATE").toString());

			ServiceExecuter.execute(inSp);

			createSuccessScreenMessage(outBag, inSp.getAsString("MESSAGE_ID"));
		}

		catch (Exception e) {

			handleException(e);
		}

		return outBag;

	}

	/**
	 * @service MKK_SECURITIES_TM80_UPDATE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM80_UPDATE)
 public static CSBag update(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP inSp = new SP();

		try {
			/** Mesajlaşma işlemi yapılıyor */
			inSp = inSp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_UPDATE_SEC_OP_STATE));

			/** TM80 Kıymet İşlem Durum Güncelleme Servisi Çağırılıyor */
			inSp.setServiceName(MksServiceEnum.SECURITIES_TM80_UPDATE_SEC_OP_STATE);
			inSp.put("ISIN", inBag.get("ISIN").toString());
			inSp.put("MIC", inBag.get("MIC").toString());
			inSp.put("EXCHANGE_STATE", inBag.get("EXCHANGE_STATE").toString());
			inSp.put("OF_EXCHANGE_STATE", inBag.get("OF_EXCHANGE_STATE")
					.toString());
			inSp.put("LEGAL_STATE", inBag.get("LEGAL_STATE").toString());

			ServiceExecuter.execute(inSp);

			createSuccessScreenMessage(outBag, inSp.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {

			handleException(e);
		}

		return outBag;
	}

	/**
	 * @service MKK_SECURITIES_TM80_DELETE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM80_DELETE)
 public static CSBag delete(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP inSp = new SP();

		try {
			/** Mesajlaşma işlemi yapılıyor */
			inSp = inSp.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_DELETE_SEC_OP_STATE));

			/** TM80 Kıymet İşlem Durum Tanımlama Servisi Çağırılıyor */
			inSp.setServiceName(MksServiceEnum.SECURITIES_TM80_DELETE_SEC_OP_STATE);
			inSp.put("ISIN", inBag.get("ISIN").toString());
			inSp.put("MIC", inBag.get("MIC").toString());
			inSp.put("EXCHANGE_STATE", inBag.get("EXCHANGE_STATE").toString());
			inSp.put("OF_EXCHANGE_STATE", inBag.get("OF_EXCHANGE_STATE")
					.toString());
			inSp.put("LEGAL_STATE", inBag.get("LEGAL_STATE").toString());

			ServiceExecuter.execute(inSp);

			createSuccessScreenMessage(outBag, inSp.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {

			handleException(e);
		}

		return outBag;
	}
}