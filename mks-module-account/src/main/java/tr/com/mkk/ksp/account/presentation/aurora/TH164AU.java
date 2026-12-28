package tr.com.mkk.ksp.account.presentation.aurora;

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
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * TH164 MKK Gönderileri PTT Kurye Listesi Raporu Sınıfı
 * 
 * @author merden
 */
public class TH164AU extends AuroraScreenUI {
	/**
	 * TH164 MKK Gönderileri PTT Kurye Listesi Raporunu karşılayan servis AURORA Servis : MKK_TH164AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH164AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		int orderIndex = 1;
		String purpose = "";
		MksServiceEnum serviceName = null;

		try {
			purpose = AccountConstants.PURPOSE_PTT_KURYE_REPORT;
			serviceName = MksServiceEnum.ACCOUNT_PTT_KURYE_REPORT;
			SP spout = createMessage(inBag, KSPConstants.HESAP, purpose);
			SP reportSP = new SP();

			try {
				SPUtil.copyCSBagIntoSP(inBag, spout);

				reportSP.putAll(spout);
				reportSP.put("ORDER_INDEX", orderIndex);

				reportSP.setServiceName(serviceName);
				;
				;

				ServiceExecuter.execute(reportSP);

				orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
				orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
				orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
				orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Dosya oluşturulma aşamasındadır.\nSonucu YT45 ekranından izleyebilirsiniz.\n");
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.INFO, e);
				orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
				orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
				orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
				orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
			}

			StringBuilder message = new StringBuilder(
					" Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");

			String errorCode = KSPConstants.HAYIR;
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				message.append(j + ". emrin sonucu:  " + orderResult.getAsString("LIST", j, "MESSAGE_ID") + "   "
						+ orderResult.getAsString("LIST", j, "ORDER_NO")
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
