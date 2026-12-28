package tr.com.mkk.ksp.pon.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Promosyon talep giriş-silme onay/iptal HA26 ekranını karşılayan sınıf.
 * 
 * @author merden
 */
public class HA26AU extends AuroraScreenUI {

	/**
	 * Ekran tarafından promosyon giriş onay/iptal ve silme onay/iptal işlevlerini karşılayan servis
	 * 
	 * AURORA Servis : MKK_HA26AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA26AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		int orderIndex = 1;
		String purpose = "";
		MksServiceEnum serviceName = null;

		try {
			String process = inBag.get("PROCESS").toString();

			serviceName = MksServiceEnum.CONFIRM_CANCEL_PROMO_REQUEST;

			if (StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_CONFIRM_NEW)) {
				purpose = PonConstants.PURPOSE_CONFIRM_NEW_PROMO_REQUEST;
			}
			else if (StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_CANCEL_NEW)) {
				purpose = PonConstants.PURPOSE_CANCEL_NEW_PROMO_REQUEST;
			}
			else if (StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_CONFIRM_DELETE)) {
				purpose = PonConstants.PURPOSE_CONFIRM_DELETE_PROMO_REQUEST;
			}
			else if (StringUtils.equals(process, PonConstants.PROMO_AURORA_BUTTON_CANCEL_DELETE)) {
				purpose = PonConstants.PURPOSE_CANCEL_DELETE_PROMO_REQUEST;
			}

			SP spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);

			int tableSize = inBag.getSize(PonConstants.PROMO_AURORA_TABLE);
			boolean selected = false;
			for (int i = 0; i < tableSize; i++) {
				if (inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "Check").toString().equals("1")) {
					selected = true;
					break;
				}
				else
					continue;
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			for (int i = 0; i < tableSize; i++) {
				if (inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "Check").toString().equals("1")) {
					SP promoSP = new SP();

					try {
						spout.put("PROMO_REF", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_REF").toString());
						spout.put("PROMO_ISIN", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_ISIN").toString());
						spout.put("PROMO_UYE", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_UYE").toString());
						spout.put("PROMO_HESAP", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_HESAP").toString());
						spout.put("PROMO_TYPE", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_TYPE").toString());
						spout.put("PROMO_SICIL", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_SICIL").toString());
						spout.put("PROMO_TALEP", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_TALEP").toString());
						spout.put("PROMO_REQ_OID", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "PROMO_REQ_OID").toString());

						promoSP.putAll(spout);
						promoSP.put("ORDER_INDEX", orderIndex);
						promoSP.put("PROCESS", process);
						promoSP.setServiceName(serviceName);
						ServiceExecuter.execute(promoSP);

						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
						orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
						orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, e);
						orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
						orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
						orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
					}
				}
			}

			createScreenMessage(outBag, PonUtil.getResultMessage(orderResult, spout.getAsString("MESSAGE_ID"), true));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}