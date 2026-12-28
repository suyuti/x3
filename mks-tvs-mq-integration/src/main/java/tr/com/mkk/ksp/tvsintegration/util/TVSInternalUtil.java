package tr.com.mkk.ksp.tvsintegration.util;

import java.util.List;

import javax.ejb.EJBException;
import javax.jms.Message;
import javax.jms.TextMessage;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.UtilityService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.tvsintegration.constants.TVSConstants;
import tr.com.mkk.ksp.tvsintegration.executer.TVSMessageExecuter;
import tr.com.mkk.ksp.tvsintegration.orm.SonicJmsMessages;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.TVSMQIntegration)
public class TVSInternalUtil {

	public static void processMessage(Message message) {

		String jmsMessageId = null;
		Session session = null;
		TextMessage textMessage = null;
		String senderReference = "";
		String textContent = "";

		try {
			session = HibernateUtil.getSession();

			if (message instanceof TextMessage) {

				textMessage = (TextMessage) message;

				senderReference = textMessage.getStringProperty("SENDER_REFERENCE");
				textContent = textMessage.getText();

				if (StringUtils.isNotBlank(senderReference)) {

					jmsMessageId = textMessage.getJMSMessageID();

					SonicJmsMessages comingJMSMessage = new SonicJmsMessages();
					comingJMSMessage.setJmsDestination(textMessage.getJMSDestination().toString());
					comingJMSMessage.setJmsFlag(TVSConstants.JMS_FLAG_BEFORE_CONFIRMATION);
					comingJMSMessage.setSenderReference(senderReference);
					comingJMSMessage.setPreparationDate(MKKDateTimeUtil.parseMKKDateFormattedString(textMessage.getStringProperty("PREPARATION_DATE")));
					comingJMSMessage.setMsgPurpose(textMessage.getStringProperty("PURPOSE"));
					comingJMSMessage.setMsgType(textMessage.getStringProperty("TYPE"));
					comingJMSMessage.setSenderUser(textMessage.getStringProperty("USER"));
					comingJMSMessage.setReceiverMember(textMessage.getStringProperty("RECEIVER_MEMBER"));
					comingJMSMessage.setSenderMember(textMessage.getStringProperty("SENDER_MEMBER"));
					comingJMSMessage.setJmsMessageId(textMessage.getJMSMessageID());
					comingJMSMessage.setJmsMessageSendTime(MKKDateTimeUtil.formatAsDateTimeSSS(message.getJMSTimestamp()));
					comingJMSMessage.setJmsMessageReceiveTime(MKKDateTimeUtil.formatAsDateTimeSSS(System.currentTimeMillis()));

					if (StringUtils.isNotEmpty(textContent)) {
						comingJMSMessage.setMessageText(HibernateUtil.stringToClob(textContent));
						MkkLogger.log(MkkLevel.INFO, "TvsInternalUtil >> processMessage, TakasMDB@ > SenderReference : " + senderReference + " mesaj: " + textContent);
					}
					else {
						MkkLogger.log(MkkLevel.INFO, "TvsInternalUtil >> processMessage, TakasMDB@ > SenderReference : " + senderReference + " : TextContent is empty !!");
						informMessageForMissingData(senderReference, "TextContent is empty !!");
					}

					session.save(comingJMSMessage);
					session.flush();

					MkkLogger.log(MkkLevel.INFO, "TvsInternalUtil >> processMessage, TakasMDB@ > jmsMessageId : " + jmsMessageId + " queue :" + textMessage.getJMSDestination().toString());
				}
				else {
					MkkLogger.log(MkkLevel.WARN, "TvsInternalUtil >> processMessage, TakasMDB@" + message.hashCode() + ": SenderReference is null !! Detail: \n" + textContent);

					informMessageForSenderReference(textMessage.toString());
				}
			}
			else {
				MkkLogger.log(MkkLevel.WARN, "TvsInternalUtil >> processMessage, TakasMDB@" + message.hashCode() + ": Message is not a TextMessage, Detail: \n" + message.toString());
			}
		}
		catch (Exception e) {
			try {
				StringBuilder strLog = new StringBuilder();
				strLog.append("TvsInternalUtil >> processMessage, TakasMDB@ > Mesaj aliminda hata !");
				strLog.append(" : [Mesaj_ID : ");
				strLog.append(textMessage != null ? textMessage.getJMSMessageID() : "" + "]");
				strLog.append(" Mesaj :\n");
				strLog.append(textMessage != null ? textMessage.getText() : "");

				MkkLogger.log(MkkLevel.WARN, strLog.toString(), e);
			}
			catch (Exception exx) {
				MkkLogger.log(MkkLevel.WARN, "TvsInternalUtil >> processMessage, TakasMDB@ > Mesaj aliminda hata ! Mesaj icerik alinamadi.", e);
			}
			throw new EJBException(e);
		}
	}

