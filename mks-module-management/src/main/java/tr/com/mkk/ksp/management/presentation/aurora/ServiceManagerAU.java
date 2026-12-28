package tr.com.mkk.ksp.management.presentation.aurora;

import java.math.BigDecimal;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.MksServiceContent;
import tr.com.mkk.ksp.common.base.MksServiceRepository;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.ServiceCacheOperations;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.JmsUtil;
import tr.com.mkk.ksp.management.internal.ManagementConstants;

public class ServiceManagerAU extends AuroraScreenUI implements ManagementConstants {

	/**
	 * AURORA SERVICE NAME = MKK_MANAGEMENT_GET_MKS_SERVICES
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_MKS_SERVICES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_MKS_SERVICES)
	public static CSBag getServiceList(CSBag inBag) throws CSException {
		CSBag bagOut = new CSBag();
		String serviceName = inBag.get("SERVICE_NAME").toString();
		String componentName = inBag.get("COMPONENT_NAME").toString();
		boolean isRemoteAccess = inBag.get("IS_REMOTE_ACCESS").toBoolean();
		boolean isSanitize = inBag.get("IS_SANITIZE").toBoolean();
		boolean isLogging = inBag.get("IS_LOGGING").toBoolean();
		boolean isCacheable = inBag.get("IS_CACHEABLE").toBoolean();

		List<MksServiceContent> allServiceList = new ArrayList<>();
		Collection<MksServiceContent> allServices = MksServiceRepository.getMKSServiceList();

		allServices.stream().forEach(mksServiceContent -> {
			if (StringUtils.isNotBlank(serviceName) && !mksServiceContent.getServiceName().toString().contains(serviceName)) {
				return;
			}
			if (StringUtils.isNotBlank(componentName) && !mksServiceContent.getComponentName().contains(componentName)) {
				return;
			}
			if (isRemoteAccess && !mksServiceContent.isRemoteAccess()) {
				return;
			}
			if (isSanitize && !mksServiceContent.isSanitize()) {
				return;
			}
			if (isLogging && !mksServiceContent.isLogging()) {
				return;
			}
			if (isCacheable && !mksServiceContent.isCacheable()) {
				return;
			}
			allServiceList.add(mksServiceContent);
		});

		for (MksServiceContent mksServiceContent : allServices) {
			if (StringUtils.isNotBlank(serviceName) && !mksServiceContent.getServiceName().toString().contains(serviceName))
				continue;

			if (StringUtils.isNotBlank(componentName) && !mksServiceContent.getComponentName().contains(componentName))
				continue;

			if (isRemoteAccess && !mksServiceContent.isRemoteAccess())
				continue;

			if (isSanitize && !mksServiceContent.isSanitize())
				continue;

			if (isLogging && !mksServiceContent.isLogging())
				continue;

			if (isCacheable && !mksServiceContent.isCacheable())
				continue;

			allServiceList.add(mksServiceContent);
		}

		Collections.sort(allServiceList, new Comparator<MksServiceContent>() {
			@Override
			public int compare(MksServiceContent o1, MksServiceContent o2) {
				Collator trCollator = Collator.getInstance(new Locale("tr", "TR"));
				if (o1 == null && o2 == null) {
					return 0;
				}
				else if (o1 == null) {
					return -1;
				}
				else if (o2 == null) {
					return 1;
				}
				else {
					return trCollator.compare(o1.getServiceName().toString(), o2.getServiceName().toString());
				}
			}
		});

		int index = 0;
		for (MksServiceContent serviceContent : allServiceList) {
			bagOut.put("SERVICE_TABLE", index, "COMPONENT_NAME", serviceContent.getComponentName());
			bagOut.put("SERVICE_TABLE", index, "SERVICE_NAME", serviceContent.getServiceName().toString());
			bagOut.put("SERVICE_TABLE", index, "CLASS_NAME", serviceContent.getClassName());
			bagOut.put("SERVICE_TABLE", index, "METHOD_NAME", serviceContent.getMethodName());
			bagOut.put("SERVICE_TABLE", index, "VALIDATOR_METHOD_NAME", serviceContent.getValidatorMethod());
			bagOut.put("SERVICE_TABLE", index, "QUEUE_NAME", serviceContent.getQueueName());
			bagOut.put("SERVICE_TABLE", index, "IS_REMOTE_ACCESS", serviceContent.isRemoteAccess());
			bagOut.put("SERVICE_TABLE", index, "IS_SANITIZE", serviceContent.isSanitize());
			bagOut.put("SERVICE_TABLE", index, "IS_LOGGING", serviceContent.isLogging());
			bagOut.put("SERVICE_TABLE", index, "IS_CACHEABLE", serviceContent.isCacheable());
			bagOut.put("SERVICE_TABLE", index, "CACHEABLE_FIELD", serviceContent.getCacheParamKey());
			bagOut.put("SERVICE_TABLE", index, "CACHE_TTL", serviceContent.getCacheTTLInMinutes());

			index++;
		}

		return bagOut;
	}

	/**
	 * AURORA SERVICE NAME = MKK_MANAGEMENT_RUN_MKS_SERVICES
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_RUN_MKS_SERVICES)
	public static CSBag runService(CSBag inBag) throws CSException {
		try {
			SP messageSP = createMessage(inBag, KSPConstants.MANAGE, PURPOSE_MANAGE_RUN_MKS_SERVICE);

			SP serviceSP = new SP();
			serviceSP.putAll(messageSP);

			BigDecimal maxRowCount = inBag.get("MAX_QUERY_COUNT").toBigDecimal();
			String serviceName;
			BigDecimal count = new BigDecimal(100);
			for (int i = 0; i < inBag.getSize("SERVICE_TABLE"); i++) {
				if (!inBag.get("SERVICE_TABLE", i, "SELECTION").toBoolean())
					continue;

				serviceName = inBag.get("SERVICE_TABLE", i, "SERVICE_NAME").toString();
				serviceSP.setServiceName(MksServiceEnum.valueOf(serviceName));

				if (maxRowCount.equals(BigDecimal.ZERO)) {
					maxRowCount = count;
				}

				serviceSP.put("MAX_QUERY_COUNT", maxRowCount);

				ServiceExecuter.execute(serviceSP);

				createScreenMessage(inBag, "Seçtiğiniz ilk servis başarıyla çalıştırılmıştır.");
				return inBag;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return new CSBag();
	}

	/**
	 * AURORA SERVICE NAME = MKK_MANAGEMENT_UPDATE_MKS_SERVICE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_UPDATE_MKS_SERVICE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_UPDATE_MKS_SERVICE)
	public static CSBag updateMksService(CSBag inBag) throws CSException {
		try {
			createMessage(inBag, KSPConstants.MANAGE, PURPOSE_MANAGE_UPDATE_MKS_SERVICE);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.SEE_UPDATE_MKS_SERVICE);
			for (int i = 0; i < inBag.getSize("SERVICE_TABLE"); i++) {
				if (!inBag.get("SERVICE_TABLE", i, "SELECTION").toBoolean())
					continue;

				serviceSP.put("SERVICE_NAME", inBag.get("SERVICE_TABLE", i, "SERVICE_NAME").toString());
				serviceSP.put("VALIDATOR_METHOD_NAME", inBag.get("SERVICE_TABLE", i, "VALIDATOR_METHOD_NAME").toString());
				serviceSP.put("QUEUE_NAME", inBag.get("SERVICE_TABLE", i, "QUEUE_NAME").toString());
				serviceSP.put("IS_REMOTE_ACCESS", inBag.get("SERVICE_TABLE", i, "IS_REMOTE_ACCESS").toBoolean());
				serviceSP.put("IS_SANITIZE", inBag.get("SERVICE_TABLE", i, "IS_SANITIZE").toBoolean());
				serviceSP.put("IS_LOGGING", inBag.get("SERVICE_TABLE", i, "IS_LOGGING").toBoolean());
				serviceSP.put("IS_CACHEABLE", inBag.get("SERVICE_TABLE", i, "IS_CACHEABLE").toBoolean());
				serviceSP.put("CACHEABLE_FIELD", inBag.get("SERVICE_TABLE", i, "CACHEABLE_FIELD").toString());
				serviceSP.put("CACHE_TTL", inBag.get("SERVICE_TABLE", i, "CACHE_TTL").toString());
				serviceSP.put(KSPConstants.EXECUTE_SP, true);

				JmsUtil.sendObjectMessageToTopic(JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC, serviceSP);

				createSuccessScreenMessage(inBag);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return new CSBag();
	}

	/**
	 * AURORA SERVICE NAME = MKK_MKS_SERVICE_NAMES
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MKS_SERVICE_NAMES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MKS_SERVICE_NAMES)
	public static CSBag getServiceNames(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int i = 0;
			List<String> serviceNameList = MksServiceRepository.getServiceNameList();
			if (!serviceNameList.isEmpty()) {
				Collections.sort(serviceNameList);
				for (String key : serviceNameList) {
					outBag.put("CORE_DATA", i, "CODE", key);
					outBag.put("CORE_DATA", i, "NAME", key);
					i++;
				}
			}
			else {
				List<MksServiceEnum> keyList = Arrays.asList(MksServiceEnum.values());
				Collections.sort(keyList, new Comparator<MksServiceEnum>() {
					@Override
					public int compare(MksServiceEnum o1, MksServiceEnum o2) {
						Collator trCollator = Collator.getInstance(new Locale("tr", "TR"));
						if (o1 == null && o2 == null) {
							return 0;
						}
						else if (o1 == null) {
							return -1;
						}
						else if (o2 == null) {
							return 1;
						}
						else {
							return trCollator.compare(o1.toString(), o2.toString());
						}
					}
				});

				for (MksServiceEnum mksService : keyList) {
					outBag.put("CORE_DATA", i, "CODE", mksService.toString());
					outBag.put("CORE_DATA", i, "NAME", mksService.toString());
					i++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * AURORA SERVICE NAME = MKK_MANAGEMENT_GET_MKS_COMPONENTS
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_MKS_COMPONENTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_MANAGEMENT_GET_MKS_COMPONENTS)
	public static CSBag getComponentList(CSBag inBag) throws CSException {
		CSBag bagOut = new CSBag();

		try {

			Collection<MksServiceContent> allServices = MksServiceRepository.getMKSServiceList();
			Iterator<MksServiceContent> iterator = allServices.iterator();

			MksServiceContent serviceContent;
			Set<String> componentNameSet = new TreeSet<>();
			while (iterator.hasNext()) {
				serviceContent = iterator.next();
				componentNameSet.add(serviceContent.getComponentName());
			}

			int index = 0;
			for (String componentName : componentNameSet) {
				bagOut.put("COMPONENTS", index, "0", componentName);
				bagOut.put("COMPONENTS", index, "1", componentName);
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagOut;
	}

	/**
	 * AURORA SERVICE NAME = MKK_MANAGEMENT_CLEAR_SERVICE_CACHE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_CLEAR_SERVICE_CACHE)
	public static CSBag clearServiceCache(CSBag inBag) throws CSException {
		try {
			createMessage(inBag, KSPConstants.MANAGE, PURPOSE_MANAGE_UPDATE_MKS_SERVICE);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.SEE_CLEAR_SERVICE_CACHE);
			for (int i = 0; i < inBag.getSize("SERVICE_TABLE"); i++) {
				if (!inBag.get("SERVICE_TABLE", i, "SELECTION").toBoolean())
					continue;

				serviceSP.put("SERVICE_NAME", inBag.get("SERVICE_TABLE", i, "SERVICE_NAME").toString());
				serviceSP.put(KSPConstants.EXECUTE_SP, true);

				JmsUtil.sendObjectMessageToTopic(JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC, serviceSP);
				
				ServiceCacheOperations.notifyMKS4Cache(inBag.get("SERVICE_TABLE", i, "SERVICE_NAME").toString());
				
				createSuccessScreenMessage(inBag);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return new CSBag();
	}

}