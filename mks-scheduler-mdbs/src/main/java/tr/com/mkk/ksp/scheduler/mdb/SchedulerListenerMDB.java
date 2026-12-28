package tr.com.mkk.ksp.scheduler.mdb;

import javax.annotation.Resource;
import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.ejb.MessageDrivenContext;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.ObjectMessage;
import javax.jms.TextMessage;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.ksp.common.QuartzUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.batch.BatchUtil;
import tr.com.mkk.ksp.common.engine.EngineConstant;
import tr.com.mkk.ksp.common.engine.EngineUtil;
import tr.com.mkk.ksp.common.enums.BatchType;
import tr.com.mkk.ksp.common.enums.EngineType;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheConfig;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheObjectOperation;
import tr.com.mkk.ksp.core.cache.CacheRefreshMessage;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.cache.HazelcastCacheStorage;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@MessageDriven(name = "SchedulerListenerMDB", activationConfig = {
        @ActivationConfigProperty(propertyName = "destinationType", propertyValue = JMSConstants.DESTINATION_TYPE_JMS_TOPIC),
        @ActivationConfigProperty(propertyName = "connectionFactoryJndiName", propertyValue = JMSConstants.CONNECTION_FACTORY_WL_FOREIGN),
        @ActivationConfigProperty(propertyName = "destinationJndiName", propertyValue = JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC) })

@TransactionManagement(TransactionManagementType.CONTAINER)
public class SchedulerListenerMDB implements MessageListener {

	@Resource
	private MessageDrivenContext context;

