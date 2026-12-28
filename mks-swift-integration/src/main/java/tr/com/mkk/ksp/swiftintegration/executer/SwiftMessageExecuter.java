package tr.com.mkk.ksp.swiftintegration.executer;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.MessageExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class SwiftMessageExecuter extends MessageExecuter {

	public SwiftMessageExecuter(int channel, String executeType, String msgExecuteQueue) {
		super(channel, executeType, msgExecuteQueue);
	}

	public SP process(SP spIn) throws KSPException {
		SP executionSP = new SP();
		try {
			executionSP.putAll(spIn);

			try {
				SP accessContSP = doAccessControl(spIn);
				executionSP.putAll(accessContSP);
			}
			catch(KSPException ex) {
				MkkLogger.log(MkkLevel.WARN, "SwiftMessageExecuter_process, Referans: " + spIn.getAsString("SENDER_REFERENCE") + " - Mesaj oluşturulurken hata oluştu: " + ex.getMessage());
				throw ex;
			}
			executionSP.put("MSG_CHANNEL", channel.getId());
			executionSP.setServiceName(MksServiceEnum.valueOf(spIn.getAsString("TYPE") + "_WS_HANDLER"));
			executionSP.putAll(doActualExecution(executionSP));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			if (e instanceof KSPException)
				doErrorNotification(executionSP, (KSPException) e, spIn.existsKey("SENDER_REFERENCE") ? spIn.getAsString("SENDER_REFERENCE") : "", BaseConstants.SOAP_FAULT_PURPOSE, true);
			ExceptionHandler.throwException(e);
		}

		return executionSP;
	}
}