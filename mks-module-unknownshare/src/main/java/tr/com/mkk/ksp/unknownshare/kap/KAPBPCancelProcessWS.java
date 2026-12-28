package tr.com.mkk.ksp.unknownshare.kap;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KAPBPCancelProcessWS {

	public static void cancelProcess(SP spin) throws KSPException {
		try {
			SP spServiceInput = new SP();
			spServiceInput.put(KSPConstants.KAP_GENERAL_FIELD_EVENT_ID, spin.get(UnknownShareConstants.KAP4_BP_PARAM_KAP_EVENT_ID));
			spServiceInput.setServiceName(MksServiceEnum.KAP4_GET_RELATED_CA_MESSAGE);

			SP spOutTemp = ServiceExecuter.execute(spServiceInput);
			if (!spOutTemp.existsAndNotEmpty("EVENT_ID")) {
				MkkLogger.log(MkkLevel.WARN, spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE).concat(" icin ilgili CA mesaji bulunamamistir."));
				throw new KSPException(ErrorConstants.POR05_errorCode, "Güncellenecek kayıt sistemde bulunamamaktadır.");
			}

			spin.setServiceName(MksServiceEnum.KAP4_LOT_CONVERSION_CANCEL_OPERATION);
			ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}