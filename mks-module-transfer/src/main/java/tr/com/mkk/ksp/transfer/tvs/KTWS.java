/*
 * Created on 17.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.transfer.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code
 * and Comments
 */
@Component(name = MksComponent.Transfer)
public class KTWS {

	@MksService(serviceName = MksServiceEnum.KT_WS_QUEUE)
	public SP processWSQueue(SP spin) throws KSPException {
		try {
			spin.setServiceName(MksServiceEnum.valueOf(spin.getAsString(TransferConstants.KT_SERVICE_NAME)));
			ServiceExecuter.executeInNewTx(spin);
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			if (!(e instanceof KSPException))
				ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.KT_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");
		spIn.put(TransferConstants.KT_SENDER_REF, reference);
		try {
			if (purpose.equals(TransferConstants.PURPOSE_NEW_TRANSFER)
							|| purpose.equals(TransferConstants.PURPOSE_UPDATE_TRANSFER)
							|| TransferConstants.PURPOSE_NEW_TRANSFER_KRD.equals(purpose)) {
				KT10WS.processMesssage(spIn);
			} else if (purpose.equals(TransferConstants.PURPOSE_TRANS_CANCEL_REQUEST)) {
				KT11WS.processMesssage(spIn);
			} else if (purpose.equals(TransferConstants.PURPOSE_FIRST_ACCEPT)
							|| purpose.equals(TransferConstants.PURPOSE_FIRST_REFUSE)
							|| purpose.equals(TransferConstants.PURPOSE_SEND_TO_UPDATE)
							|| purpose.equals(TransferConstants.PURPOSE_CANCEL)
							|| purpose.equals(TransferConstants.PURPOSE_CONFIRM_BETWEEN_MEMBERS_TRANS)
							|| purpose.equals(TransferConstants.PURPOSE_CONFIRM_OUTSIDE_MEMBERS_TRANS)
							|| purpose.equals(TransferConstants.PURPOSE_ACCEPT)
							|| purpose.equals(TransferConstants.PURPOSE_REFUSE)
							|| purpose.equals(TransferConstants.PURPOSE_SEND_TO_UPDATE_WHEN_ACCEPT_OR_REFUSE)) {
				KT18WS.processMesssage(spIn);
			}

			else if (purpose.equals(TransferConstants.PURPOSE_CANCEL_DIRECT_TRANS_EXCEPTION)
							|| purpose.equals(TransferConstants.PURPOSE_NEW_DIRECT_TRANS_EXCEPTION)) {
				KT72WS.processMesssage(spIn);
			} else if (purpose.equals(TransferConstants.PURPOSE_GRANT_TRANSFER_PRIVILAGE)
							|| purpose.equals(TransferConstants.PURPOSE_REVOKE_TRANSFER_PRIVILAGE)) {
				KT82WS.processMesssage(spIn);
			} else if (purpose.equals(TransferConstants.PURPOSE_INSERT_ACCEPT_STR_MBR)) {
				KT70WS.processMesssage(spIn);
			} else {
				throw new KSPException(ErrorConstants.MF10_errorCode, "Unknown purpose");
			}
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}
}