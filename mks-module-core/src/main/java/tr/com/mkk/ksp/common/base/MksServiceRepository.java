package tr.com.mkk.ksp.common.base;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.annotations.RestService;
import tr.com.mkk.ksp.core.annotations.UtilityService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.ReflectionsUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksModuleCore)
public class MksServiceRepository {
	
	private static final Map<String, MksServiceContent> serviceContentMap = new HashMap<>();
	
	public static final String SERVICE_CACHE_PREFIX = "SERVICE_CACHE_";

	public static MksServiceContent getService(MksServiceEnum serviceNameEnum) {
		return getService(serviceNameEnum.toString());
	}

	public static MksServiceContent getService(String serviceName) {
		try {
			if (StringUtils.isNotBlank(serviceName)) {
				MksServiceContent serviceContent = serviceContentMap.get(serviceName);
				if (serviceContent != null)
					return serviceContent;
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured while getting [" + serviceName + "] serviceContent", e);
			return null;
		}

		MkkLogger.log(MkkLevel.WARN, "[" + serviceName + "] serviceContent couldn't find");
		return null;
	}

	public static void addService(MksServiceContent serviceContent) {
		try {
			serviceContentMap.put(serviceContent.getServiceName().toString(), serviceContent);
		}
		catch (Exception e) {
			throw new RuntimeException("[ " + serviceContent.getServiceName().toString() + " ] MksServiceContent couldn't put to cache !", e);
		}
	}

	public static void removeService(String serviceName) {
		try {
			serviceContentMap.remove(serviceName);
		}
		catch (Exception e) {
			throw new RuntimeException("[ " + serviceName + " ] MksServiceContent couldn't remove from cache !", e);
		}
	}

	public static int getServiceCount() {
		return serviceContentMap.size();
	}

	public static List<String> getServiceNameList() {
		return new ArrayList<>(serviceContentMap.keySet());
	}

	public static Collection<MksServiceContent> getMKSServiceList() {
		return serviceContentMap.values();
	}

	public static boolean isServiceExist(String serviceName) {
		return getService(serviceName) != null;
	}

	public static void loadServices() {
		try {
			int totalServiceCount   = 0;
			int onlineServiceCount  = 0;
			int remoteServiceCount  = 0;
			int utilityServiceCount = 0;
			int restServiceCount    = 0;
			int disableRemoteServiceCount = 0;
			long t1 = System.currentTimeMillis();
			MkkLogger.log(MkkLevel.INFO, "MKS Services are loading...");
			Set<Class<?>> annotated = ReflectionsUtil.getMksReflections().getTypesAnnotatedWith(Component.class);
			MksService mksServiceMethod;
			MksServiceContent mksServiceContent;
			for (Class<?> clazz : annotated) {
				for (Method method : clazz.getMethods()) {
					if (method.getAnnotations().length > 0) {
						mksServiceContent = new MksServiceContent();
						for (Annotation annotation : method.getAnnotations()) {
							if (annotation instanceof RemoteService) {
								if (((RemoteService) annotation).isRemoteAccess()) {
									mksServiceContent.setRemoteAccess(true);
									remoteServiceCount++;
								}
								else {
									disableRemoteServiceCount++;
									MkkLogger.log(MkkLevel.INFO, clazz.getName() + " : " + method.getName() + " >> isRemoteAccess = false");
								}
							}
							else if (annotation instanceof OnlineService) {
								mksServiceContent.setOnlineService(true);
								onlineServiceCount++;
							}
							else if (annotation instanceof UtilityService) {
								mksServiceContent.setUtilityService(true);
								utilityServiceCount++;
							}
							else if (annotation instanceof RestService) {
								mksServiceContent.setRestService(true);
								String allowedChannelIds = ((RestService) annotation).allowedChannelNames();
								if(StringUtils.isNotBlank(allowedChannelIds))
									mksServiceContent.setRestServiceChannelList(Arrays.asList(allowedChannelIds.split(",")));
								
								restServiceCount++;
							}
							else if (annotation instanceof MksService) {
								mksServiceMethod = (MksService) annotation;
								mksServiceContent.setServiceProperties(clazz.getName(), method.getName(), clazz.getAnnotation(Component.class), mksServiceMethod);
							}
						}

						if (mksServiceContent.getServiceName() != null) {
							addService(mksServiceContent);
							totalServiceCount++;
						}
					}
				}
			}

			String formatStr = "%n%-30s [%5d]";
			StringBuilder logBuilder = new StringBuilder();
			logBuilder.append("MKS Services loaded. ").append("Elapsed time = [ ").append((System.currentTimeMillis() - t1)).append(" ] msn ");
			logBuilder.append(String.format(formatStr, "Online Service Count", onlineServiceCount));
			logBuilder.append(String.format("%n%-30s [%5d] %-20s", "RemoteService Service Count", remoteServiceCount, "(Disabled Count : " + disableRemoteServiceCount + ")"));
			logBuilder.append(String.format(formatStr, "UtilityService Service Count", utilityServiceCount));
			logBuilder.append(String.format(formatStr, "Rest Service Count", restServiceCount));
			logBuilder.append(String.format(formatStr, "MKS Service Count", (totalServiceCount - utilityServiceCount - onlineServiceCount - remoteServiceCount- restServiceCount)));
			logBuilder.append("\n---------------------------------------------------------------- ");
			logBuilder.append(String.format(formatStr, "Total Service Count", totalServiceCount));
			logBuilder.append("\n---------------------------------------------------------------- ");
			
			MkkLogger.log(MkkLevel.INFO, logBuilder.toString());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.FATAL, "load_SERVICE_ERROR: ", e);
		}
	}

