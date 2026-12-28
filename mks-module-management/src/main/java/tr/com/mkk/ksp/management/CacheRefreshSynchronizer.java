package tr.com.mkk.ksp.management;

import java.util.HashMap;
import java.util.Map;

import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheRefreshMessage;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


@Component(name = MksComponent.Management)
public class CacheRefreshSynchronizer {

	@MksService(serviceName = MksServiceEnum.MANAGEMENT_SYNCHRONIZE_CACHE_REFRESH)
	public void syncCacheRefresh(SP spIn) throws KSPException {
		try {
			// Default url ve secret key değerleri development branch'i ve mks4alpha'ya göre
			// verilmiştir.
			String serviceURL = CacheUtil.getGeneralParamValue(KSPConstants.GP_MKS4_CACHE_REFRESH_SERVICE_URL,
					"https://mks4alpha.mkk.com.tr/mks-core/cache/sync-refresh");
			int connTimeout = Integer.parseInt(CacheUtil
					.getGeneralParamValue(KSPConstants.GP_MKS4_LOGIN_SERVICE_CONN_TIMEOUT, "10000"));
			int readTimeout = Integer.parseInt(
					CacheUtil.getGeneralParamValue(KSPConstants.GP_MKS4_LOGIN_SERVICE_READ_TIMEOUT, "20000"));
			String mks4SecretKey = CacheUtil.getGeneralParamValue(KSPConstants.GP_MKS4_LOGIN_SECRET_KEY,
					"vkEMHn6nku5GdZ3Wn5gaTGw0zFobOB4RiPkRwZBovFrnmG+bnAfKXMKsk2geRBoD5XBSQoKe2++JaV3xhS+NOQ==");

			Map<String, String> headerParams = new HashMap<>();
			headerParams.put("secret", mks4SecretKey);

			CacheRefreshMessage inputObj = spIn.getAsObject(KSPConstants.PARAM_INPUT_OBJECT,
					CacheRefreshMessage.class);

			RestClientUtil.callPostMethod(serviceURL, connTimeout, readTimeout, inputObj, headerParams);
			
			MkkLogger.log(MkkLevel.INFO, "Request sent to MKS4 to synchronize cache refresh for [ " + inputObj.getCacheConfig().getClassName() 
					+ " ], with messageOid = " + inputObj.getMessageOid());
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	@MksService(serviceName = MksServiceEnum.MANAGEMENT_SYNCHRONIZE_CLEAR_SERVICE_CACHE)
	public void syncClearServiceCache(SP spIn) throws KSPException {
		
		try {
			// Default url ve secret key değerleri development branch'i ve mks4alpha'ya göre
			// verilmiştir.
			String serviceURL = CacheUtil.getGeneralParamValue(KSPConstants.GP_MKS4_CLEAR_SERVICE_CACHE_URL,
					"https://mks4alpha.mkk.com.tr/mks-core/cache/clear-service-cache");
			int connTimeout = Integer.parseInt(CacheUtil
					.getGeneralParamValue(KSPConstants.GP_MKS4_LOGIN_SERVICE_CONN_TIMEOUT, "10000"));
			int readTimeout = Integer.parseInt(
					CacheUtil.getGeneralParamValue(KSPConstants.GP_MKS4_LOGIN_SERVICE_READ_TIMEOUT, "20000"));
			String mks4SecretKey = CacheUtil.getGeneralParamValue(KSPConstants.GP_MKS4_LOGIN_SECRET_KEY,
					"vkEMHn6nku5GdZ3Wn5gaTGw0zFobOB4RiPkRwZBovFrnmG+bnAfKXMKsk2geRBoD5XBSQoKe2++JaV3xhS+NOQ==");

			Map<String, String> headerParams = new HashMap<>();
			headerParams.put("secret", mks4SecretKey);
			
			String serviceName = spIn.getAsString("SERVICE_NAME");

			RestClientUtil.callPostMethod(serviceURL, connTimeout, readTimeout, spIn, headerParams);
			MkkLogger.log(MkkLevel.INFO, "Request sent to MKS4 to clear service cache for [ " + serviceName + " ]");
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}
