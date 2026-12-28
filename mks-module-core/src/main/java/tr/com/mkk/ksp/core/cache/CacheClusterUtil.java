package tr.com.mkk.ksp.core.cache;

import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.JmsUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksModuleCore)
public class CacheClusterUtil {

	public static void writeCacheContent(String instanceName, String entityName, String messageOid, String userCode) throws KSPException {
		try {
			String textMessage = CacheUtil.COMMAND_WRITE_CACHE_CONTENT + ";" + userCode + ";" + instanceName + ";" + entityName + ";" + messageOid;
			JmsUtil.sendObjectMessageToTopic(JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC, textMessage);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void resetHazelcast(String groupName, String messageOid, String userCode) throws KSPException {
		try {
			String textMessage = CacheUtil.COMMAND_HAZELCAST_RESET + ";" + userCode + ";" + groupName + ";" + messageOid;
			JmsUtil.sendObjectMessageToTopic(JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC, textMessage);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void refreshAllInstances(CacheConfig cacheConfig, boolean isCacheInvalidateBeforeLoad, boolean isUpdateCacheConfig, String messageOid, String objid, String groupName)
	        throws KSPException {
		try {
			if(cacheConfig == null) {
				MkkLogger.log(MkkLevel.INFO, "cacheConfig is null !!! >> messageOid = " + messageOid);
				return;
			}
			
			CacheRefreshMessage refreshMessage = new CacheRefreshMessage();
			refreshMessage.setCacheConfig(cacheConfig);
			refreshMessage.setGroupName(groupName);
			refreshMessage.setMessageOid(messageOid);
			refreshMessage.setObjid(objid);
			refreshMessage.setCacheInvalidateBeforeLoad(isCacheInvalidateBeforeLoad);
			refreshMessage.setUpdateCacheConfig(isUpdateCacheConfig);

			MkkLogger.log(MkkLevel.INFO, "Sending message to topic for reload [ " +cacheConfig.getClassName() + " ], with messageOid = " + messageOid);
			JmsUtil.sendObjectMessageToTopic(JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC, refreshMessage);
			
	        notifyMKS4Cache(refreshMessage);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void notifyMKS4Cache(CacheRefreshMessage refreshMessage) throws KSPException {
		try {
			if(BaseConstants.EVET.equals(CacheUtil.getGeneralParamValue(BaseConstants.GP_MKS4_SYNCHRONIZE_CACHE_RESET, BaseConstants.HAYIR))){
			     SP spIn = new SP();
					spIn.putObject("INPUT_OBJECT", refreshMessage);
					spIn.setServiceName(MksServiceEnum.MANAGEMENT_SYNCHRONIZE_CACHE_REFRESH);
					
					ServiceExecuter.execute(spIn);

			}
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.FATAL, "Sending message to MKS4 topic for reload [ " + refreshMessage.getCacheConfig().getClassName() 
					+ " ], with messageOid = " + refreshMessage.getMessageOid() + " has failed. " + e.getMessage());
		}
	}

	
	public static void makeCacheOperationOnAllInstances(String opType, CacheType cacheType, String cacheKey, String cacheObjectKey, Object cacheObject, long time2LiveInMinutes) throws KSPException {
		makeCacheOperationOnAllInstances(opType, cacheType, cacheKey, cacheObjectKey, cacheObject, time2LiveInMinutes, false);
	}

	public static void makeCacheOperationOnAllInstances(String opType, CacheType cacheType, String cacheKey, String cacheObjectKey, Object cacheObject, long time2LiveInMinutes, boolean isDBObject)
	        throws KSPException {
		try {
			CacheObjectOperation operation = new CacheObjectOperation();
			operation.setOpType(opType);
			operation.setCacheType(cacheType);
			operation.setCacheKey(cacheKey);
			operation.setCacheObject(cacheObject);
			operation.setCacheObjectKey(cacheObjectKey);
			operation.setTime2LiveInMinutes(time2LiveInMinutes);
			operation.setDBObject(isDBObject);

			JmsUtil.sendObjectMessageToTopic(JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC, operation);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@MksService(serviceName = MksServiceEnum.RELOAD_INSTANCE_CACHE)
	public static SP reLoadCacheForInstance(SP spin) throws Exception {
		try {
			String cacheClassName = spin.getAsString("CACHE_CLASS_NAME");
			String messageOid = spin.getAsStringNotFound("MESSAGE_OID");
			boolean isCacheInvalidateBeforeLoad = spin.get("IS_INVALIDATE").toBoolean();

			CacheUtil.refreshCacheForInstance(CacheConfigStorage.getCacheConfig(cacheClassName), isCacheInvalidateBeforeLoad, messageOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.RELOAD_INSTANCE_CACHE_BY_OBJID)
	public static SP reLoadCacheByObjidForInstance(SP spin) throws KSPException {
		try {
			String objid = spin.getAsString("OBJID");
			String cacheClassName = spin.getAsString("CACHE_CLASS_NAME");

			CacheUtil.refreshCacheObjectForInstance(cacheClassName, objid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}