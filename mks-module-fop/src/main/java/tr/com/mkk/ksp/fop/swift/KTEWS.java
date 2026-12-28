/*
 * Created on 17.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.fop.swift;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * KTEWS
 * 
 * @author cparlak
 *
 */
@Component(name = MksComponent.Transfer)
public class KTEWS {

	@MksService(serviceName = MksServiceEnum.KTE_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");

		SP spOut = new SP();

		try {
			if (purpose.equals(FopConstants.PURPOSE_NEW_FOP_TRANSFER)) {
				spOut = KTE12WS.processMT540MT542NewMsg(spIn);
			}
			else if (purpose.equals(FopConstants.PURPOSE_CANCEL_ENTRY_FOP_TRANSFER)) {
				spOut = KTE12WS.processMT540MT542CancelMsg(spIn);
			}
			else if (purpose.equals(FopConstants.PURPOSE_NEW_FOP_TRANSFER_MT578NEWM)) {
				spOut = KTE12WS.processMT578NewMsg(spIn);
			}
			else if (purpose.equals(FopConstants.PURPOSE_NEW_FOP_TRANSFER_MT578REMO)) {
				spOut = KTE12WS.processMT578RemoOrCanc(spIn);
			}
			else if (purpose.equals(FopConstants.PURPOSE_NEW_FOP_TRANSFER_MT578CANC)) {
				spOut = KTE12WS.processMT578RemoOrCanc(spIn);
			}
			else if (purpose.equals(FopConstants.PURPOSE_NEW_FOP_TRANSFER_MT548INST)) {
				spOut = KTE12WS.processMT548InstCast(spIn);
			}
			else if (purpose.equals(FopConstants.PURPOSE_NEW_FOP_TRANSFER_MT548CAST)) {
				spOut = KTE12WS.processMT548InstCast(spIn);
			}
			else if (purpose.equals(FopConstants.PURPOSE_NEW_FOP_TRANSFER_MT544MT546)) {
				spOut = KTE12WS.processMT544MT546NewMsg(spIn);
			}
			else if (purpose.equals(FopConstants.PURPOSE_EXT_INCOMING_MT535NEWM)) {
				spOut = KTE12WS.processMT353NewMsg(spIn);
			}
			else {
				throw new KSPException(ErrorConstants.MF10_errorCode, "Unknown purpose");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.");
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + "için WS işlemi bitti.");

		return spOut;
	}

}