	@TransactionAttribute(value = TransactionAttributeType.SUPPORTS)
	public void onMessage(Message message) {
		String tid = null;
		SP spin;
		String serviceName = null;
		String queueName = null;
		try {
			queueName = message.getJMSDestination().toString();
			String className = this.getClass().getName();
			tid = message.getStringProperty("TID");

			if (tid != null) {
				MkkLogger.log(MkkLevel.INFO, "<tid>" + tid + "</tid> mesaj islenmeye basliyor.");
			}

			if (message instanceof TextMessage) {
				String incomingMessage = ((TextMessage) message).getText();
				String[] params = incomingMessage.split(";");
				String errorDescription = "";
				String subject = "";
				String messageText = "";
				String screenName = "EngineCronControl";
				boolean isAdmin = false;
				String instanceName = ConfigurationFacade.getInstance().getProperty("serverName");

				try {
					if (QuartzUtil.SCHEDULER_BATCH_COMMAND_RESET.equals(params[0])) {
						String batchTypeParam = params[1];
						String userCode = params[2];
						BatchType batchType = BatchType.valueOf(batchTypeParam);
						BatchUtil.shutDownScheduler(userCode,batchType);
						BatchUtil.initializeBatch(batchType);
						isAdmin = BatchUtil.isBatchAdmin(batchType);
						subject = "Periyodik İşlem Reset";
						messageText = "Periyodik İşlemler başarıyla yeniden yüklendi.";
						screenName = "CacheManager";
					}
					else if (EngineConstant.SCHEDULER_ENGINE_COMMAND_RESET.equals(params[0])) {
						String engineTypeStr = params[1];
						String userCode = params[2];
						EngineType engineType = EngineType.valueOf(engineTypeStr);
						EngineUtil.stopScheduler(engineType, userCode);
						EngineUtil.initializeEngine(engineType);
						isAdmin = EngineUtil.isEngineAdmin(engineType);
						subject = "Motor Reset";
						messageText = engineType.getEngineDesc() + " Motorlar başarıyla yeniden yüklendi.";

					}
					else if (EngineConstant.SCHEDULER_ENGINE_INTERRUPT.equals(params[0])) {
						String engineTypeStr = params[1];
						String engineOid = params[2];
						EngineType engineType = EngineType.valueOf(engineTypeStr);

						if (EngineUtil.isEngineEnabled(engineType)) {
							EngineUtil.interruptEngine(engineOid);

							MkkLogger.log(MkkLevel.INFO, "CurrentlyExecutingJobs on instance: " + EngineUtil.getInstanceId() + "\n" + EngineUtil.getCurrentlyExecutingJobs(engineType));
						}
					}
					else if (CacheUtil.COMMAND_HAZELCAST_RESET.equals(params[0])) {
						isAdmin = CacheUtil.isHazelcastAdminInstance();
						if (isAdmin) {
							String groupName = params[2];
							String messageOid = params[3];
							String instanceGroupName = HazelcastCacheStorage.getInstance().getGroupName();
							if (StringUtils.isNotBlank(groupName) && !groupName.equals(instanceGroupName)) {
								MkkLogger.log(MkkLevel.INFO, "Hedef grup olmadigindan Hazelcast yenilenmedi. Hedef Grup:" + groupName + " Instance Grup :" + instanceGroupName);
								return;
							}

							// Operation
							CacheUtil.initializeHazelcast(messageOid);

							// Notification çıkmasın
							subject = "Hazelcast Reset";
							messageText = "[ " + instanceName + " ] için Hazelcast resetlenmiştir.";
						}
						else
							MkkLogger.log(MkkLevel.INFO, "Admin olmadığı için Hazelcast yenilenmedi !");

					}
					else if (CacheUtil.COMMAND_WRITE_CACHE_CONTENT.equals(params[0])) {
						isAdmin = CacheUtil.isHazelcastAdminInstance();
						String instanceNameParam = params[2];
						String entityName = params[3];
						String messageOid = params[4];

						CacheConfig cacheConfig = CacheHelper.getCacheConfig(entityName);
						if ((StringUtils.isBlank(instanceNameParam) || instanceNameParam.equals(instanceName)) &&
								cacheConfig.getCacheType().equals(CacheType.MAP) || (cacheConfig.getCacheType().equals(CacheType.HAZELCAST) && isAdmin)) {

							CacheUtil.writeCacheContent(entityName, messageOid);
						}

						subject = "Cache İçeriği Yazma";
						messageText = "[ " + instanceName + " ] için cache içeriği yazma işlemi tamamlanmıştır.";
					}
					else if (BaseConstants.COMMAND_INIT_SIGN_UTIL.equals(params[0])) {
						// Call service because of "Unable to locate current JTA transaction"
						SP initSP = new SP();
						initSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_INITIALIZE_SIGN_UTIL);
						ServiceExecuter.executeInNewTx(initSP);

						MkkLogger.log(MkkLevel.INFO, "[ " + instanceName + " ] İmza kütüphanesi (SignUtil) yenilenmiştir.");
					}
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.ERROR, "QUARTZ_RESET_ERROR: " + Tools.stackTraceToString(e));
					errorDescription = e.getMessage();
				}

				if (isAdmin) {
					SP messageSP = new SP();
					messageSP.setServiceName(MksServiceEnum.INFO_MESSAGE_CREATE_USER_MESSAGE);
					messageSP.put("MBR_USERCODE", params[1]);
					messageSP.put("NOTIF_SCREEN_CODE", screenName);
					messageSP.put("SENDER", params[1]);
					messageSP.put("MSG_SUBJECT", subject);
					messageSP.put("MSG_PRIORITY", "2");
					messageSP.put("MESSAGE", messageText + (!errorDescription.equals("") ? " \nAlınan hata: " + errorDescription : ""));
					ServiceExecuter.executeInNewTx(messageSP);
				}
			}
			else if (message instanceof ObjectMessage) {
				ObjectMessage objectMessage = (ObjectMessage) message;

				if (objectMessage.getObject() instanceof CacheRefreshMessage) {
					CacheRefreshMessage cacheRefreshMessage = (CacheRefreshMessage) objectMessage.getObject();
					CacheUtil.refreshCacheForMDB(cacheRefreshMessage);
				}
				else if (objectMessage.getObject() instanceof CacheObjectOperation) {
					CacheObjectOperation cacheObjectOperation = (CacheObjectOperation) objectMessage.getObject();
					CacheUtil.makeCacheObjectOperationForMDB(cacheObjectOperation);
				}
				else {
					spin = (SP) objectMessage.getObject();
					if (spin.existsAndNotBlank(KSPConstants.EXECUTE_SP)) {
						ServiceExecuter.execute(spin);
						return;
					}

					String type = spin.getAsString("TYPE");
					String operation = spin.getAsString("OPERATION");
					String jobOid = spin.getAsString("JOB_OID");
					serviceName = spin.getServiceName();
				
					if(operation.equals("INTERRUPT")) {
						boolean isQuartzEnabled = false;
						if(type.equals(BatchType.BATCH.toString()))
							isQuartzEnabled = BatchUtil.isBatchEnabled(BatchType.BATCH);
						else if(type.equals(BatchType.BATCH_TVS.toString()))
							isQuartzEnabled = BatchUtil.isBatchAdmin(BatchType.BATCH_TVS);
							
						if(isQuartzEnabled)
							BatchUtil.interruptJob(jobOid);
					}
				}
			}
			else
				throw new IllegalArgumentException("Incorrect message received by " + className);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		finally {
			if (!StringUtils.isEmpty(serviceName)) {
				if (tid != null)
					MkkLogger.log(MkkLevel.INFO, "processQueueMessage : <tid>" + tid + "</tid><q>" + queueName + "</q><s>" + serviceName + "</s> mesaj islendi.");
				else
					MkkLogger.log(MkkLevel.INFO, "processQueueMessage : <q>" + queueName + "</q><s>" + serviceName + "</s> mesaj islendi.");
			}
			else if (tid != null) {
				MkkLogger.log(MkkLevel.INFO, "<tid>" + tid + "</tid> mesaj islendi.");
			}
		}
	}
}