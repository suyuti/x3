package tr.com.mkk.ksp.bankrupt.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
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

/**
 * İflas Kapama giriş EKRANI ile ilgili işlemler yapılır.
 * 
 * @author osari
 */
public class IF36AU extends AuroraScreenUI {

	private static final String NEW = "NEW";
	private static final String DELETE = "DELETE";
	private static final String CANCEL = "CANCEL";
	private static final String APPROVE = "APPROVE";

	/**
	 * bir islem tıklandığında yapılması gereken işlemleri yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IF36_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IF36_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		String processType = inBag.get("PROCESS_TYPE").toString();

		if (NEW.equals(processType)) {
			return processNewEntry(inBag);
		}
		else if (DELETE.equals(processType)) {
			return process(inBag, "BANKRUPT_SUSPEND_DELETE_ENTRY",
					MksServiceEnum.BANKRUPT_DELETE_ENTRY_BANKRUPT_SUSPEND_INFO);
		}
		else if (CANCEL.equals(processType)) {
			return process(inBag, "BANKRUPT_SUSPEND_CANCEL", MksServiceEnum.BANKRUPT_CANCEL_BANKRUPT_SUSPEND_INFO_ENTRY);
		}
		else if (APPROVE.equals(processType)) {
			return process(inBag, "BANKRUPT_SUSPEND_APPROVE", MksServiceEnum.BANKRUPT_APPROVE_BANKRUPT_SUSPEND_INFO_ENTRY);
		}
		return new CSBag();
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_IF36_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IF36_LIST)
 public static CSBag list(CSBag inBag) throws CSException {

		try {
			SP sp = SPUtil
					.copyValuesIntoSP(inBag, new SP(), new String[] { "MBR_ID", "REGISTRY_NO", "EXECUTIVE_OFFICE", "DECISION_NUMBER", "OP_STATS" })
					.setServiceName(MksServiceEnum.BANKRUPT_LIST_BANKRUPT_SUSPEND_INFOS);

			return SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));
		}
		catch (Exception e) {
			handleException(e);
		}
		return null;
	}

	private static CSBag processNewEntry(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {

			SP spin = SPUtil.copyValuesIntoSP(
					inBag,
					createMessage(inBag, KSPConstants.IFLAS_TASFIYE, BankruptConstants.BANKRUPT_SUSPEND_ENTRY),
					new String[] { "MBR_ID", "REGISTRY_NO", "EXECUTIVE_OFFICE", "DECISION_NUMBER" })
					.setServiceName(MksServiceEnum.BANKRUPT_NEW_BANKRUPT_SUSPEND_INFO_ENTRY);

			/** servisi cagir */
			ServiceExecuter.execute(spin);

			createScreenMessage(outBag, "İşleminiz " + spin.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir.");

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_IF36_PROCESS)
 public static CSBag process(CSBag inBag, String msgFunc, MksServiceEnum serviceName) throws CSException {
		boolean hasRecord = false, hasError = false;
		CSBag outBag = new CSBag();
		try {
			StringBuilder screenMessage = new StringBuilder();

			SP msgSP = createMessage(inBag, KSPConstants.IFLAS_TASFIYE, msgFunc);

			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {

				if (inBag.get("TABLE", i, "SELECT").toString().equals("1") && rowCount > i) {

					hasRecord = true;
					SP srvSP = SPUtil.copyValuesIntoSP(inBag, new SP().putAll(msgSP), "TABLE", i,
							new String[] { "OBJID", "MBR_ID", "REGISTRY_NO", "EXECUTIVE_OFFICE", "DECISION_NUMBER", "OP_STAT" })
							.setServiceName(serviceName);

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

			if (hasError) {
				ExceptionHandler.throwCSException(screenMessage.toString());
			}
			else {
				createSuccessScreenMessage(outBag, msgSP.getAsString("MESSAGE_ID"));
			}

		}
		catch (Exception e) {
			/** Satırlardan kaynaklanmayan hatalar buradan fırlatılır. */
			handleException(e);
		}
		return outBag;
	}

}
