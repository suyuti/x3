package tr.com.mkk.ksp.core.cache.custom;

import javax.jms.ConnectionFactory;
import javax.jms.QueueConnectionFactory;
import javax.jms.Topic;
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

@MksCacheable(cacheName = "TopicDefinitionCache", cacheType = CacheType.MAP, customCache = true)
public class TopicDefinition implements CustomCache {
	public static final String CACHE_CLASS_NAME = TopicDefinition.class.getName();

	@MksDisplayField(header = "Topic Name")
	private String topicName;

	@MksDisplayField(header = "Topic Factory Name")
	private String topicFactoryName;

	private ConnectionFactory connectionFactory;

	private Topic topic;

	public TopicDefinition() {
		super();
	}

	public TopicDefinition(String topicName, String topicFactoryName, ConnectionFactory connectionFactory, Topic topic) {
		super();
		this.topicName = topicName;
		this.topicFactoryName = topicFactoryName;
		this.connectionFactory = connectionFactory;
		this.topic = topic;
	}


	public String getTopicName() {
		return topicName;
	}

	public void setTopicName(String topicName) {
		this.topicName = topicName;
	}

	public String getTopicFactoryName() {
		return topicFactoryName;
	}

	public void setTopicFactoryName(String topicFactoryName) {
		this.topicFactoryName = topicFactoryName;
	}

	public ConnectionFactory getConnectionFactory() {
		return connectionFactory;
	}

	public void setConnectionFactory(ConnectionFactory connectionFactory) {
		this.connectionFactory = connectionFactory;
	}

	public Topic getTopic() {
		return topic;
	}

	public void setTopic(Topic topic) {
		this.topic = topic;
	}

	public void loadCache() throws Exception {
		String[] queueFactoryDefinitions = ConfigurationFacade.getInstance().getArray(JMSConstants.TOPIC_CONNECTION_FACTORIES_BIND_NAME);
		String topicName, topicFactoryName = "";
		Topic topic;
		ConnectionFactory connectionFactory;
		Context context = NamingContext.getContext();
		String logPrefix;
		for (int i = 0; i < queueFactoryDefinitions.length; i++) {
			String[] queues = ConfigurationFacade.getInstance().getArray(queueFactoryDefinitions[i]);
			int topicCount = 0;
			for (int j = 0; j < queues.length; j++) {
				topicName = queues[j].trim();
				logPrefix = "TopicDefinition.loadCache >> TopicName[ " + topicName + " ] ";
				MkkLogger.log(MkkLevel.INFO, logPrefix + "loading...");
				topicFactoryName = queueFactoryDefinitions[i].trim();
				MkkLogger.log(MkkLevel.INFO, logPrefix + " TopicFactoryName [ " + topicFactoryName + " ] loaded");
				topic = (Topic) context.lookup(topicName);
				MkkLogger.log(MkkLevel.INFO, logPrefix + " Topic looked up");
				connectionFactory = (QueueConnectionFactory) context.lookup(topicFactoryName);
				MkkLogger.log(MkkLevel.INFO, logPrefix + " ConnectionFactory looked up");
				CacheHelper.putObjectForInstance(CacheType.MAP, CACHE_CLASS_NAME, new TopicDefinition(topicName, topicFactoryName, connectionFactory, topic), topicName);
				MkkLogger.log(MkkLevel.INFO, logPrefix + " is cached");
				topicCount++;
			}
			
			MkkLogger.log(MkkLevel.INFO, "TopicDefinition.loadCache >> " + topicCount + " topic loaded for " + topicFactoryName);
		}
	}
}