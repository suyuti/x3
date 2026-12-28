package tr.com.mkk.ksp.common.base;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.bean.MessageCreatorService;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.util.ReflectionsUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksModuleCore)
public class AuroraServiceRepository {

	private static final Map<String, AuroraServiceContent> serviceContentMap = new HashMap<>();

	public static AuroraServiceContent getService(AuroraServiceEnum serviceNameEnum) {
		return getService(serviceNameEnum.toString());
	}

	public static AuroraServiceContent getService(String serviceName) {
		try {
			if (StringUtils.isNotBlank(serviceName)) {
				AuroraServiceContent serviceContent = serviceContentMap.get(serviceName);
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

	public static void addService(AuroraServiceContent serviceContent) {
		try {
			serviceContentMap.put(serviceContent.getServiceName().toString(), serviceContent);
		}
		catch (Exception e) {
			throw new RuntimeException("[ " + serviceContent.getServiceName().toString() + " ] AuroraServiceContent couldn't put to cache !", e);
		}
	}

	public static void removeService(String serviceName) {
		try {
			serviceContentMap.remove(serviceName);
		}
		catch (Exception e) {
			throw new RuntimeException("[ " + serviceName + " ] AuroraServiceContent couldn't remove from cache !", e);
		}
	}

	public static int getServiceCount() {
		return serviceContentMap.size();
	}

	public static List<String> getServiceNameList() {
		return new ArrayList<>(serviceContentMap.keySet());
	}

	public static Collection<AuroraServiceContent> getAuroraServiceList() {
		return serviceContentMap.values();
	}

	public static boolean isServiceExist(String serviceName) {
		return getService(serviceName) != null;
	}

	public static void loadServices() throws KSPException {
		try {
			int totalServiceCount = 0;
			long t1 = System.currentTimeMillis();

			MkkLogger.log(MkkLevel.INFO, "Aurora Services are loading...");
			
			List<String> messageCreatorServiceList =  new ArrayList<>();
			
			// Get Aurora Classes
			Set<Method> allAuroraServices = ReflectionsUtil.getMksReflections().getMethodsAnnotatedWith(AuroraService.class);
			AuroraService auroraService;
			AuroraServiceContent serviceContent;
			for (Method method : allAuroraServices) {
				for (Annotation annotation : method.getAnnotations()) {
					auroraService = (AuroraService) annotation;	
					serviceContent = new AuroraServiceContent(auroraService.serviceName(), method.getDeclaringClass().getName(), auroraService.messagePurpose());
					
					addService(serviceContent);
					totalServiceCount++;
					
					// For using auto creating message for services
					if (auroraService.messagePurpose() != null && !auroraService.messagePurpose().equals(AuroraPurposeEnum.PURPOSE_EMPTY))
						messageCreatorServiceList.add(auroraService.serviceName().toString());
				}
			}

			StringBuilder logBuilder = new StringBuilder();
			logBuilder.append("Aurora Services loaded. ").append("Elapsed time = ").append((System.currentTimeMillis() - t1)).append(" msn. ");
			logBuilder.append("Total Service Count = ").append(totalServiceCount);
			
			MkkLogger.log(MkkLevel.INFO, logBuilder.toString());

			// Refresh service names
			MessageCreatorService.initialize(messageCreatorServiceList);
		}
		catch (Exception e) {
			throw new KSPException("Aurora servisleri yüklenirken hata alınmıştır !", e);
		}
	}
}