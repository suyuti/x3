/*
 * Created on 20.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.tvs;

import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Account)
public class THWS implements KSPConstants {

	/**
	 * Processes the message.
	 * 
	 * @param messageMap Contains messagePayload and messageHeader.
	 * @return If the message is successfuly processed, returns ErrorConstants._0000_errorCode as a return code. Note that some of the orders (or all of them) in the message may fail. This does not mean the message was
	 *         unsuccessful.
	 * @throws Exception Throws any exception that is not related with the business. All the business exceptions must be caught inside and the message result should be filled accordingly.
	 */
	@MksService(serviceName = MksServiceEnum.TH_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		try {

			String messagePurpose = spIn.getAsString("PURPOSE");
			if (messagePurpose.equals(AccountConstants.PURPOSE_NEW_ACCOUNT)) {
				TH10WS.openAccount(spIn);
			}
			else if (messagePurpose.equals(AccountConstants.PURPOSE_NEW_ACCOUNT_CSV)) {
				TH10CSVWS.openAccountCSV(spIn);
			}
			else if (messagePurpose.equals(AccountConstants.PURPOSE_UPDATE_ACCOUNT_CSV)) {
				TH10CSVWS.updateAccountCSV(spIn);
			}
			else if (messagePurpose.equals(AccountConstants.PURPOSE_NEW_MATCHING_CSV)) {
				TH14CSVWS.matchingEntryCSV(spIn);
			}
			else if (messagePurpose.equals(AccountConstants.PURPOSE_UPDATE_ACCOUNT)) {
				TH10WS.updateAccount(spIn);
			}
			else if (messagePurpose.equals(AccountConstants.PURPOSE_UPDATE_ADDRESS)) {
				TH34WS.updateAddress(spIn);
			}
			else if (messagePurpose.equals(AccountConstants.PURPOSE_UPDATE_VOB_OF_ACCOUNT)) {
				TH10WS.update_VOB_TVS(spIn);
			}
			else {
				throw new KSPException(ErrorConstants.TM457_errorCode, "Çalistirmak istediginiz mesajin islevi web service olarak tanimlanmamistir");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}

}