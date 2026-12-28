package tr.com.mkk.ksp.securities.presentation.aurora;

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
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Ekran tarafından fon bilgilere erişimi olanların giriş, giriş ve güncelleme kayıtlarını karşılayan sınıf.
 * 
 * @author merden
 */
public class TM102AU extends AuroraScreenUI implements KSPConstants {
	/**
	 * Ekran tarafından fon bilgileri erişimi olanların giriş/ güncelleme onay iptal işlevlerini karşılayan servis AURORA Servis : MKK_TM102AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM102AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		int orderIndex = 1;
		String purpose = "";
		try {
			SP spout = null;
			String process = inBag.get("PROCESS").toString();

			if (StringUtils.equals(process, SecuritiesConstants.PROCESS_FON_CONFIRM_NEW)) {
				purpose = SecuritiesConstants.PURPOSE_CONFIRM_NEW_TM102_REQUEST;
			}
			else if (StringUtils.equals(process, SecuritiesConstants.PROCESS_FON_CONFIRM_UPDATE)) {
				purpose = SecuritiesConstants.PURPOSE_CONFIRM_UPDATE_TM102_REQUEST;
			}
			else if (StringUtils.equals(process, SecuritiesConstants.PROCESS_FON_CONFIRM_DELETE)) {
				purpose = SecuritiesConstants.PURPOSE_CONFIRM_DELETE_TM102_REQUEST;
			}
			else if (StringUtils.equals(process, SecuritiesConstants.PROCESS_FON_CANCEL)) {
				purpose = SecuritiesConstants.PURPOSE_CANCEL_TM102_REQUEST;
			}

			spout = createMessage(inBag, KIYMET_TANIMLAMA, purpose);

			int tableSize = inBag.getSize("TABLE");
			boolean selected = false;
			for (int i = 0; i < tableSize; i++) {
				if (inBag.get("TABLE", i, "Check").toString().equals("1")) { // check
					selected = true;
					break;
				}
				else
					continue;
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			for (int i = 0; i < tableSize; i++) {
				if (inBag.get("TABLE", i, "Check").toString().equals("1")) {
					SP fonSP = new SP();

					try {
						spout.put("PROCESS", inBag.get("PROCESS").toString());
						spout.put("OP_TYPE", inBag.get("OP_TYPE").toString());
						spout.put("FON_REQ_OID", inBag.get("TABLE", i, "OBJID").toString()); // objid
						spout.put("ISIN", inBag.get("TABLE", i, "ISIN").toString()); // isin

						fonSP.putAll(spout);
						fonSP.put("ORDER_INDEX", orderIndex);
						fonSP.setServiceName(MksServiceEnum.CONFIRM_CANCEL_TM102);

						ServiceExecuter.executeInNewTx(fonSP);

						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
						orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
						orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.INFO, e);
						orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
						orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
						orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
					}
				}
			}

			StringBuilder message = new StringBuilder(
					" Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");

			String errorCode = KSPConstants.HAYIR;
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				message.append(j + ". emrin sonucu:  " + orderResult.getAsString("LIST", j, "MESSAGE_ID") + "   "
						+ orderResult.getAsString("LIST", j, "ORDER_NO") // + "
																			// "
																			// +
																			// orderResult.getAsString("LIST",
																			// j,
																			// "ERROR_CODE")
						+ "   " + orderResult.getAsString("LIST", j, "ERROR_DETAILS")
						+ "\n");
				if (errorCode.equals(KSPConstants.HAYIR) && !orderResult.getAsString("LIST", j, "ERROR_CODE").equals(ErrorConstants._0000_errorCode)) {
					errorCode = KSPConstants.EVET;
				}
			}
			if (message.length() > 0 && errorCode.equals("Y")) {
				ExceptionHandler.throwCSException(new CSException(0, message.toString()));
			}
			else {
				createScreenMessage(outBag, message.toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
