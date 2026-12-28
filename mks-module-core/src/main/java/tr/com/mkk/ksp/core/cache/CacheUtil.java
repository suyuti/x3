package tr.com.mkk.ksp.core.cache;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Properties;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSCaller;
import tr.com.mkk.dao.cache.enums.CacheLoadTime;
import tr.com.mkk.dao.cache.enums.CacheLoadType;
import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.accesscontrol.orm.MessageChannel;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.common.orm.GeneralParam;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.HtmlUtil;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MksModuleCore)
public class CacheUtil {

	public static final String COMMAND_HAZELCAST_RESET = "HAZELCAST_RESET";
	public static final String COMMAND_WRITE_CACHE_CONTENT = "WRITE_CACHE_CONTENT";
	public static final String GENERAL_PARAM_DELIMITER = ",";

	/**
	 * Using when initializing MKS
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKS_LOAD_CACHE)
	public static final SP loadCache(SP spin) throws Exception {
		String cacheClassName = "";
		try {
			Collection<CacheConfig> cacheConfigList = CacheHelper.getCacheConfigList();
			for (CacheConfig cacheConfig : cacheConfigList) {
				cacheClassName = cacheConfig.getClassName();
				if (cacheConfig.getCacheLoadTime().equals(CacheLoadTime.MKS_START_UP)) {

					refreshCacheOnStartUp(cacheConfig);
					
					cacheConfig.setLoadedOnStartUp(true);
					setCacheConfigForInstance(cacheConfig.getClassName(), cacheConfig);
				}
				else
					MkkLogger.log(MkkLevel.INFO, "Cache [ " + cacheClassName + " ] has been passed because of CacheLoadTime (OnDemand)");
			}
		}
		catch (Exception e) {
			RuntimeException re = new RuntimeException("Cache [ " + cacheClassName + " ] critical exception occured while registering caches", e);
			MkkLogger.log(MkkLevel.WARN, null, re);
			throw re;
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.MKS_LOAD_CACHE_FROM_DB)
	public static final SP loadCacheFromDB(SP spin) throws Exception {
		String cacheClassName = spin.getAsString("CACHE_CLASS_NAME");
		CacheFactory.getInstance(cacheClassName).loadCacheCommon(cacheClassName);

		return new SP();
	}
	
	// To avoid "Unable to locate current JTA transaction" exception
	public static void loadCacheFromDB(String cacheClassName) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.put("CACHE_CLASS_NAME", cacheClassName);
		serviceSP.setServiceName(MksServiceEnum.MKS_LOAD_CACHE_FROM_DB);
		
		ServiceExecuter.executeInNewTx(serviceSP);
	}

	public static void refreshCache(Class<?> clazz) throws Exception {
		refreshCache(CacheHelper.getCacheConfig(clazz));
	}

	public static void refreshCache(Class<?> clazz, String messageOid) throws Exception {
		refreshCache(CacheHelper.getCacheConfig(clazz), false, messageOid);
	}

	public static void refreshCache(CacheConfig cacheConfig, String messageOid) throws Exception {
		refreshCache(cacheConfig, false, messageOid);
	}

	public static void refreshCacheWithClear(Class<?> clazz, String messageOid) throws Exception {
		refreshCache(CacheHelper.getCacheConfig(clazz), true, messageOid);
	}

	public static void removeCacheObject(Class<?> clazz, String objid) throws KSPException {
		CacheConfig cacheConfig = CacheHelper.getCacheConfig(clazz);
		CacheHelper.removeObject(cacheConfig.getCacheType(), cacheConfig.getClassName(), objid);
	}

	public static void updateConfigRefreshCache(CacheConfig cacheConfig, String messageOid, String groupName) throws Exception {
		CacheClusterUtil.refreshAllInstances(cacheConfig, cacheConfig.isCacheInvalidateBeforeLoad(), true, messageOid, null, groupName);
	}

	public static void refreshCacheObject(Class<?> clazz, String objid) throws Exception {
		CacheClusterUtil.refreshAllInstances(CacheHelper.getCacheConfig(clazz), false, false, null, objid, "");
	}

	// For cluster initialize
	public static void initializeHazelcast(String groupName, String messageOid, String userCode) throws KSPException {
		CacheClusterUtil.resetHazelcast(groupName, messageOid, userCode);
	}

	// For instance initialize
	public static void initializeHazelcast(String messageOid) {
		Properties hazelCastProperties = ConfigurationFacade.getInstance().getAllPropertiesForSection("hazelcast");
		if (hazelCastProperties == null || hazelCastProperties.size() == 0) {
			MkkLogger.log(MkkLevel.INFO, "CacheUtil : Hazelcast parameters aren't exists");
			return;
		}

		StringBuilder sb = new StringBuilder();
		Map<String, String> parameterMap = new HashMap<>();
		String key = "";
		String value = "";
		String status = "";
		for (Entry<Object, Object> property : hazelCastProperties.entrySet()) {
			key = String.valueOf(property.getKey()).trim();
			value = String.valueOf(property.getValue()).trim();
			parameterMap.put(key, value);
			if ("status".equals(key))
				status = value;

			if ("clusterGroupPassword".equals(key))
				sb.append("\n " + key + " : " + "******");
			else
				sb.append("\n " + key + " : " + value);
		}

		MkkLogger.log(MkkLevel.INFO, "initializeHazelcast : Hazelcast parameters :" + sb.toString());

		if (!status.equals("enabled")) {
			MkkLogger.log(MkkLevel.WARN, "initializeHazelcast : Hazelcast instance didnt initialize because of status (disabled)");
			return;
		}

		for (Entry<Object, Object> property : hazelCastProperties.entrySet())
			parameterMap.put(String.valueOf(property.getKey()).trim(), String.valueOf(property.getValue()).trim());

		// Init Hazelcast
		HazelcastCacheStorage.initializeStorage(parameterMap);

		// Set indexes for caches
		HazelcastCacheStorage.getInstance().setIndexedFields();

		// Load hazelcast caches
		if (messageOid != null)
			loadAllHazelcastCaches(messageOid);
	}

	public static boolean isHazelcastAdminInstance() {
		return ConfigurationFacade.getInstance().containsCategory("hazelcast") && ConfigurationFacade.getInstance().getProperty("isAdmin", "", "hazelcast").equals("true");
	}

	public static void makeCacheObjectOperationForMDB(CacheObjectOperation cacheObjectOperation) {
		try {
			String opType = cacheObjectOperation.getOpType();
			CacheType cacheType = cacheObjectOperation.getCacheType();
			String cacheKey = cacheObjectOperation.getCacheKey();
			Object cacheObject = cacheObjectOperation.getCacheObject();
			String cacheObjectKey = cacheObjectOperation.getCacheObjectKey();
			long time2LiveInMinutes = cacheObjectOperation.getTime2LiveInMinutes();
			boolean isDBObject = cacheObjectOperation.isDBObject();

			if (StringUtils.equals(opType, BaseConstants.CACHE_OPERATION_PUT)) {
				if (cacheType == null)
					cacheType = CacheType.HAZELCAST;
				
				if (isDBObject)
					CacheHelper.putCacheObjectForInstance(cacheKey, cacheObject, cacheObjectKey);
				else {
					if (time2LiveInMinutes > 0)
						CacheFactory.getInstance(cacheType).putObject(cacheKey, cacheObject, cacheObjectKey, time2LiveInMinutes);
					else
						CacheHelper.putObjectForInstance(cacheType, cacheKey, cacheObject, cacheObjectKey);
				}

				MkkLogger.log(MkkLevel.INFO, "Cache [" + cacheKey + "] Objid [ " + cacheObjectKey + " ] put");
			}
			else {
				CacheFactory.getInstance(cacheKey).removeObject(cacheKey, cacheObjectKey);
				MkkLogger.log(MkkLevel.WARN, "Cache [" + cacheKey + "] Objid [ " + cacheObjectKey + " ] removed");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "makeCacheObjectOperationForMDB : error occured!", e);
		}
	}

	public static void refreshCacheForMDB(CacheRefreshMessage cacheRefreshMessage) throws KSPException {
		try {
			String groupName = cacheRefreshMessage.getGroupName();
			String messageOid = cacheRefreshMessage.getMessageOid();
			String objid = cacheRefreshMessage.getObjid();
			boolean updateCacheConfig = cacheRefreshMessage.isUpdateCacheConfig();
			CacheConfig cacheConfig = cacheRefreshMessage.getCacheConfig();

			if (updateCacheConfig)
				setCacheConfigForInstance(cacheConfig.getClassName(), cacheConfig);

			if (cacheConfig.getCacheType().equals(CacheType.HAZELCAST)) {
				if (StringUtils.isNotBlank(groupName) && groupName.equals(HazelcastCacheStorage.getInstance().getGroupName())) {
					MkkLogger.log(MkkLevel.INFO, "[ " + cacheConfig.getClassName() + " ] Hedef grup olmadigindan cache yenilenmedi. Hedef Grup:" + groupName + " Instance Grup : "
					        + HazelcastCacheStorage.getInstance().getGroupName());
					return;
				}

				if (!isHazelcastAdminInstance()) {
					MkkLogger.log(MkkLevel.INFO, "[ " + cacheConfig.getClassName() + " ] Admin olmadığı için cache yenilenmedi !");
					return;
				}
			}

			SP cacheReloadSP = new SP();
			cacheReloadSP.put("CACHE_CLASS_NAME", cacheConfig.getClassName());

			if (StringUtils.isNotBlank(objid)) {
				cacheReloadSP.setServiceName(MksServiceEnum.RELOAD_INSTANCE_CACHE_BY_OBJID);
				cacheReloadSP.put("OBJID", objid);
			}
			else {
				cacheReloadSP.setServiceName(MksServiceEnum.RELOAD_INSTANCE_CACHE);
				cacheReloadSP.put("MESSAGE_OID", messageOid);
				cacheReloadSP.put("IS_INVALIDATE", cacheRefreshMessage.isCacheInvalidateBeforeLoad());
			}

			ServiceExecuter.executeInNewTx(cacheReloadSP);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "refreshCacheForMDB Message Execute Error ", e);
		}
	}

	public static void writeCacheContent(String cacheClassName, String messageOid) throws KSPException {
		try {
			SP serviceSP = new SP();
			serviceSP.put("ENTITY_NAME", cacheClassName);
			serviceSP.put("NEW_CACHE_CONTENT", CacheUtil.getDataViewHTML(cacheClassName));
			serviceSP.put("MESSAGE_OID", messageOid);
			serviceSP.setServiceName(MksServiceEnum.LOG_CACHE_REFRESH);
			ServiceExecuter.executeInNewTx(serviceSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static boolean isCacheInitialized(Class<?> clazz) {
		CacheConfig cacheConfig = CacheHelper.getCacheConfig(clazz);
		if (cacheConfig == null)
			return false;

		return cacheConfig.isLoadedOnStartUp();
	}

	// ----------------------------------------------------------- Utility Methods ------------------------------------------------------
	@MksService(serviceName = MksServiceEnum.RELOAD_AURORA_REFERENCE_DATA_CACHE)
	public static SP reLoadAuroraReferenceDataCache(SP spIn) {
		String cacheName = spIn.getAsStringNotFound("CACHE_NAME");
		try {
			CSBag tempBag = new CSBag();
			if (StringUtils.isNotBlank(cacheName)) {
				tempBag.put("REF_DATA_NAME", cacheName);
			}

			CSCaller.callWithNewTransaction("AURORA_DICT_UPDATE_REFERENCE_DATA_FILES", tempBag);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Aurora cache name [" + cacheName + "] could not be refreshed !", e);
		}
		return new SP();
	}

	public static GeneralParam getGeneralParamByKeyCode(String cacheParamValue) {

		GeneralParam gp = getGeneralParam(cacheParamValue);

		if (gp != null && gp.getEncrypted().equals(BaseConstants.EVET)) {
			GeneralParam gpNew = new GeneralParam();
			gpNew.setEncrypted(gp.getEncrypted());
			gpNew.setKeyCode(gp.getKeyCode());
			gpNew.setKeyDesc(gp.getKeyDesc());
			gpNew.setMbrUserCodeOid(gp.getMbrUserCodeOid());
			gpNew.setObjid(gp.getObjid());
			gpNew.setRecordStatus(gp.getRecordStatus());
			gpNew.setKeyValue(Tools.decryptData(gp.getKeyValue(),ConfigurationFacade.getInstance().getProperty("generalParamKey")));
			return gpNew;
		}

		return gp;
	}

	public static GeneralParam getGeneralParamByKeyCode(String cacheParamValue, String cacheParamDefaultValue) {

		GeneralParam gp = getGeneralParamByKeyCode(cacheParamValue);

		if (null == gp) {
			// GeneralParam not found, return the default value
			gp = new GeneralParam();
			gp.setKeyCode(cacheParamValue);
			gp.setKeyValue(cacheParamDefaultValue);
			gp.setObjid(String.valueOf(Math.random()));
		}

		return gp;
	}

	public static String getGeneralParamValue(String generalParamKey, String generalParamDefaultValue) {
		GeneralParam generalParam = getGeneralParamByKeyCode(generalParamKey);

		if (generalParam != null)
			return generalParam.getKeyValue();
		else
			return generalParamDefaultValue;
	}

	public static County getCountyByCityAndCountyCode(String cityCode, String countyCode) {

		Object[] arr = CacheHelper.getCacheAllByCacheName(County.class);
		County county = null;

		for (int i = 0; i < arr.length; i++) {
			county = (County) arr[i];
			if (countyCode.equals(county.getCountyCode()))
				if (StringUtils.isEmpty(cityCode) || cityCode.equals(county.getCity().getCityCode()))
					return county;
		}
		return null;
	}
	
	public static List<String> getGeneralParamValueAsList(String generalParamKey) {
		String generalParamValue = getGeneralParamValue(generalParamKey, "");

		return StringUtils.isNotBlank(generalParamValue) ? Arrays.asList(generalParamValue.split(GENERAL_PARAM_DELIMITER)) : Collections.emptyList();
	}
	
	public static List<String> getGeneralParamValueAsList(String generalParamKey , List<String> defaultList) {
		String generalParamValue = getGeneralParamValue(generalParamKey, "");

		return StringUtils.isNotBlank(generalParamValue) ? Arrays.asList(generalParamValue.split(GENERAL_PARAM_DELIMITER)) : defaultList;
	}

	public static FTPParam getFtpParam(Enum<?> ftpParam) {
		FTPParam fp = getFTPParam(ftpParam.toString());
		if (fp != null && fp.getEncrypted().equals(BaseConstants.EVET)) {
			FTPParam fpNew = new FTPParam();
			fpNew.setFtpParam(fp.getFtpParam());
			fpNew.setDirectory(null != fp.getDirectory() ? fp.getDirectory() : "");
			fpNew.setUrl(fp.getUrl());
			fpNew.setUsername(fp.getUsername());
			fpNew.setPassword(fp.getPassword());
			fpNew.setEncrypted(fp.getEncrypted());
			fpNew.setObjid(fp.getObjid());
			fpNew.setReTryCount(fp.getReTryCount());
			fpNew.setConnTimeout(fp.getConnTimeout());
			fpNew.setRecordStatus(fp.getRecordStatus());
			return fpNew;
		}

		return fp;
	}

	public static ErrorCode getErrorCodeByOid(String cacheParamValue) {
		return CacheHelper.getCacheByOid(cacheParamValue, ErrorCode.class);
	}

	public static ErrorCode getErrorCode(String errorCode) {
		return CacheHelper.findByField(ErrorCode.class, "errorCode", errorCode);
	}

	public static MessageChannel getMessageChannel(String id) {
		return CacheHelper.findByField(MessageChannel.class, "id", String.valueOf(id));
	}

	private static FTPParam getFTPParam(String ftpParam) {
		return CacheHelper.findByField(FTPParam.class, "ftpParam", ftpParam);
	}

	private static GeneralParam getGeneralParam(String keyCode) {
		return CacheHelper.findByField(GeneralParam.class, "keyCode", keyCode);
	}

	// ----------------------------------------------------------- Protected Methods ------------------------------------------------------
	protected static void updateConfigRefreshCacheForInstance(CacheConfig cacheConfig, boolean isCacheInvalidateBeforeLoad, String messageOid) throws Exception {
		refreshCacheForInstance(cacheConfig, isCacheInvalidateBeforeLoad, messageOid);

		setCacheConfigForInstance(cacheConfig.getClassName(), cacheConfig);
	}

	protected static void refreshCache(CacheConfig cacheConfig) throws Exception {
		refreshCache(cacheConfig, false, "");
	}

	protected static void refreshCacheObjectForInstance(String cacheClassName, String objid) throws Exception {
		String oldCacheContent = CacheUtil.getDataViewHTML(cacheClassName, objid);

		reLoadCache(cacheClassName, objid);

		String newCacheContent = CacheUtil.getDataViewHTML(cacheClassName, objid);

		SP serviceSP = new SP();
		serviceSP.put("ENTITY_NAME", cacheClassName);
		serviceSP.put("OLD_CACHE_CONTENT", oldCacheContent);
		serviceSP.put("NEW_CACHE_CONTENT", newCacheContent);
		serviceSP.setServiceName(MksServiceEnum.LOG_CACHE_REFRESH);
		ServiceExecuter.executeInNewTx(serviceSP);
	}

	protected static void refreshCacheForInstance(CacheConfig cacheConfig, boolean isCacheInvalidateBeforeLoad, String messageOid) throws Exception {
		String cacheClassName = cacheConfig.getClassName();
		String oldCacheContent = CacheUtil.getDataViewHTML(cacheClassName);

		if (cacheConfig.getCacheLoadType().equals(CacheLoadType.WHOLE)) {
			boolean currentState = CacheConfigStorage.getCacheConfig(cacheConfig.getClassName()).isCacheInvalidateBeforeLoad();
			if (isCacheInvalidateBeforeLoad)
				cacheConfig.setCacheInvalidateBeforeLoad(isCacheInvalidateBeforeLoad);

			CacheUtil.loadCacheFromDB(cacheClassName);

			if (isCacheInvalidateBeforeLoad)
				cacheConfig.setCacheInvalidateBeforeLoad(currentState);
		}
		else {
			MkkLogger.log(MkkLevel.INFO, "Cache [" + cacheClassName + "] has been invalidated because of CacheLoadType (Partial)");
			invalidateCacheStorage(cacheClassName);
		}

		SP serviceSP = new SP();
		serviceSP.put("ENTITY_NAME", cacheClassName);
		serviceSP.put("OLD_CACHE_CONTENT", oldCacheContent);
		serviceSP.put("NEW_CACHE_CONTENT", CacheUtil.getDataViewHTML(cacheClassName));
		serviceSP.put("MESSAGE_OID", messageOid);
		serviceSP.setServiceName(MksServiceEnum.LOG_CACHE_REFRESH);
		ServiceExecuter.executeInNewTx(serviceSP);
	}

	// ----------------------------------------------------------- Private Methods ------------------------------------------------------
	private static void refreshCache(CacheConfig cacheConfig, boolean isCacheInvalidateBeforeLoad, String messageOid) throws Exception {
		CacheClusterUtil.refreshAllInstances(cacheConfig, isCacheInvalidateBeforeLoad, false, messageOid, null, "");
	}

	private static void reLoadCache(String cacheClassName, String objid) throws Exception {
		CacheFactory.getInstance(cacheClassName).reLoadCache(cacheClassName, objid);
	}

	private static void refreshCacheOnStartUp(CacheConfig cacheConfig) throws Exception {
		String cacheClassName = cacheConfig.getClassName();
		if (cacheConfig.getCacheType().equals(CacheType.HAZELCAST) && !isHazelcastAdminInstance()) {
			MkkLogger.log(MkkLevel.INFO, "Cache [ " + cacheClassName + " ] has been passed because instance is not hazelcast admin");
			return;
		}

		// Loading...
		CacheUtil.loadCacheFromDB(cacheClassName);
	}

	private static void setCacheConfigForInstance(String cacheClassName, CacheConfig cacheConfig) {
		CacheConfigStorage.setCacheConfig(cacheClassName, cacheConfig);
	}

	private static void invalidateCacheStorage(String cacheClassName) throws Exception {
		CacheFactory.getInstance(cacheClassName).invalidateCacheStorage(cacheClassName);
	}

	private static void loadAllHazelcastCaches(String messageOid) {
		List<CacheConfig> cacheConfigList = CacheHelper.getCacheConfigList();

		SP cacheReloadSP = new SP();
		cacheReloadSP.setServiceName(MksServiceEnum.RELOAD_INSTANCE_CACHE);
		cacheReloadSP.put("MESSAGE_OID", messageOid);
		cacheReloadSP.put("IS_INVALIDATE", false);

		for (CacheConfig cacheConfig : cacheConfigList) {
			try {
				if (cacheConfig.getCacheType().equals(CacheType.HAZELCAST)) {
					cacheReloadSP.put("CACHE_CLASS_NAME", cacheConfig.getClassName());
					ServiceExecuter.executeInNewTx(cacheReloadSP);
				}
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, "loadAllHazelcastCaches Error : " + cacheConfig.getClassName(), e);
			}
		}
	}

	private static String getDataViewHTML(String cacheClassStr) throws KSPException {
		return getDataViewHTML(cacheClassStr, null);
	}

	private static String getDataViewHTML(String cacheClassStr, String objid) throws KSPException {
		try {
			Class<?> cacheClass = Class.forName(cacheClassStr);
			CacheConfig cacheConfig = CacheHelper.getCacheConfig(cacheClass);
			if (cacheConfig == null) {
				MkkLogger.log(MkkLevel.WARN, "Cache [" + cacheClassStr + "] cacheConfig is null !!");
				return "";
			}

			String[] headers = getCacheDataHeaders(cacheConfig);
			List<String[]> tableContent = getCacheData(cacheClass, cacheConfig, objid);
			if (tableContent == null || tableContent.isEmpty())
				return "";

			Collections.sort(tableContent, new CacheDataComparator(0));
			return HtmlUtil.getTableDataHtml(headers, tableContent.toArray(new String[tableContent.size()][]));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	private static String[] getCacheDataHeaders(CacheConfig cacheConfig) throws Exception {
		ArrayList<CacheConfig.DisplayField> displayFields = cacheConfig.getDisplayFields();

		String[] headers = new String[displayFields.size()];
		for (int j = 0; j < displayFields.size(); j++)
			headers[j] = displayFields.get(j).getFieldHeader();

		return headers;
	}

	private static List<String[]> getCacheData(Class<?> cacheClass, CacheConfig cacheConfig, String objid) throws Exception {
		ArrayList<CacheConfig.DisplayField> displayFields = cacheConfig.getDisplayFields();
		if (displayFields == null || displayFields.isEmpty())
			return null;

		Object[] cachedDataList;
		if (StringUtils.isNotBlank(objid)) {
			Object obj = CacheHelper.getCacheObjectByOid(objid, cacheClass);
			if (obj != null) {
				cachedDataList = new Object[1];
				cachedDataList[0] = obj;
			}
			else
				return null;
		}
		else {
			cachedDataList = CacheHelper.getCacheAllByCacheName(cacheClass);
		}

		String[] getterMethodList = new String[displayFields.size()];
		String fieldName;
		for (int i = 0; i < displayFields.size(); i++) {
			fieldName = displayFields.get(i).getFieldName();
			getterMethodList[i] = "get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
		}

		List<String[]> dataStore = new ArrayList<>();
		Class<?> storageCacheClass = Class.forName(cacheConfig.getStorageClassName());
		ReportDefinition reportDefinition;

		for (int i = 0; i < cachedDataList.length; i++) {
			// Exceptional using for ReportDefinition (Lookat:CacheFactory.loadCache)
			if (ReportInfo.class.isAssignableFrom(storageCacheClass))
				reportDefinition = (ReportDefinition) storageCacheClass.getMethod("getReportDefinition").invoke(cachedDataList[i]);
			else
				reportDefinition = null;

			String[] cellData = new String[getterMethodList.length];
			for (int j = 0; j < getterMethodList.length; j++) {
				if (reportDefinition != null)
					cellData[j] = (String) cacheClass.getMethod(getterMethodList[j]).invoke(reportDefinition);
				else {
					try {
						cellData[j] = String.valueOf(storageCacheClass.getMethod(getterMethodList[j]).invoke(cachedDataList[i]));
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN,
						        "Error for getCacheData: " + " storageCacheClass: [" + storageCacheClass + "] getterMethod: [" + getterMethodList[j] + "] cachedData: [" + cachedDataList[i] + "]", e);
						cellData[j] = null;
					}
				}

				if (StringUtils.isBlank(cellData[j]))
					cellData[j] = "-";
			}

			dataStore.add(cellData);
		}

		return dataStore;
	}

}