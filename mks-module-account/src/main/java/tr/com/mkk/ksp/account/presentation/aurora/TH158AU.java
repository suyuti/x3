package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Ekran tarafından içsel bilgilere erişimi olanların giriş, güncelleme/silme giriş karşılayan sınıf.
 * 
 * @author merden
 */
public class TH158AU extends AuroraScreenUI {
	/**
	 * Ekran tarafından içsel bilgilere erişimi olanların giriş/ güncelleme silme onay iptal işlevlerini karşılayan servis AURORA Servis : MKK_TH158AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH158AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		int orderIndex = 1;
		String purpose = "";
		MksServiceEnum serviceName = MksServiceEnum.CONFIRM_CANCEL_TH158;

		try {
			String process = inBag.get("PROCESS").toString();
			if (StringUtils.equals(process, AccountConstants.PROCESS_INSIDER_CONFIRM_NEW)) {
				purpose = AccountConstants.PURPOSE_CONFIRM_NEW_TH158_REQUEST;
			}
			else if (StringUtils.equals(process, AccountConstants.PROCESS_INSIDER_CONFIRM_UPDATE)) {
				purpose = AccountConstants.PURPOSE_CONFIRM_UPDATE_TH158_REQUEST;
			}
			else if (StringUtils.equals(process, AccountConstants.PROCESS_INSIDER_CONFIRM_DELETE)) {
				purpose = AccountConstants.PURPOSE_CONFIRM_DELETE_TH158_REQUEST;
			}
			else if (StringUtils.equals(process, AccountConstants.PROCESS_INSIDER_CANCEL)) {
				purpose = AccountConstants.PURPOSE_CANCEL_TH158_REQUEST;
			}
			SP spout = createMessage(inBag, KSPConstants.HESAP, purpose);

			int tableSize = inBag.getSize("TABLE");
			boolean selected = false;
			for (int i = 0; i < tableSize; i++) {
				if (inBag.get("TABLE", i, "Check").toString().equals("1")) {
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
					SP insiderSP = new SP();

					try {
						spout.put("PROCESS", inBag.get("PROCESS").toString());
						spout.put("OP_STAT", inBag.get("OP_STAT").toString());
						spout.put("INSIDER_SICIL_NO", inBag.get("TABLE", i, "INSIDER_SICIL_NO").toString());
						spout.put("INSIDER_MBR_ID", inBag.get("TABLE", i, "INSIDER_MBR_ID").toString());
						spout.put("INSIDER_REQ_OID", inBag.get("TABLE", i, "INSIDER_REQ_OID").toString());
						spout.put("INSIDER_ACIKLAMA", inBag.get("TABLE", i, "INSIDER_ACIKLAMA").toString());

						insiderSP.putAll(spout);
						insiderSP.put("ORDER_INDEX", orderIndex);
						insiderSP.setServiceName(serviceName);
						;
						;

						ServiceExecuter.execute(insiderSP);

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
