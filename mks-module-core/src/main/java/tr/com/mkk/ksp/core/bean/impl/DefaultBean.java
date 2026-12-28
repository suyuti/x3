package tr.com.mkk.ksp.core.bean.impl;

import java.util.Properties;

import javax.ejb.SessionContext;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.MksServiceContent;
import tr.com.mkk.ksp.common.base.MksServiceRepository;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.ConcurrentLogUtils;
import tr.com.mkk.ksp.core.util.JmsUtil;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.core.util.UUIDGenerator;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author memek
 */
public class DefaultBean {

	/**
	 * execute method uses ServicesExecutor.execute() method to execute the transaction.
	 * 
	 * Exceptions are handled via "ERROR" service in the return parameters.
	 * 
	 * @param spin
	 * @return
	 */
	public SP executeSP(SP spin, SessionContext context) {
		try {
			return ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			String messageOid = spin.getAsStringNotFound("MESSAGE_OID");
			String senderRef  = spin.getAsStringNotFound("SENDER_REFERENCE");
			
			StringBuilder logBuilder = new StringBuilder();
			logBuilder.append("executeSP: ");
			logBuilder.append("serviceName[ " + spin.getServiceName() + " ] ");
			if(StringUtils.isNotEmpty(messageOid))
				logBuilder.append("messageOid[ " + messageOid + " ] ");
			
			if(StringUtils.isNotEmpty(senderRef))
				logBuilder.append("senderRef[ " + senderRef + "] ");
			
			KSPException kspException = (e instanceof KSPException) ? (KSPException) e : new KSPException(e);
			if (!kspException.isExceptionHasLogged())
				MkkLogger.log(MkkLevel.ERROR, logBuilder + " error occured!!", e);

			SP errorParams = new SP();
			errorParams.setServiceName(MksServiceEnum.ERROR);
			errorParams.put("ERROR_CODE", kspException.getCode());
			errorParams.put("ERROR_TEXT", kspException.getMessage());
			errorParams.put("ERROR_STACK_TRACE", Tools.stackTraceToString(e));
			errorParams.put("ERROR_MUST_BE_RECOREVED", kspException.getMustBeRecovered());
			errorParams.put("ERROR_HAS_DYNAMIC_MESSAGE", kspException.hasDynamicMessage());
			errorParams.put("ERROR_IS_EXCEPTION_LOGGED", kspException.isExceptionHasLogged());
			context.setRollbackOnly();

			return errorParams;
		}
	}

	/**
	 * Executes the provided service in specific queue
	 * 
	 * @param spin
	 * @return
	 */
	public SP executeSPInQueue(SP spin, SessionContext context) {
		String messageOid      = spin.getAsStringNotFound("MESSAGE_OID");
		String queueName       = spin.getAsStringNotFound("SERVICE_QUEUE_NAME");
		String senderReference = spin.getAsStringNotFound("SENDER_REFERENCE");

		String serviceName = spin.getServiceName();
		MksServiceContent mksServiceContent = MksServiceRepository.getService(serviceName);

		StringBuilder logBuilder = new StringBuilder();

		try {
			String tid =  UUIDGenerator.getUUID();
			logBuilder.append("executeSPInQueue: ");
			logBuilder.append("tid[ " + tid + " ] ");
			logBuilder.append("serviceName[ " + serviceName + " ] ");
			
			if(StringUtils.isNotEmpty(messageOid))
				logBuilder.append("messageOid[ " + messageOid + " ] ");
			
			if(StringUtils.isNotEmpty(senderReference))
				logBuilder.append("senderRef[ " + senderReference + "] ");

			ConcurrentLogUtils.attachTransactionId(spin);

			if (null == mksServiceContent)
				throw new KSPException("DefaultBean > Unknown Service Name:" + serviceName);

			if (StringUtils.isBlank(queueName)) {
				if (StringUtils.isBlank(mksServiceContent.getQueueName()))
					throw new KSPException("DefaultBean > Unknown Queue Name for Service : " + serviceName);
				else
					queueName = mksServiceContent.getQueueName();
			}
			
			logBuilder.append("queueName[ " + queueName + "] ");

			MkkLogger.log(MkkLevel.INFO, logBuilder.toString() + "sending to queue...");

			Properties tidProp = new Properties();
			tidProp.setProperty("TID", tid);

			JmsUtil.sendMessageToWLQueue(queueName, spin, tidProp);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, logBuilder.toString() + " error was occured.", e);

			KSPException kspException = (e instanceof KSPException) ? (KSPException) e : new KSPException(e); 

			SP errorParams = new SP();
			errorParams.setServiceName(MksServiceEnum.ERROR);
			errorParams.put("ERROR_CODE", kspException.getCode());
			errorParams.put("ERROR_TEXT", kspException.getMessage());
			errorParams.put("ERROR_STACK_TRACE", Tools.stackTraceToString(e));
			errorParams.put("ERROR_MUST_BE_RECOREVED", kspException.getMustBeRecovered());
			errorParams.put("ERROR_HAS_DYNAMIC_MESSAGE", kspException.hasDynamicMessage());
			errorParams.put("ERROR_IS_EXCEPTION_LOGGED", kspException.isExceptionHasLogged());
			context.setRollbackOnly();

			return errorParams;
		}

		return null;
	}
}