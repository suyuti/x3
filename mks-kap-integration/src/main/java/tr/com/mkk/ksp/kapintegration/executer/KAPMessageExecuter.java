package tr.com.mkk.ksp.kapintegration.executer;

import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MSG_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.OP_STAT_HATA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAP_CA_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_STATE;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.MessageExecuter;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KAPMessageExecuter extends MessageExecuter {

	public KAPMessageExecuter(int channel, String executeType, String msgExecuteQueue) {
		super(channel, executeType, msgExecuteQueue);
	}

	public SP process(SP spIn) throws KSPException {
		SP executionSP = new SP();
		SP accessContSP = new SP();

		try {
			executionSP.putAll(spIn);
			accessContSP = doAccessControl(spIn);

			executionSP.put(MESSAGE_PARAM_MESSAGE_ID       , accessContSP.getAsString(MESSAGE_PARAM_MESSAGE_ID));
			executionSP.put(MESSAGE_PARAM_MESSAGE_OID      , accessContSP.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			executionSP.put(MESSAGE_PARAM_MSG_FUNCTION_OID , accessContSP.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID));
			executionSP.put(MESSAGE_PARAM_SENDER_USER_TYPE , accessContSP.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE));
			executionSP.put(MESSAGE_PARAM_SENDER_MEMBER_OID, accessContSP.getAsString(MESSAGE_PARAM_SENDER_MEMBER_OID));
			executionSP.put(MESSAGE_PARAM_MSG_CHANNEL      , channel.getId());
			executionSP.setServiceName(MksServiceEnum.KAP4_WS_HANDLER);

			doActualExecution(executionSP);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			KSPException kspExc = new KSPException(e);
			doErrorNotification(executionSP, kspExc, "", BaseConstants.KAP_FAULT_PURPOSE, false);

			// Update message status to error
			SP updateSP = new SP();
			updateSP.put(PARAM_KEY_KAP_CA_MESSAGE_OID , spIn.getAsString(PARAM_KEY_KAP_CA_MESSAGE_OID));
			updateSP.put(PARAM_KEY_MESSAGE_STATE      , OP_STAT_HATA);
			updateSP.put(PARAM_KEY_ERROR_CODE         , kspExc.getCode());
			updateSP.put(PARAM_KEY_ERROR_DESC         , e.getMessage());
			updateSP.put(PARAM_KEY_ERROR_DETAILS      , Tools.stackTraceToString(e));
			updateSP.setServiceName(MksServiceEnum.KAP4_KAP_CA_MESSAGE_STAT_UPDATER);

			ServiceExecuter.executeInNewTx(updateSP);
		}

		return accessContSP;
	}

}