	public static SP listModulCacheServices(String componentName) {
		SP spOut = new SP();
		int index = 0;
		for (Map.Entry<String, MksServiceContent> entry : serviceContentMap.entrySet()) {
			if (entry.getValue().getComponentName().equals(componentName)) {
				spOut.put("SERVICES", index, "SERVICE_NAME", entry.getKey());
				index++;
			}
		}
		return spOut;
	}

	/**
	 * SERVICE_NAME = SEE_UPDATE_SERVICE Creates a new MksService or CallerService object without any service dependency within the given params in SP
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SEE_UPDATE_MKS_SERVICE)
	public SP updateService(SP spIn) throws KSPException {
		try {
			String serviceName = spIn.getAsString("SERVICE_NAME");
			String validatorMethodName = spIn.getAsString("VALIDATOR_METHOD_NAME");
			String queueName = spIn.getAsString("QUEUE_NAME");
			boolean isRemoteAccess = spIn.get("IS_REMOTE_ACCESS").toBoolean();
			boolean isSanitize = spIn.get("IS_SANITIZE").toBoolean();
			boolean isLogging = spIn.get("IS_LOGGING").toBoolean();
			boolean isCacheable = spIn.get("IS_CACHEABLE").toBoolean();
			String cacheableField = spIn.getAsString("CACHEABLE_FIELD");
			long cacheTTL = spIn.get("CACHE_TTL").toLong();

			MksServiceContent mksServiceContent = getService(serviceName);
			if (mksServiceContent == null) {
				MkkLogger.log(MkkLevel.INFO, "mksServiceContent is null!! Service name : " + serviceName);
				return null;
			}

			mksServiceContent.setServiceName(serviceName);
			mksServiceContent.setValidatorMethod(validatorMethodName);
			mksServiceContent.setQueueName(queueName);
			mksServiceContent.setRemoteAccess(isRemoteAccess);
			mksServiceContent.setSanitize(isSanitize);
			mksServiceContent.setLogging(isLogging);
			mksServiceContent.setCacheable(isCacheable);
			mksServiceContent.setCacheParamKey(cacheableField);
			mksServiceContent.setCacheTTLInMinutes(cacheTTL);

			// Remove old service
			removeService(serviceName);

			// Add new service
			addService(mksServiceContent);

			// Invalidate cache content
			CacheHelper.invalidateCacheStorage(CacheType.HAZELCAST, SERVICE_CACHE_PREFIX.concat(serviceName));
			MkkLogger.log(MkkLevel.INFO, "[ " + serviceName + " ] service result cache was invalidated.");
			
		}
		catch (Exception e) {
			throw new KSPException("MKS servisleri yüklenirken hata alınmıştır !", e);
		}

		return null;
	}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.CHECK_TABLE_SERVICE_EXISTS)
	public static SP checkTableServiceExists(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String tableName  = spIn.getAsString("TABLE_NAME");
			String columnName = spIn.getAsString("COLUMN_NAME");
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select distinct ").append(columnName).append(" as service ");
			queryBuilder.append("  from ").append(tableName);
			queryBuilder.append(" where ").append(columnName).append(" is not null ");
			queryBuilder.append("   and record_status = 'A'");
			
			if(tableName.equals("BATCH_DEFS") || tableName.equals("ENGINE_DEFS"))
				queryBuilder.append("   and APP_VERSION = 'MKS3'");
			
			List<String> serviceList = HibernateUtil.getSession().createSQLQuery(queryBuilder.toString()).list();
			
			StringBuilder serviceNameBuffer = new StringBuilder();
			for (String service : serviceList) {
				if (!MksServiceRepository.isServiceExist(service))
					serviceNameBuffer.append("\n").append("[" + service + "]");
			}
			
			spOut.put("SERVICE_LIST", serviceNameBuffer.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
}