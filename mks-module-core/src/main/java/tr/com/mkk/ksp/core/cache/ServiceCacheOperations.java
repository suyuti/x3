package tr.com.mkk.ksp.core.cache;

import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.MksServiceContent;
import tr.com.mkk.ksp.common.base.MksServiceRepository;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksModuleCore)
public class ServiceCacheOperations {

	private static final String KEY_SEPERATOR = "~";

	public static void putServiceResult(String serviceName, String inputParamKey, String inputParamValue, SP serviceResult) throws Exception {
		MksServiceContent mksServiceContent = MksServiceRepository.getService(serviceName);
		if (mksServiceContent.getCacheTTLInMinutes() > 0)
			CacheHelper.putObjectForInstance(CacheType.HAZELCAST, getServiceCacheKey(serviceName), serviceResult, getServiceRequestKey(inputParamKey, inputParamValue),
			        mksServiceContent.getCacheTTLInMinutes());
		else
			CacheHelper.putObjectForInstance(CacheType.HAZELCAST, getServiceCacheKey(serviceName), serviceResult, getServiceRequestKey(inputParamKey, inputParamValue));
	}

	public static SP getServiceResult(String serviceName, String inputParamKey, String inputParamValue) throws Exception {
		return (SP) CacheHelper.getObject(CacheType.HAZELCAST, getServiceCacheKey(serviceName), getServiceRequestKey(inputParamKey, inputParamValue));
	}

	public static void invalidateServiceCache(String serviceName) throws Exception {
		CacheHelper.invalidateCacheStorage(CacheType.HAZELCAST, getServiceCacheKey(serviceName));
		notifyMKS4Cache(serviceName);
		MkkLogger.log(MkkLevel.INFO, "[ " + serviceName + " ] service result cache was invalidated.");
	}

	@MksService(serviceName = MksServiceEnum.SEE_CLEAR_SERVICE_CACHE)
	public SP clearServiceCache(SP spIn) throws KSPException {
		try {
			String serviceName = spIn.getAsString("SERVICE_NAME");

			// Invalidate cache content
			invalidateServiceCache(serviceName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static String getServiceRequestKey(String inputParamKey, String inputParamValue) {
		return inputParamKey.concat(KEY_SEPERATOR).concat(inputParamValue);
	}

	private static String getServiceCacheKey(String serviceName) {
		return MksServiceRepository.SERVICE_CACHE_PREFIX.concat(serviceName);
	}
	
	public static void notifyMKS4Cache(String serviceName) throws KSPException {
		try {
			if(BaseConstants.EVET.equals(CacheUtil.getGeneralParamValue(BaseConstants.GP_MKS4_SYNCHRONIZE_CACHE_RESET, BaseConstants.HAYIR))){
			    SP spIn = new SP();
				spIn.putObject("SERVICE_NAME", serviceName);
				spIn.setServiceName(MksServiceEnum.MANAGEMENT_SYNCHRONIZE_CLEAR_SERVICE_CACHE);

				ServiceExecuter.execute(spIn);

			}
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.FATAL, "Sending message to MKS4 topic for reloading service cache [ " + serviceName 
					+ " has failed. " + e.getMessage());
		}
	}
}