package tr.com.mkk.ksp.income.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.income.internal.IncomeUtil;

public class GE80AU extends AuroraScreenUI {

	private static final String NEW = "NEW";
	private static final String DELETE = "DELETE";
	private static final String UPDATE = "UPDATE";

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_GE80_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_GE80_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		String processType = inBag.get("PROCESS_TYPE").toString();

		if (NEW.equals(processType)) {
			return processNewEntry(inBag);
		}
		else if (DELETE.equals(processType)) {
			return process(
					inBag, "DELETE_GIP_ISIN",
					MksServiceEnum.INCOME_DELETE_GIP_ISIN);
		}
		else if (UPDATE.equals(processType)) {
			return process(
					inBag, "UPDATE_GIP_ISIN",
					MksServiceEnum.INCOME_UPDATE_GIP_ISIN);
		}
		return new CSBag();
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_GET_GIP_ISINS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_GET_GIP_ISINS)
 public static CSBag list(CSBag inBag) throws CSException {

		try {
			SP sp = new SP();
			SPUtil.copyCSBagIntoSP(inBag, sp);
			sp.setServiceName(MksServiceEnum.INCOME_GET_GIP_ISINS);

			return SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));
		}
		catch (KSPException e) {
			handleException(e);
		}
		return null;
	}

	private static CSBag processNewEntry(CSBag inBag) throws CSException {

		try {
			SP spin = SPUtil.copyValuesIntoSP(
					inBag,
					controlAndProcessMessage(inBag, "NEW_GIP_ISIN"),
					new String[] { "ISIN", "COMM_MULTIPLIER", "ENTRY_DATE", "CANCEL_DATE" }).setServiceName(MksServiceEnum.INCOME_NEW_GIP_ISIN);

			/** servisi cagir */
			ServiceExecuter.execute(spin);

			return generateReturnVal(false, "İşleminiz " + spin.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir.");

		}
		catch (Exception e) {
			handleException(e);
		}
		return null;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_GE80_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_GE80_PROCESS)
 public static CSBag process(CSBag inBag, String msgFunc, MksServiceEnum serviceName) throws CSException {
		boolean hasRecord = false, hasError = false;
		StringBuilder screenMessage = new StringBuilder();
		try {
			SP msgSP = controlAndProcessMessage(inBag, msgFunc);

			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {

				if (inBag.get("TABLE", i, "SELECT").toString().equals("1") && rowCount > i) {

					hasRecord = true;
					SP srvSP = SPUtil.copyValuesIntoSP(inBag, new SP().putAll(msgSP), "TABLE", i,
							new String[] { "OBJID", "ISIN", "COMM_MULTIPLIER", "ENTRY_DATE", "CANCEL_DATE" }).setServiceName(serviceName);

					try {
						ServiceExecuter.execute(srvSP);
					}
					catch (Exception ex) {
						screenMessage.append(String.valueOf(i + 1)
								+ ". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:"
								+ ex.getLocalizedMessage() + "\n");
						hasError = true;
					}
				}
			}

			if (!hasRecord)
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");
			if (!hasError)
				screenMessage.append("İşleminiz " + msgSP.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir.");

		}
		catch (Exception e) {
			/** Satırlardan kaynaklanmayan hatalar buradan fırlatılır. */
			handleException(e);
		}
		return generateReturnVal(hasError, screenMessage.toString());
	}

	private static SP controlAndProcessMessage(CSBag inBag, String msgFunction) throws Exception {

		String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
		String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

		/** Yetki kontrolü yapılıyor */
		if (!IncomeUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.GELIR_ISLEMLERI, msgFunction)
				.existsKey("AUTH_ID_OID")) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
		}
		/** mesaj isleniyor */

		return createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, msgFunction);
	}

	private static CSBag generateReturnVal(boolean hasError,
			String screenMessage) throws CSException {
		CSBag outBag = new CSBag();
		if (!hasError) {
			outBag.put("CORE_MESSAGE", screenMessage);
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return outBag;
	}

}
