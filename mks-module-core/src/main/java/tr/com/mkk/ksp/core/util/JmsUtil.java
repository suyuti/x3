/*
 * Created on 17.Mar.2005
 *
 */
package tr.com.mkk.ksp.core.util;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Properties;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.DeliveryMode;
import javax.jms.Destination;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.Queue;
import javax.jms.QueueConnection;
import javax.jms.QueueConnectionFactory;
import javax.jms.QueueSender;
import javax.jms.QueueSession;
import javax.jms.Session;
import javax.jms.Topic;
import javax.jms.TopicConnection;
import javax.jms.TopicConnectionFactory;
import javax.jms.TopicPublisher;
import javax.jms.TopicSession;

import org.apache.commons.lang3.StringUtils;

import com.ibm.mq.jms.MQQueue;
import com.ibm.msg.client.wmq.common.CommonConstants;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.cache.custom.QueueDefinition;
import tr.com.mkk.ksp.core.cache.custom.TopicDefinition;
import tr.com.mkk.ksp.core.conf.ConfigurationException;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import weblogic.jms.extensions.WLConnection;
import weblogic.jms.extensions.WLMessageProducer;
import weblogic.jms.extensions.WLQueueSession;

public class JmsUtil {
	private static final int DESTINATION_TYPE_QUEUE = 1;
	private static final int DESTINATION_TYPE_TOPIC = 2;
	private static final int REDELIVERY_LIMIT = 100;
	private static final String QUEUE_NAME_EMPTY = "QueueName must be defined";
	
	private JmsUtil() {
	}

