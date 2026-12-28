package tr.com.mkk.ksp.bistechintegration;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.bistech.orm.BistechMessages;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.MessageExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class BistechMessageExecuter extends MessageExecuter {

	public BistechMessageExecuter(int channel, String msgExecuteType, String msgExecuteQueue) {
		super(channel, msgExecuteType, msgExecuteQueue);
	}

	public SP process(SP spin) throws KSPException {
		SP executionSP = new SP();
		String senderReference = "";

		Session session = null;
		BistechMessages bistechMessage = null;

		try {
			session = HibernateUtil.getSession();

			executionSP.putAll(spin);

			senderReference = spin.existsKey("SENDER_REFERENCE") ? spin.getAsString("SENDER_REFERENCE") : "";

			bistechMessage = session.get(BistechMessages.class, spin.getAsString("BISTECH_MSG_OID"));

			MsgFunction msgFnc = CacheHelper.getCacheByOid(spin.getAsString("MSG_FUNC_OID"), MsgFunction.class);

			spin.put("PURPOSE", msgFnc.getMsgFunction());
			spin.put("TYPE", msgFnc.getMsgType().getMsgType());
			spin.put("MSG_TYPE", msgFnc.getMsgType().getMsgType());
			SP accessControlReturnSP = doAccessControl(spin);

			executionSP.putAll(accessControlReturnSP);
			executionSP.setServiceName(MksServiceEnum.valueOf("BISTECH_" + spin.getAsString("MSG_TYPE") + "_WS_HANDLER"));

			doActualExecution(executionSP);

		}
		catch (Exception ex) {
			String senderRef = bistechMessage != null ? bistechMessage.getSenderReference() : senderReference;
			if (executionSP.existsAndNotBlank("MSG_FUNCTION_OID") || executionSP.existsAndNotBlank("PURPOSE")) {
				MkkLogger.log(MkkLevel.WARN, "Bistech mesajinda hata olustu! SENDER_REFERENCE: " + senderRef + " ERROR: " + ex.getMessage(), ex);

				doErrorNotification(executionSP, new KSPException(ex), senderReference, BaseConstants.SOAP_FAULT_PURPOSE, true);
			}
			else {
				MkkLogger.log(MkkLevel.WARN, "Bistech mesajinda hata olustu! SENDER_REFERENCE: " + senderRef + " ERROR: " + ex.getMessage(), ex);
			}
		}

		return new SP();
	}

}