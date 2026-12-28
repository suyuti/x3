package tr.com.mkk.ksp.kapintegration;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAP_CA_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_STATE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MessageChannelModel;
import tr.com.mkk.ksp.kapintegration.executer.KAPMessageExecuter;
import tr.com.mkk.ksp.kapintegration.internal.KAPConstants;
import tr.com.mkk.ksp.kapintegration.orm.KAPCaMessage;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Kap_Integration)
public class KAPMessageProcess {

	/**
	 * serviceName : KAP4_MESSAGE_PROCESS_ENGINE
	 * 
	 * @param spIn
	 * @return sendMsgSp
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.KAP4_MESSAGE_PROCESS_ENGINE)
	public SP messageProcessor(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			MessageChannel channel = new MessageChannelModel().findById(String.valueOf(BaseConstants.CHANNEL_KAP));

			Query<KAPCaMessage> query = session.createQuery("select km from KAPCaMessage km where km.messageState = :messageState order by km.senderReference asc");
			query.setParameter("messageState", KSPConstants.OP_STAT_GIRIS);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));

			List<KAPCaMessage> list = query.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			SP mfSP = getKAPGenericMessageFunction();
			for (KAPCaMessage kapCaMessage : list)
				executeKAPCaMessage(kapCaMessage, channel.isSynchronous(), mfSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.KAP4_WS_DISTPATCHER, queueName = JMSConstants.WEBLOGIC_JMS_KAP_MESSAGE_QUEUE)
	public SP wsDistpatcher(SP spin) throws KSPException {
		try {
			MkkLogger.log(MkkLevel.INFO, spin.getAsString("SENDER_REFERENCE") + " : mesaj islenmeye baslaniyor");

			KAPMessageExecuter executer = new KAPMessageExecuter(BaseConstants.CHANNEL_KAP, "", "");
			executer.process(spin);

			MkkLogger.log(MkkLevel.INFO, spin.getAsString("SENDER_REFERENCE") + " : mesaj islendi.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, spin.getAsString("SENDER_REFERENCE") + " : mesaj islenirken hata aldi !!", e);
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	/*
	 * KAP4_KAP_CA_MESSAGE_STAT_UPDATER
	 */
	@MksService(serviceName = MksServiceEnum.KAP4_KAP_CA_MESSAGE_STAT_UPDATER)
	public static SP updateKapCaMessage(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			KAPCaMessage kapCaMessage = session.get(KAPCaMessage.class, spin.getAsString(PARAM_KEY_KAP_CA_MESSAGE_OID));
			kapCaMessage.setMessageState(spin.getAsString(PARAM_KEY_MESSAGE_STATE));
			kapCaMessage.setErrorCode(spin.getAsStringNotFound(PARAM_KEY_ERROR_CODE));
			kapCaMessage.setErrorDesc(spin.getAsStringNotFound(PARAM_KEY_ERROR_DESC));
			kapCaMessage.setErrorDetails(HibernateUtil.stringToClob(spin.getAsStringNotFound(PARAM_KEY_ERROR_DETAILS)));
			
			session.update(kapCaMessage);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	public void executeKAPCaMessage(KAPCaMessage kapCaMessage, boolean isSynchronous, SP messageFunctionSP) throws KSPException {
		try {
			String messageBody = HibernateUtil.clobToString(kapCaMessage.getCaMessage());
			if (StringUtils.isEmpty(messageBody))
				return;

			if (messageFunctionSP == null)
				messageFunctionSP = getKAPGenericMessageFunction();

			SP spExecute = new SP();
			spExecute.setServiceName(MksServiceEnum.KAP4_WS_DISTPATCHER);

			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_XML, messageBody);
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_KAP_CA_MESSAGE_OID, kapCaMessage.getObjid());
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_ANNOUNCEMENT_ID, kapCaMessage.getAnnouncementId());
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_ANNOUNCEMENT_CATEGORY, kapCaMessage.getAnnouncementCategory());
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_ANNOUNCEMENT_TYPE, kapCaMessage.getAnnouncementType());
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_CORRECTION_FLAG, kapCaMessage.getCorrectionFlag());
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_CANCEL_FLAG, kapCaMessage.getCancelFlag());
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_EVENT_ID, kapCaMessage.getEventId());
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_EVENT_TYPE, kapCaMessage.getEventType());
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_ISSUER_TITLE, kapCaMessage.getIssuerTitle());
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_SUB_EVENT_TYPE, kapCaMessage.getSubEventType());
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_TYPE, kapCaMessage.getMessageType());
			spExecute.put(KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES, kapCaMessage.getMessagePurpose());
			spExecute.put("SENDER_REFERENCE", kapCaMessage.getSenderReference());
			spExecute.put("TYPE", messageFunctionSP.getAsString("MSG_TYPE"));
			spExecute.put("PURPOSE", messageFunctionSP.getAsString("MSG_FUNC_CODE"));
			spExecute.put("SENDER", KAPConstants.KAP4_USERNAME);
			spExecute.put("RECEIVED_DATE", MKKDateTimeUtil.formatAsMKKDate(kapCaMessage.getReceivedDate()));
			spExecute.put("SENDER_MEMBER", KAPConstants.KAP4_MEMBER);
			spExecute.put("PROCESS_QUEUE_NAME", messageFunctionSP.getAsString("MSG_QUEUE"));

			if (isSynchronous)
				wsDistpatcher(spExecute);
			else
				ServiceExecuter.executeInQueue(spExecute, messageFunctionSP.getAsString("MSG_QUEUE"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static SP getKAPGenericMessageFunction() throws KSPException {
		SP mfSP = new SP();
		mfSP.put("MSG_FUNC_CODE", KAPConstants.KAP4_GENERIC_MESSAGE_PUPOSE);
		mfSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		return ServiceExecuter.execute(mfSP);
	}
}