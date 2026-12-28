package tr.com.mkk.ksp.ivr.executer;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.MessageExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class IVRMessageExecuter extends MessageExecuter {

	public IVRMessageExecuter(int channel) {
		super(channel);
	}

	public SP process(SP spin) throws KSPException {
		SP outgoingSP = null;
		SP executionSP = null;
		try {
			executionSP = new SP(spin);
			String xmlMessage = Tools.htmlToUnicode(spin.getAsString("OPERATIONS"));
			executionSP.remove("OPERATIONS");

			spin.put("XML", xmlMessage);
			SP accessContSP = doAccessControl(spin);
			spin.put("MESSAGE_OID", accessContSP.getAsString("MESSAGE_OID"));

			executionSP.put("XML", xmlMessage);
			executionSP.put("MESSAGE_ID", accessContSP.getAsString("MESSAGE_ID"));
			executionSP.put("MESSAGE_OID", accessContSP.getAsString("MESSAGE_OID"));
			executionSP.put("MSG_FUNCTION_OID", accessContSP.getAsString("MSG_FUNCTION_OID"));
			executionSP.put("SENDER_TYPE", accessContSP.getAsString("SENDER_TYPE"));
			executionSP.put("SENDER_MEMBER_OID", accessContSP.getAsString("SENDER_MEMBER_OID"));
			executionSP.setServiceName(MksServiceEnum.valueOf(spin.getAsString("TYPE") + "_IVR_DISPATCHER"));

			outgoingSP = doActualExecution(executionSP);
			outgoingSP.putAll(executionSP);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			doErrorNotification(executionSP, new KSPException(e), "", BaseConstants.IVR_SYSTEM_ERROR_NOTIF_PURPOSE, false);
			ExceptionHandler.throwException(e);
		}

		return outgoingSP;
	}
}