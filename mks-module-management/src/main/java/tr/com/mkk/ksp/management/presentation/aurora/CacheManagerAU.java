package tr.com.mkk.ksp.management.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CACHE_CLASS_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CACHE_NAME;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.dictionary.bean.ReferenceData;
import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.cache.enums.CacheLoadTime;
import tr.com.mkk.dao.cache.enums.CacheLoadType;
import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheConfig;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Cache Management services are handled here.
 * <li>Loads caches to screen (sorted)
 * <li>Resets cache(s)
 */

public class CacheManagerAU extends AuroraScreenUI {

	/**
	 * Aurora Service Name : MKK_MANAGEMENT_LOAD_CACHES loads cache combo in screen
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_LOAD_CACHES)
	public static CSBag loadCaches(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			if (inbag.existsBagKey("CACHE_TYPE") && inbag.get("CACHE_TYPE").toString().equals("1")) {
				int i = 0;
				List<CacheConfig> cacheConfigList = CacheHelper.getCacheConfigList();
				for (CacheConfig cacheConfig : cacheConfigList) {
					outBag.put("LIST", i, "CACHE_NAME", cacheConfig.getCacheName());
					outBag.put("LIST", i, "CLASS_NAME", cacheConfig.getClassName());
					outBag.put("LIST", i, "CACHE_TYPE", cacheConfig.getCacheType().toString());
					outBag.put("LIST", i, "CACHE_LOAD_TYPE", cacheConfig.getCacheLoadType().toString());
					outBag.put("LIST", i, "CACHE_LOAD_TIME", cacheConfig.getCacheLoadTime().toString());
					outBag.put("LIST", i, "CACHE_TTL", cacheConfig.getTtl());
					outBag.put("LIST", i, "CACHE_TIMEUNIT", cacheConfig.getTimeUnit().toString());
					outBag.put("LIST", i, "CACHE_INVALIDATE", cacheConfig.isCacheInvalidateBeforeLoad());

					i++;
				}
			}
			else {
				CSBag referenceDataListBag = ReferenceData.listForCombo(new CSBag());

				ArrayList<String> referenceDataList = new ArrayList<>();
				for (int rowNum = 0; rowNum < referenceDataListBag.getSize("CORE_DATA"); rowNum++)
					referenceDataList.add(referenceDataListBag.get("CORE_DATA", rowNum, 1).toString());

				Collections.sort(referenceDataList);

				int i = 0;
				for (String referenceDataName : referenceDataList)
					outBag.put("LIST", i++, "CACHE_NAME", referenceDataName);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * resets cache(s)<br>
	 * if cache class is given then specified cache will be refreshed <br>
	 * if <tt>ALL_CACHES</tt> then all caches except MksServiceCache will be refreshed
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_CACHE_RESET)
	public static CSBag cacheReset(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		try {
			SP messageSP = createMessage(inBag, KSPConstants.MANAGE, ManagementConstants.CACHE_MANAGER_PURPOSE);
			String messageOid = messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			if (inBag.existsBagKey("INIT_HAZELCAST")) {
				// Init hazelcast
				CacheUtil.initializeHazelcast(inBag.get("GROUP_NAME").toString(), messageOid, CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());

				outBag.put("CORE_MESSAGE", "Hazelcast başarılı bir şekilde yeniden yüklenmiştir.");
				outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
				return outBag;
			}

			boolean check = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_CACHE_CLASS_NAME); ++i) {
				if (inBag.get(PARAM_KEY_CACHE_CLASS_NAME, i, "CHECK").toBoolean()) {
					check = true;
					break;
				}
			}
			if (!check && !inBag.existsBagKey("IS_ALL_CACHE")) {
				outBag.put("CORE_MESSAGE", "Herhangi bir kayıt seçilmedi.");
				outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
				return outBag;
			}

			if (inBag.existsBagKey("IS_ALL_CACHE")) {

				if (inBag.existsBagKey("CACHE_TYPE") && inBag.get("CACHE_TYPE").toString().equals("1")) {
					// Refresh all MKS caches
					loadAllMKSCaches(messageOid);
				}
				else {
					// Refresh all aurora reference datas
					CacheUtil.reLoadAuroraReferenceDataCache(new SP().put("CACHE_NAME", ""));
				}
			}
			else {
				if (inBag.existsBagKey("CACHE_TYPE") && inBag.get("CACHE_TYPE").toString().equals("1")) {
					updateConfigRefreshCache(inBag, messageSP);
				}
				else {
					reLoadAuroraReferenceDataCache(inBag);
				}
			}

			StringBuilder retMessage = new StringBuilder();
			retMessage.append(inBag.existsBagKey("IS_ALL_CACHE") ? "Tüm " + cacheType(inBag) + " Cache'leri" : "Seçilen Cache'ler");
			retMessage.append(" başarılı şekilde yenilenmiştir.");

			createScreenMessage(outBag, retMessage.toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Aurora Service Name : MKK_MANAGEMENT_GET_HAZELCAST_GROUP_NAMES loads cmbHazelcastGroups combo in screen
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_GET_HAZELCAST_GROUP_NAMES)
	public static CSBag getHazelcastGroupNameList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String hazelcastGroupNamesStr = ConfigurationFacade.getInstance().getProperty("hazelcastGroupNames", "", "hazelcast");
			outBag.put("GROUP_NAMES", 0, "0", "");
			outBag.put("GROUP_NAMES", 0, "1", "Tümü");
			if (StringUtils.isNotBlank(hazelcastGroupNamesStr)) {
				String[] hazelcastGroupNames = hazelcastGroupNamesStr.split(",");
				for (int i = 0; i < hazelcastGroupNames.length; i++) {
					outBag.put("GROUP_NAMES", i + 1, "0", hazelcastGroupNames[i].trim());
					outBag.put("GROUP_NAMES", i + 1, "1", hazelcastGroupNames[i].trim());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static void loadAllMKSCaches(String messageOid) throws CSException {
		List<CacheConfig> cacheConfigList = CacheHelper.getCacheConfigList();
		List<String> errorCacheList = new ArrayList<>();
		for (CacheConfig cacheConfig : cacheConfigList) {
			try {
				CacheUtil.refreshCache(cacheConfig, messageOid);
			}
			catch (Exception e) {
				errorCacheList.add(cacheConfig.getClassName());
				MkkLogger.log(MkkLevel.WARN, "MKS_CACHE_REFRESH Error : " + cacheConfig.getClassName(), e);
			}
		}

		if (!errorCacheList.isEmpty())
			ExceptionHandler.throwCSException("Hata alan cacheler bulunmaktadır.\n" + StringUtils.join(errorCacheList, ","));
	}

	private static void updateConfigRefreshCache(CSBag inBag, SP messageSP) throws CSException {
		String cacheClassName = "";
		for (int i = 0; i < inBag.getSize(PARAM_KEY_CACHE_CLASS_NAME); ++i) {
			if (inBag.get(PARAM_KEY_CACHE_CLASS_NAME, i, "CHECK").toBoolean()) {
				cacheClassName = inBag.get(PARAM_KEY_CACHE_CLASS_NAME, i, "CLASS_NAME").toString();
				try {
					long ttl = Long.parseLong(inBag.get(PARAM_KEY_CACHE_CLASS_NAME, i, "CACHE_TTL").toString());
					String timeUnit = inBag.get(PARAM_KEY_CACHE_CLASS_NAME, i, "CACHE_TIMEUNIT").toString();
					String cacheType = inBag.get(PARAM_KEY_CACHE_CLASS_NAME, i, "CACHE_TYPE").toString();
					String cacheLoadTime = inBag.get(PARAM_KEY_CACHE_CLASS_NAME, i, "CACHE_LOAD_TIME").toString();
					String cacheLoadType = inBag.get(PARAM_KEY_CACHE_CLASS_NAME, i, "CACHE_LOAD_TYPE").toString();
					boolean cacheIsInvalidate = inBag.get(PARAM_KEY_CACHE_CLASS_NAME, i, "CACHE_INVALIDATE").toBoolean();

					String groupName = inBag.get("GROUP_NAME").toString();

					CacheConfig cacheConfig = CacheHelper.getCacheConfig(Class.forName(cacheClassName));
					cacheConfig.setTtl(ttl);
					cacheConfig.setTimeUnit(TimeUnit.valueOf(timeUnit));
					cacheConfig.setCacheType(CacheType.valueOf(cacheType));
					cacheConfig.setCacheLoadTime(CacheLoadTime.valueOf(cacheLoadTime));
					cacheConfig.setCacheLoadType(CacheLoadType.valueOf(cacheLoadType));
					cacheConfig.setCacheInvalidateBeforeLoad(cacheIsInvalidate);

					CacheUtil.updateConfigRefreshCache(cacheConfig, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), groupName);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "MKS_CACHE_REFRESH: " + cacheClassName, e);
				}
			}
		}
	}
	
	private static void reLoadAuroraReferenceDataCache(CSBag inBag) throws CSException {
		SP serviceSP = new SP();
		String refDataName = "";
		for (int i = 0; i < inBag.getSize(PARAM_KEY_CACHE_CLASS_NAME); ++i) {
			if (inBag.get(PARAM_KEY_CACHE_CLASS_NAME, i, "CHECK").toBoolean()) {
				refDataName = inBag.get(PARAM_KEY_CACHE_CLASS_NAME, i, PARAM_KEY_CACHE_NAME).toString();
				try {
					serviceSP.put(PARAM_KEY_CACHE_NAME, refDataName);
					serviceSP.setServiceName(MksServiceEnum.RELOAD_AURORA_REFERENCE_DATA_CACHE);
					ServiceExecuter.executeInNewTx(serviceSP);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "AURORA_CACHE_REFRESH: " + refDataName, e);
				}
			}
		}
	}
	
	private static String cacheType(CSBag inBag) throws CSException {
		if (StringUtils.equals(inBag.get("CACHE_TYPE").toString(), "1")) {
			return "Mks";
		}else {
			return "Aurora";
		}
	}
}