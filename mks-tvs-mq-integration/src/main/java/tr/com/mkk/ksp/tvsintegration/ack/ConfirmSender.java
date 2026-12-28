package tr.com.mkk.ksp.tvsintegration.ack;

import java.util.List;
import java.util.Properties;

import javax.jms.QueueConnection;
import javax.jms.QueueSender;
import javax.jms.QueueSession;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.JmsUtil;
import tr.com.mkk.ksp.tvsintegration.constants.TVSConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author vdogan
 * 
 */
@Component(name = MksComponent.TVSMQIntegration)
public class ConfirmSender {

	/**
	 * 
	 * Alınan mesajlardan flag = C Before Confirmation olanları tarayıp bu mesajların referans numaralarına ilişkin mesaj atar ve ilgili kaydı KSP uygulaması tarafından okunabilecek T poziyonuna
	 * günceller.
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * 
	 */

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACK_SEND_MESSAGES)
	public SP sendMessages(SP inSP) throws Exception {
		Session session = null;
		Properties confirmProp = new Properties();
		QueueConnection connection = null;
		QueueSession queueSession = null;
		QueueSender sender = null;

		try {
			session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT OBJID, SENDER_REFERENCE, ");
			queryBuilder.append(getMsgTypePriority());
			queryBuilder.append(" 	    MSG_TYPE_PRIORITY ");
			queryBuilder.append("  FROM SONIC_JMS_MESSAGES MSG");
			queryBuilder.append(" WHERE MSG.RECORD_STATUS = 'A' ");
			queryBuilder.append("   AND MSG.JMS_FLAG = :instStat");
			queryBuilder.append(" ORDER BY MSG_TYPE_PRIORITY, MSG.SENDER_REFERENCE");

			NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter("instStat", TVSConstants.JMS_FLAG_BEFORE_CONFIRMATION);
			query.setMaxResults(Integer.parseInt(inSP.getAsString("MAX_QUERY_COUNT")));

			List<Object[]> list = query.list();

			inSP.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			Query updateQuery;
			String msgObjid;
			String senderReference;
			long t1, t2;

			// Tek connection/session/sender, döngü boyunca yeniden kullanılır.
			// Her mesaj için yeni connection/sender açmak yerine tek nesne ile tüm ACK'lar gönderilir.
			connection = JmsUtil.getQueueConnection(JMSConstants.TVS_JMS_TVSNQACKName);
			queueSession = connection.createQueueSession(false, javax.jms.Session.AUTO_ACKNOWLEDGE);
			sender = JmsUtil.createQueueSender(queueSession, JMSConstants.TVS_JMS_TVSNQACKName);

			for (Object[] result : list) {
				msgObjid = String.valueOf(result[0]);
				senderReference = String.valueOf(result[1]);

				t1 = System.currentTimeMillis();

				// Send ACK message to TVS
				confirmProp.clear();
				confirmProp.put("SENDER_REFERENCE", senderReference);
				try {
					JmsUtil.sendMessage(sender, queueSession, "", confirmProp);
				}
				catch (Exception e) {
					// Send başarısız oldu. Sender/session/connection bozulmuş olabilir; kapatıp yeniden açılır.
					// Bu mesaj C flag'inde kalır (DB update yapılmaz), sonraki cron'da tekrar denenir.
					MkkLogger.log(MkkLevel.WARN, "[ " + senderReference + " ] : ACK gönderilemedi, connection yenileniyor. Hata :", e);

					closeQuietly(sender);
					closeQuietly(queueSession);
					closeQuietly(connection);
					sender = null;
					queueSession = null;
					connection = null;

					// Yeniden açılamazsa tüm batch iptal edilir (sistem erişilemez durumda).
					connection = JmsUtil.getQueueConnection(JMSConstants.TVS_JMS_TVSNQACKName);
					queueSession = connection.createQueueSession(false, javax.jms.Session.AUTO_ACKNOWLEDGE);
					sender = JmsUtil.createQueueSender(queueSession, JMSConstants.TVS_JMS_TVSNQACKName);

					continue;
				}

				t2 = System.currentTimeMillis();

				// update message status
				updateQuery = session.createSQLQuery("UPDATE SONIC_JMS_MESSAGES SET JMS_FLAG = ? WHERE OBJID = ?");
				updateQuery.setParameter(1, TVSConstants.JMS_FLAG_AFTER_CONFIRMATION);
				updateQuery.setParameter(2, msgObjid);
				updateQuery.executeUpdate();
				session.flush();

				MkkLogger.log(MkkLevel.INFO, "[ " + senderReference + " ] : sendMessageToQueue : " + (t2 - t1) + " msn, updateMessageStatus : " + (System.currentTimeMillis() - t2) + " msn");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			closeQuietly(sender);
			closeQuietly(queueSession);
			closeQuietly(connection);
		}

		return new SP();
	}

	private static void closeQuietly(QueueSender sender) {
		if (sender != null) {
			try {
				sender.close();
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "ConfirmSender >> sender kapatilirken hata alindi.", e);
			}
		}
	}

	private static void closeQuietly(QueueSession queueSession) {
		if (queueSession != null) {
			try {
				queueSession.close();
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "ConfirmSender >> queueSession kapatilirken hata alindi.", e);
			}
		}
	}

	private static void closeQuietly(QueueConnection connection) {
		if (connection != null) {
			try {
				connection.close();
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "ConfirmSender >> connection kapatilirken hata alindi.", e);
			}
		}
	}

	private static String getMsgTypePriority() {
		String msgTypePriorityParam = CacheUtil.getGeneralParamByKeyCode("ACK_MSG_TYPE_PRIORITY", "").getKeyValue();
		StringBuilder queryBuilder = new StringBuilder();

		if (StringUtils.isNotBlank(msgTypePriorityParam)) {
			String[] msgTypePriorities = msgTypePriorityParam.split(",");

			String msgTypePriority;
			if (msgTypePriorities.length > 0) {
				for (int i = 0; i < msgTypePriorities.length; i++) {
					msgTypePriority = msgTypePriorities[i].trim();
					if (StringUtils.isNotBlank(msgTypePriority)) {
						queryBuilder.append("DECODE(MSG.MSG_TYPE,'" + msgTypePriorities[i].trim() + "', " + i + ", ");
					}
				}

				queryBuilder.append(" 999");

				for (int i = 0; i < msgTypePriorities.length; i++)
					queryBuilder.append(")");
			}
			else
				queryBuilder.append("1");
		}
		else
			queryBuilder.append("1");

		return queryBuilder.toString();
	}
}