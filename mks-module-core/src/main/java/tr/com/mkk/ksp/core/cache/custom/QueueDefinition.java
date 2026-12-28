package tr.com.mkk.ksp.core.cache.custom;

import javax.jms.ConnectionFactory;
import javax.jms.Queue;
import javax.jms.QueueConnectionFactory;
import javax.naming.Context;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.ksp.common.base.NamingContext;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@MksCacheable(cacheName = "QueueDefinitionCache", cacheType = CacheType.MAP, customCache = true)
public class QueueDefinition implements CustomCache {

	public static final String CACHE_CLASS_NAME = QueueDefinition.class.getName();

	@MksDisplayField(header = "Queue Name")
	private String queueName;

	@MksDisplayField(header = "Queue Factory Name")
	private String queueFactoryName;

	private ConnectionFactory connectionFactory;

	private Queue queue;

	public QueueDefinition() {
		super();
	}

	public QueueDefinition(String queueName, String queueFactoryName, ConnectionFactory connectionFactory, Queue queue) {
		super();
		this.queueName = queueName;
		this.queueFactoryName = queueFactoryName;
		this.connectionFactory = connectionFactory;
		this.queue = queue;
	}

	public String getQueueName() {
		return queueName;
	}

	public void setQueueName(String queueName) {
		this.queueName = queueName;
	}

	public String getQueueFactoryName() {
		return queueFactoryName;
	}

	public void setQueueFactoryName(String queueFactoryName) {
		this.queueFactoryName = queueFactoryName;
	}

	public ConnectionFactory getConnectionFactory() {
		return connectionFactory;
	}

	public void setConnectionFactory(ConnectionFactory connectionFactory) {
		this.connectionFactory = connectionFactory;
	}

	public Queue getQueue() {
		return queue;
	}

	public void setQueue(Queue queue) {
		this.queue = queue;
	}

	@Override
	public void loadCache() throws Exception {
		String[] queueFactoryDefinitions = ConfigurationFacade.getInstance().getArray(JMSConstants.QUEUE_CONNECTION_FACTORIES_BIND_NAME);
		String queueName, queueFactoryName = "";
		Queue queue;
		ConnectionFactory connectionFactory;
		Context context = NamingContext.getContext();
		String logPrefix;
		for (int i = 0; i < queueFactoryDefinitions.length; i++) {
			String[] queues = ConfigurationFacade.getInstance().getArray(queueFactoryDefinitions[i]);
			int queueCount = 0;
			for (int j = 0; j < queues.length; j++) {
				queueName = queues[j].trim();
				logPrefix = "QueueDefinition.loadCache >> QueueName[ " + queueName + " ] ";
				MkkLogger.log(MkkLevel.INFO, logPrefix + "loading...");
				queueFactoryName = queueFactoryDefinitions[i].trim();
				MkkLogger.log(MkkLevel.INFO, logPrefix + " QueueFactoryName [ " + queueFactoryName + " ] loaded");
				queue = (Queue) context.lookup(queueName);
				MkkLogger.log(MkkLevel.INFO, logPrefix + " Queue looked up");
				connectionFactory = (QueueConnectionFactory) context.lookup(queueFactoryName);
				MkkLogger.log(MkkLevel.INFO, logPrefix + " ConnectionFactory looked up");
				CacheHelper.putObjectForInstance(CacheType.MAP, CACHE_CLASS_NAME, new QueueDefinition(queueName, queueFactoryName, connectionFactory, queue), queueName);
				MkkLogger.log(MkkLevel.INFO, logPrefix + " is cached");
				queueCount++;
			}

			MkkLogger.log(MkkLevel.INFO, "QueueDefinition.loadCache >> " + queueCount + " queue loaded for " + queueFactoryName);
		}
	}
}