	/**
	 * SonicJmsMessages tablosunda processType='P' durumda olan kayıtlar paralel olarak işlenir.
	 * 
	 * @serviceName PROCESS_COMING_TVS_MESSAGE_PARALLEL
	 * @param inSp
	 * @return SP Exception
	 */
	@MksService(serviceName = MksServiceEnum.PROCESS_COMING_TVS_MESSAGE_PARALLEL)
	public SP processTvsMsgParallel(SP spin) throws KSPException {

		SP msg = new SP();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(
					"select sm.objid from SonicJmsMessages sm, MsgFunction mf, MsgType mt where sm.packageId is null and sm.msgPurpose = mf.msgFunction and mt.msgType = sm.msgType and mt.objid = mf.msgType.objid "
							+ " and sm.jmsFlag=:instStat and mf.processType = :processType order by sm.senderReference asc, mf.priority desc");
			query.setParameter("instStat", JMSConstants.JMS_FLAG_AFTER_CONFIRMATION);
			query.setParameter("processType", JMSConstants.MSG_EXECUTE_TYPE_PARALLEL);
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));

			List<?> list = query.list();

			spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			if (!list.isEmpty())
				PackageUtil.doObjidPackaging(list, Integer.parseInt(CacheUtil.getGeneralParamValue("TVS_ENGINE_PARALLEL_PACKAGE_SIZE", "100")), null,
				        JMSConstants.WEBLOGIC_JMS_TVS_MESSAGE_QUEUE, MksServiceEnum.PROCESS_COMING_TVS_MESSAGE_PARALLEL_EXECUTE_PACKAGE, SonicJmsMessages.class, false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return msg;
	}

	@MksService(serviceName = MksServiceEnum.PROCESS_COMING_TVS_MESSAGE_PARALLEL_EXECUTE_PACKAGE)
	public SP processTvsMsgParallelExecutePackage(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			SP msg = new SP();
			String messageBody = null;
			List<String> tvsList;
			String logPrefix = "TvsInternalUtil >> processTvsMsgParallelExecutePackage ";

			try {
				tvsList = (List<String>) PackageUtil.getPackageContent(spin.getAsString("PROCESS_PACKAGE_OID"));
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				PackageUtil.clearTablePackageOid(Investor.class, spin.getAsString("PROCESS_PACKAGE_OID"));

				spin.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				spin.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);

				return spin;
			}

			SonicJmsMessages message = null;

			for (int i = 0; i < tvsList.size(); i++) {

				try {

					message = session.get(SonicJmsMessages.class, tvsList.get(i));

					messageBody = HibernateUtil.clobToString(message.getMessageText());

					if (StringUtils.isNotBlank(messageBody)) {
						MkkLogger.log(MkkLevel.INFO, logPrefix + ", SENDER_REFERENCE: " + message.getSenderReference() + " mesajı paralel işleniyor.");

						msg.put("TVS_MSG_OID", message.getObjid());
						msg.put("XML", messageBody);
						msg.put("JMS_MESSAGE_ID", message.getJmsMessageId());
						msg.put("SENDER_REFERENCE", message.getSenderReference());
						msg.put("TYPE", message.getMsgType());
						msg.put("PURPOSE", message.getMsgPurpose());
						msg.put("SENDER", message.getSenderUser());
						msg.put("PREPARATION_DATE", MKKDateTimeUtil.formatAsMKKDate(message.getPreparationDate()));
						msg.put("SENDER_MEMBER", message.getSenderMember());
						msg.put("RECEIVER", message.getReceiverMember());

						msg.setServiceName(MksServiceEnum.PROCESS_COMING_TVS_MESSAGE_PARALLEL_EXECUTER);
						ServiceExecuter.executeInNewTx(msg);

						HibernateUtil.evict(message);
					}
					else {
						MkkLogger.log(MkkLevel.WARN, logPrefix + ", SENDER_REFERENCE: " + message.getSenderReference() + " mesaj içeriği boş! ");
					}

					msg.clear();
				}
				catch (Exception e) {
					if (message != null)
						MkkLogger.log(MkkLevel.WARN, logPrefix + ", TVS: Referans : " + message.getSenderReference() + " işlenemedi. Hata aldı :", e);

				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@UtilityService
	@MksService(serviceName = MksServiceEnum.PROCESS_COMING_TVS_MESSAGE_PARALLEL_EXECUTER)
	public SP tvsMessageParallelExecuter(SP spin) throws KSPException {
		try {
			spin.setServiceName(MksServiceEnum.SERVICE_COMING_MESSAGE_WSDISPATCHER);
			ServiceExecuter.execute(spin);
			MkkLogger.log(MkkLevel.INFO, "TvsInternalUtil >> tvsMessageParallelExecuter, SENDER_REFERENCE: " + spin.getAsString("SENDER_REFERENCE") + " mesaji queue ya atildi.");
			SP updateSP = new SP();
			updateSP.put("OBJID", spin.getAsString("TVS_MSG_OID"));
			updateSP.put("STATE_FLAG", JMSConstants.JMS_FLAG_FINISHED);
			updateSP.setServiceName(MksServiceEnum.SERVICE_TVS_MESSAGE_UPDATE);
			ServiceExecuter.execute(updateSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@UtilityService
	@MksService(serviceName = MksServiceEnum.PROCESS_COMING_TVS_MESSAGE_SERIAL_EXECUTER)
	public SP tvsMessageSerialExecuter(SP spin) throws KSPException {
		try {

			MkkLogger.log(MkkLevel.WARN, "TvsInternalUtil >> tvsMessageSerialExecuter, SENDER_REFERENCE: " + spin.getAsString("SENDER_REFERENCE") + " mesaji seri olarak islenmeye basladi.");

			processMessage(spin);

			MkkLogger.log(MkkLevel.WARN, "TvsInternalUtil >> tvsMessageSerialExecuter, SENDER_REFERENCE: " + spin.getAsString("SENDER_REFERENCE") + " mesaji seri olarak islendi.");

			SP updateSP = new SP();
			updateSP.put("OBJID", spin.getAsString("JMS_MESSAGE_OBJID"));
			updateSP.put("STATE_FLAG", JMSConstants.JMS_FLAG_FINISHED);
			updateSP.setServiceName(MksServiceEnum.SERVICE_TVS_MESSAGE_UPDATE);
			ServiceExecuter.execute(updateSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	@UtilityService
	@MksService(serviceName = MksServiceEnum.SERVICE_TVS_MESSAGE_UPDATE)
	public SP updateTVSMessageStatus(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			SonicJmsMessages tvsMessage = session.get(SonicJmsMessages.class, spin.getAsString("OBJID"));
			tvsMessage.setJmsFlag(spin.getAsString("STATE_FLAG"));
			session.update(tvsMessage);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	/**
	 * SonicJmsMessages tablosunda processType='S' durumda olan kayıtlar seri olarak işlenir.
	 * 
	 * @serviceName PROCESS_COMING_TVS_MESSAGE_SERIAL
	 * @param inSp
	 * @return SP Exception
	 */
	@UtilityService
	@MksService(serviceName = MksServiceEnum.PROCESS_COMING_TVS_MESSAGE_SERIAL)
	public SP processTvsMsgSerialWithoutMsgType(SP spin) throws KSPException {

		spin.put("IN_MSG_TYPE_QUERY", false);
		return processTvsMsgSerial(spin);
	}

	/**
	 * SonicJmsMessages tablosunda processType='S' durumda olan kayıtlar seri olarak işlenir.
	 * 
	 * @serviceName PROCESS_COMING_TVS_MESSAGE_SERIAL_WITH_MSG_TYPE
	 * @param inSp
	 * @return SP Exception
	 */

	@MksService(serviceName = MksServiceEnum.PROCESS_COMING_TVS_MESSAGE_SERIAL_WITH_MSG_TYPE)
	public SP processTvsMsgSerialWithMsgType(SP spin) throws KSPException {

		spin.put("IN_MSG_TYPE_QUERY", true);
		return processTvsMsgSerial(spin);
	}

	public SP processTvsMsgSerial(SP spin) throws KSPException {

		SP msg = new SP();
		Session session = null;
		String messageBody = null;

		try {

			session = HibernateUtil.getSession();

			boolean inMsgTypeQuery = spin.get("IN_MSG_TYPE_QUERY").toBoolean();

			String msgType = CacheUtil.getGeneralParamByKeyCode("TVS_SERIAL_MSG_TYPES", "").getKeyValue();

			String inQuery = "and mt.msgType ";
			if (inMsgTypeQuery) {
				inQuery = inQuery + " in (:msgTypeList) ";
			}
			else {
				inQuery = inQuery + " not in (:msgTypeList) ";
			}

			boolean hasMsgType = StringUtils.isNotBlank(msgType);
			String[] msgTypeList = msgType.split(",");

			Query<?> query = session.createQuery(
					"select sm from SonicJmsMessages sm, MsgFunction mf, MsgType mt where sm.msgPurpose = mf.msgFunction and mt.msgType = sm.msgType and mt.objid = mf.msgType.objid "
							+ " and sm.jmsFlag=:instStat and mf.processType = :processType " + (hasMsgType ? inQuery : "") + " order by mf.priority desc, sm.senderReference asc");
			query.setParameter("instStat", JMSConstants.JMS_FLAG_AFTER_CONFIRMATION);
			query.setParameter("processType", JMSConstants.MSG_EXECUTE_TYPE_SERIAL);
			if (hasMsgType) {
				query.setParameterList("msgTypeList", msgTypeList);
			}
			query.setMaxResults(Integer.parseInt(spin.getAsString("MAX_QUERY_COUNT")));

			List<?> list = query.list();

			spin.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); i++) {

				SonicJmsMessages message = (SonicJmsMessages) list.get(i);

				messageBody = HibernateUtil.clobToString(message.getMessageText());

				if (StringUtils.isNotBlank(messageBody)) {
					msg.put("XML", messageBody);
					msg.put("JMS_MESSAGE_ID", message.getJmsMessageId());
					msg.put("SENDER_REFERENCE", message.getSenderReference());
					msg.put("TYPE", message.getMsgType());
					msg.put("PURPOSE", message.getMsgPurpose());
					msg.put("SENDER", message.getSenderUser());
					msg.put("PREPARATION_DATE", MKKDateTimeUtil.formatAsMKKDate(message.getPreparationDate()));
					msg.put("SENDER_MEMBER", message.getSenderMember());
					msg.put("RECEIVER", message.getReceiverMember());
					msg.put("PROCESS_SERIAL", true);
					msg.put("JMS_MESSAGE_OBJID", message.getObjid());

					msg.setServiceName(MksServiceEnum.PROCESS_COMING_TVS_MESSAGE_SERIAL_EXECUTER);
					ServiceExecuter.executeInNewTx(msg);

					HibernateUtil.evict(message);
				}

				msg.clear();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return msg;
	}

	@UtilityService
	@MksService(serviceName = MksServiceEnum.SERVICE_COMING_MESSAGE_WSDISPATCHER, queueName = JMSConstants.WEBLOGIC_JMS_TVS_MESSAGE_QUEUE)
	public SP processMessage(SP spin) {

		try {
			MkkLogger.log(MkkLevel.INFO, "TvsInternalUtil >> processMessage, Referans : " + spin.getAsString("SENDER_REFERENCE") + " olan mesaj islenmeye baslaniyor!");

			String executeType = spin.existsAndNotBlank("PROCESS_SERIAL") ? JMSConstants.MSG_EXECUTE_TYPE_SERIAL : JMSConstants.MSG_EXECUTE_TYPE_PARALLEL;
			String executeQueue = new MsgFunctionModel().findByMsgFunction(spin.getAsString("PURPOSE")).getQueueName();

			TVSMessageExecuter executer = new TVSMessageExecuter(BaseConstants.CHANNEL_MOM, executeType, executeQueue);
			executer.process(spin);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		return null;
	}

	public static void informMessageForSenderReference(String textMessage) throws Exception {
		informMessage(TVSConstants.PURPOSE_NOTIFY_COMING_MESSAGE_REFERENCE_ERROR, null, textMessage);
	}

	public static void informMessageForMissingData(String senderReference, String textMessage) throws Exception {
		informMessage(TVSConstants.PURPOSE_NOTIFY_MISSING_DATA_ERROR, senderReference, textMessage);
	}

	private static void informMessage(String purpose, String senderReference, String textMessage) throws Exception {
		SP notifSP = new SP();
		notifSP.put("MESSAGE", textMessage.toString());
		notifSP.put("TYPE", KSPConstants.ORTAK_ISLEMLER);
		notifSP.put("PURPOSE", purpose);
		notifSP.put("SENDER_MEMBER", KSPConstants.TAKASBANK_CODE);
		notifSP.put("ERROR_CODE", ErrorConstants._0000_errorCode);

		if (StringUtils.isNotEmpty(senderReference))
			notifSP.put("SENDER_REFERENCE", senderReference);

		notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		ServiceExecuter.executeInNewTx(notifSP);
	}
}