	/**
	 * method sendMessageToQueue is overloaded since client that needs to send message to queue also want to set properties of a message
	 * 
	 * WL specific parameters set !!
	 * 
	 * @param queueName
	 * @param message
	 * @param prop
	 * @throws Exception
	 */
	public static void sendMessageToWLQueue(String queueName, Serializable message, Properties prop) throws KSPException {
		if (StringUtils.isEmpty(queueName))
			throw new IllegalArgumentException(QUEUE_NAME_EMPTY);

		try (WLConnection connection        = (WLConnection) getConnection(DESTINATION_TYPE_QUEUE, queueName);
		        WLQueueSession queueSession = (WLQueueSession) connection.createQueueSession(false, Session.AUTO_ACKNOWLEDGE);
		        WLMessageProducer sender    = (WLMessageProducer) queueSession.createProducer(getQueueDefinition(queueName).getQueue());) {

			setJMSConnectionParams(connection, queueName);

			sender.setRedeliveryLimit(REDELIVERY_LIMIT);
			Message messageToBeSent = null;
			if (message instanceof String)
				messageToBeSent = queueSession.createTextMessage((String) message);
			else
				messageToBeSent = queueSession.createObjectMessage(message);

			if (null != prop)
				setMessageProperties(messageToBeSent, prop);

			sender.send(messageToBeSent, DeliveryMode.PERSISTENT, Message.DEFAULT_PRIORITY, Message.DEFAULT_TIME_TO_LIVE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * method sendMessageToTVSQueue is overloaded since client that needs to send message to queue also want to set properties of a message
	 * 
	 * @param queueName
	 * @param message
	 * @param prop
	 * @throws Exception
	 */
	public static void sendMessageToQueue(String queueName, Serializable message, Properties prop) throws KSPException {
		if (StringUtils.isEmpty(queueName))
			throw new IllegalArgumentException(QUEUE_NAME_EMPTY);

		try (QueueConnection connection = (QueueConnection) getConnection(DESTINATION_TYPE_QUEUE, queueName);
		     QueueSession  queueSession = connection.createQueueSession(false, Session.AUTO_ACKNOWLEDGE);
		     QueueSender sender         = queueSession.createSender(getQueueDefinition(queueName).getQueue());) {

			Message messageToBeSent = null;
			if (message instanceof String)
				messageToBeSent = queueSession.createTextMessage((String) message);
			else
				messageToBeSent = queueSession.createObjectMessage(message);

			if (null != prop)
				setMessageProperties(messageToBeSent, prop);

			sender.send(messageToBeSent, DeliveryMode.PERSISTENT, Message.DEFAULT_PRIORITY, Message.DEFAULT_TIME_TO_LIVE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Sets JMS properties of Message
	 * 
	 * @param messageToBeSent
	 * @param properties
	 * @throws JMSException
	 */
	private static final void setMessageProperties(Message messageToBeSent, Properties properties) throws JMSException {
		if (null != properties) {
			Iterator<?> propIterator = properties.keySet().iterator();
			while (propIterator.hasNext()) {
				String propKey = (String) propIterator.next();
				messageToBeSent.setStringProperty(propKey, properties.getProperty(propKey, ""));
			}
		}
	}

	/**
	 * <li>shared method to get connection from JMS connection factory
	 * <li>caches Destination and Factory objects
	 * 
	 * @param destinationType
	 * @param destinationName
	 * @return
	 * @throws Exception
	 */
	private static final Connection getConnection(int destinationType, String destinationName) throws InterruptedException, JMSException {
		String factoryName;
		ConnectionFactory factory;
		Destination destination;
		if (destinationType == DESTINATION_TYPE_QUEUE) {
			QueueDefinition queueDefinition = getQueueDefinition(destinationName);
			factory = queueDefinition.getConnectionFactory();
			factoryName = queueDefinition.getQueueFactoryName();
			destination = queueDefinition.getQueue();
		}
		else if (destinationType == DESTINATION_TYPE_TOPIC) {
			TopicDefinition queueDefinition = getTopicDefinition(destinationName);
			factory = queueDefinition.getConnectionFactory();
			factoryName = queueDefinition.getTopicFactoryName();
			destination = queueDefinition.getTopic();
		}
		else
			throw new IllegalArgumentException("Destination type must be queue or topic");

		if (null == destination || null == factory)
			throw new IllegalArgumentException("factory : " + factoryName + ", destination:" + destinationName + " can not be null");

		if (destinationType == DESTINATION_TYPE_QUEUE)
			return ((QueueConnectionFactory) factory).createQueueConnection();
		else
			return ((TopicConnectionFactory) factory).createTopicConnection();
	}

	/**
	 * Opens a QueueConnection for the given queue name.
	 * 
	 * The caller is responsible for closing the connection. This is useful when a
	 * single connection/session needs to be reused for multiple sends.
	 * 
	 * @param queueName Name of the queue whose connection factory will be used.
	 * @return an open QueueConnection
	 * @throws InterruptedException
	 * @throws JMSException
	 */
	public static QueueConnection getQueueConnection(String queueName) throws InterruptedException, JMSException {
		return (QueueConnection) getConnection(DESTINATION_TYPE_QUEUE, queueName);
	}

	/**
	 * Creates a QueueSender for the given queue using the provided session.
	 * 
	 * The caller is responsible for closing the sender. This allows reusing a
	 * single sender for multiple sends, avoiding the cost of creating a new
	 * sender per message.
	 * 
	 * @param session Session taken from connection.
	 * @param queueName Name of the queue to which messages will be sent.
	 * @return an open QueueSender
	 * @throws JMSException
	 */
	public static QueueSender createQueueSender(QueueSession session, String queueName) throws InterruptedException, JMSException {
		return session.createSender(getQueueDefinition(queueName).getQueue());
	}

	/**
	 * Sends a message using the provided sender and session.
	 * 
	 * The sender is created by the caller (see {@link #createQueueSender}) and
	 * can be reused for multiple sends.
	 * 
	 * @param sender Sender to be used for sending.
	 * @param session Session used to create the message.
	 * @param message Any serializable object to be sent.
	 * @param prop Properties to be set on the message (may be null).
	 * @throws JMSException
	 */
	public static void sendMessage(QueueSender sender, QueueSession session, Serializable message, Properties prop) throws JMSException {
		Message messageToBeSent = null;
		if (message instanceof String) {
			messageToBeSent = session.createTextMessage((String) message);
		}
		else {
			messageToBeSent = session.createObjectMessage(message);
		}

		if (null != prop) {
			setMessageProperties(messageToBeSent, prop);
		}

		sender.send(messageToBeSent, DeliveryMode.PERSISTENT, Message.DEFAULT_PRIORITY, Message.DEFAULT_TIME_TO_LIVE);
	}

	/**
	 * Sends a message to the given queue using the provided session.
	 * 
	 * Connection and session management must be done by the caller of the method.
	 * This allows reusing a single connection/session for multiple sends, avoiding
	 * the cost of opening a new connection per message.
	 * 
	 * @param session Session taken from connection.
	 * @param queueName Name of the queue to which message will be sent
	 * @param message Any serializable object to be sent.
	 * @param prop Properties to be set on the message (may be null).
	 * @throws InterruptedException
	 * @throws JMSException
	 */
	public static void sendMessageToQueue(QueueSession session, String queueName, Serializable message, Properties prop) throws InterruptedException, JMSException {
		Queue queue = getQueueDefinition(queueName).getQueue();

		try (QueueSender sender = session.createSender(queue);) {

			Message messageToBeSent = null;
			if (message instanceof String) {
				messageToBeSent = session.createTextMessage((String) message);
			}
			else {
				messageToBeSent = session.createObjectMessage(message);
			}

			if (null != prop) {
				setMessageProperties(messageToBeSent, prop);
			}

			sender.send(messageToBeSent, DeliveryMode.PERSISTENT, Message.DEFAULT_PRIORITY, Message.DEFAULT_TIME_TO_LIVE);
		}
	}

	/**
	 * Connection and session management must be done by the caller of the method.
	 */
	protected static final void sendMessageToQueue(QueueSession session, String queueName, Serializable message) throws InterruptedException, JMSException {
		sendMessageToQueue(session, queueName, message, null);
	}

	/**
	 * Sends the given string to the given queue.
	 * 
	 * Connection and session management must be done by the caller of the method.
	 * 
	 * @param session Session taken from connection.
	 * @param queueName Name of the queue to which message will be sent
	 * @param message String to be sent
	 */
	public static void sendTextMessageToQueue(QueueSession session, String queueName, String message) throws InterruptedException, JMSException {
		sendMessageToQueue(session, queueName, message);
	}

	/**
	 * Connection and session management must be done by the caller of the method.
	 * 
	 * @param session Session taken from connection.
	 * @param queueName Name of the queue to which message will be sent
	 * @param message Any serializable object to be sent.
	 * @throws Exception
	 */
	public static void sendObjectMessageToQueue(QueueSession session, String queueName, Serializable message) throws InterruptedException, JMSException {
		sendMessageToQueue(session, queueName, message);
	}

	////////////////////// TOPIC RELATED METHODS //////////////////////////
	/**
	 * Connection and session management must be done by the caller of the method.
	 */
	protected static final void sendMessageToTopic(TopicSession session, String topicName, Serializable message) throws InterruptedException, JMSException {
		Topic topic = getTopicDefinition(topicName).getTopic();

		try (TopicPublisher publisher = session.createPublisher(topic);) {
			Message messageToBeSent = null;
			if (message instanceof String)
				messageToBeSent = session.createTextMessage((String) message);
			else
				messageToBeSent = session.createObjectMessage(message);

			publisher.publish(messageToBeSent, DeliveryMode.PERSISTENT, Message.DEFAULT_PRIORITY, Message.DEFAULT_TIME_TO_LIVE);
		}
	}

	public static void sendMessageToTopic(String topicName, Serializable message) throws InterruptedException, JMSException {
		if (StringUtils.isEmpty(topicName))
			throw new IllegalArgumentException("TopicName must be defined");

		try (TopicConnection connection = (TopicConnection) getConnection(DESTINATION_TYPE_TOPIC, topicName);
		     TopicSession topicSession  = connection.createTopicSession(false, Session.AUTO_ACKNOWLEDGE);
		     TopicPublisher publisher   = topicSession.createPublisher(getTopicDefinition(topicName).getTopic());) {

			Message messageToBeSent = null;
			if (message instanceof String)
				messageToBeSent = topicSession.createTextMessage((String) message);
			else
				messageToBeSent = topicSession.createObjectMessage(message);

			publisher.publish(messageToBeSent, DeliveryMode.PERSISTENT, Message.DEFAULT_PRIORITY, Message.DEFAULT_TIME_TO_LIVE);
		}
	}

	/**
	 * Sends the given serializable object to the given topic.
	 * 
	 * @param topicName Name of the topic to which message will be sent
	 * @param message Any serializable object to be sent.
	 */
	public static void sendObjectMessageToTopic(String topicName, Serializable message) throws InterruptedException, JMSException {
		sendMessageToTopic(topicName, message);
	}

	/**
	 * Sends the given string to the given topic.
	 * 
	 * @param topicName Name of the topic to which message will be sent
	 * @param message String to be sent
	 */
	public static void sendTextMessageToTopic(String topicName, String message) throws InterruptedException, JMSException {
		sendMessageToTopic(topicName, message);
	}

	public static void sendBistechMessageToQueue(String queueName, String message) throws InterruptedException, JMSException {
		if (StringUtils.isEmpty(queueName))
			throw new IllegalArgumentException(QUEUE_NAME_EMPTY);

		MQQueue queue = (MQQueue) getQueueDefinition(queueName).getQueue();
		queue.setTargetClient(CommonConstants.WMQ_CLIENT_NONJMS_MQ);

		try (QueueConnection connection = (QueueConnection) getConnection(DESTINATION_TYPE_QUEUE, queueName);
		     QueueSession queueSession  = connection.createQueueSession(false, Session.AUTO_ACKNOWLEDGE);
		     QueueSender  queueSender   = queueSession.createSender(queue);) {

			Message messageToBeSent = queueSession.createTextMessage(message);
			queueSender.send(messageToBeSent, DeliveryMode.PERSISTENT, Message.DEFAULT_PRIORITY, Message.DEFAULT_TIME_TO_LIVE);
		}
	}

	private static void setJMSConnectionParams(WLConnection connection, String queueName) {
		String reconnectBlockingMillis = null;
		String totalReconnectPeriodMillis = null;

		try {
			String connectionFactoryName = getQueueFactoryName(queueName);

			if (StringUtils.isNotEmpty(connectionFactoryName)) {
				switch (connectionFactoryName) {
				case "WL_JMS_XA_CONN_FACT":
					reconnectBlockingMillis = ConfigurationFacade.getInstance().getProperty("WL_RECONNECT_BLOCKING");
					totalReconnectPeriodMillis = ConfigurationFacade.getInstance().getProperty("WL_TOTAL_RECONNECT_PERIOD");
					break;
				case "BISTECH_JMS_CONN_FACT":
					reconnectBlockingMillis = ConfigurationFacade.getInstance().getProperty("BISTECH_RECONNECT_BLOCKING");
					totalReconnectPeriodMillis = ConfigurationFacade.getInstance().getProperty("BISTECH_TOTAL_RECONNECT_PERIOD");
					break;
				case "TVS_JMS_CONN_FACT":
					reconnectBlockingMillis = ConfigurationFacade.getInstance().getProperty("TVS_RECONNECT_BLOCKING");
					totalReconnectPeriodMillis = ConfigurationFacade.getInstance().getProperty("TVS_TOTAL_RECONNECT_PERIOD");
					break;
				default:
					break;
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured when getting client params from KSPConfig", e);
		}

		try {
			if (StringUtils.isNotBlank(reconnectBlockingMillis))
				connection.setReconnectBlockingMillis(Long.parseLong(reconnectBlockingMillis));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured when setting reconnectBlockingMillis parameter", e);
		}

		try {
			if (StringUtils.isNotBlank(totalReconnectPeriodMillis))
				connection.setTotalReconnectPeriodMillis(Long.parseLong(totalReconnectPeriodMillis));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured when setting totalReconnectPeriodMillis parameter", e);
		}
	}

	private static String getQueueFactoryName(String queueName) throws InterruptedException {
		return getQueueDefinition(queueName).getQueueFactoryName();
	}

	private static QueueDefinition getQueueDefinition(String queueName) throws InterruptedException {
		int tryCount = Integer.parseInt(CacheUtil.getGeneralParamValue("JMS_CACHED_DEF_TRY_COUNT", "10"));
		int waitTime = Integer.parseInt(CacheUtil.getGeneralParamValue("JMS_CACHED_DEF_WAIT_TIME", "1000"));
		int tryNumber = 1;
	
		QueueDefinition queueDef = null;
		while(tryNumber <= tryCount) {
			queueDef = (QueueDefinition) CacheHelper.getObject(QueueDefinition.CACHE_CLASS_NAME, queueName);

			if (queueDef == null) {
				MkkLogger.log(MkkLevel.INFO, "getQueueDefinition >> queueDef is null for : " + queueName + ", Try Number[ " + tryNumber + " ] Waiting Time[ " + waitTime + " ] msn");
				tryNumber++;
				Thread.sleep(waitTime);
			}
			else
				return queueDef;
		}
		
		throw new ConfigurationException("Queue definition not found in configuration file[" + JMSConstants.QUEUE_CONNECTION_FACTORIES_BIND_NAME + "] : " + queueName);
	}

	private static TopicDefinition getTopicDefinition(String topicName) throws InterruptedException {
		int tryCount = Integer.parseInt(CacheUtil.getGeneralParamValue("JMS_CACHED_DEF_TRY_COUNT", "100"));
		int waitTime = Integer.parseInt(CacheUtil.getGeneralParamValue("JMS_CACHED_DEF_WAIT_TIME", "1000"));
		int tryNumber = 1;
		
		TopicDefinition topicDef = null;
		while (tryNumber <= tryCount) {
			topicDef = (TopicDefinition) CacheHelper.getObject(TopicDefinition.CACHE_CLASS_NAME, topicName);

			if (topicDef == null) {
				MkkLogger.log(MkkLevel.INFO, "getTopicDefinition >> topicDef is null : Try Number[ " + tryNumber + " ] Waiting Time[ " + waitTime + " ] msn");
				tryNumber++;
				Thread.sleep(waitTime);
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "getTopicDefinition >> return topicDef for : " + topicName);
				return topicDef;
			}
		}

		throw new ConfigurationException("Topic definition not found in configuration file[" + JMSConstants.TOPIC_CONNECTION_FACTORIES_BIND_NAME + "] : " + topicName);
	}
	
}