package tr.com.mkk.ksp.rightusing.kap;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KAPHKCancelProcessWS {

	public static void cancelProcess(SP spin) throws KSPException {
		try {
			SP spServiceInput = new SP();
			spServiceInput.put(KSPConstants.KAP_GENERAL_FIELD_EVENT_ID, spin.get(RightUsingConstants.KAP4_HK_PARAM_EVENT_ID));
			spServiceInput.setServiceName(MksServiceEnum.KAP4_GET_RELATED_CA_MESSAGE);

			SP spOutTemp = ServiceExecuter.execute(spServiceInput);
			if (!spOutTemp.existsAndNotEmpty("EVENT_ID")) {
				MkkLogger.log(MkkLevel.WARN, spin.getAsString(RightUsingConstants.MESSAGE_SENDER_REFERENCE).concat(" icin ilgili CA mesaji bulunamamistir."));
				throw new KSPException(ErrorConstants.POR05_errorCode, "Güncellenecek kayıt sistemde bulunamamaktadır.");
			}

			spin.setServiceName(MksServiceEnum.KAP4_SEC_RIGHT_USING_CANCEL_OPERATION);
			ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void deleteProcessDetail(SP paramSP, RightUsingInfo ruInfo, String purpose) throws KSPException {
		try {
			paramSP.put(RightUsingConstants.KAP4_HK_PARAM_RU_INFO_OID, ruInfo.getObjid());
			paramSP.put(RightUsingConstants.KAP4_HK_PARAM_REF_NO, ruInfo.getRefNo());
			paramSP.put(RightUsingConstants.MESSAGE_PURPOSE, purpose);
			paramSP.setServiceName(MksServiceEnum.KAP4_SEC_RIGHT_USING_DELETE_DETAIL_OPERATION);

			ServiceExecuter.execute(paramSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}