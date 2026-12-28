package tr.com.mkk.ksp.core.cache;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.cache.enums.CacheLoadTime;
import tr.com.mkk.dao.cache.enums.CacheLoadType;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.core.cache.CacheConfig.IndexedField;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public final class MapCacheStorage extends CacheStorage {

	private static MapCacheStorage instance;
	private static boolean isInitialized = false;
	private static final String CACHE_FIELDS_TOKENIZER = "~";
	
	private Map<String, HashMap<String, Object>> cacheStorage;
	private Map<String, HashMap<String, String>> cacheStorageByField;

	private MapCacheStorage() {
		cacheStorage = Collections.synchronizedMap(new HashMap<String, HashMap<String, Object>>());
		cacheStorageByField = Collections.synchronizedMap(new HashMap<String, HashMap<String, String>>());
		
		isInitialized = true;
	}

	public static synchronized MapCacheStorage getInstance() {
		if (null == instance)
			instance = new MapCacheStorage();
		return instance;
	}

	public void loadCacheForInstance(String cacheClassName) throws Exception {
		// From parent
		CacheUtil.loadCacheFromDB(cacheClassName);
	}

	public void loadCacheForInstance(String cacheClassName, String objid) {
		String logPrefix = "loadCacheForInstance >> Cache [" + cacheClassName + "], Objid [" + objid + "]";
		try {
			CacheConfig cacheConfig = CacheHelper.getCacheConfig(cacheClassName);
			if(cacheConfig == null)
				throw new KSPException(BaseErrorConstants.XS021_errorCode, "Cache tanımı bulunamadı");
			
			Object cacheObj = HibernateUtil.getSession(cacheConfig.getDataSource()).get(Class.forName(cacheClassName), objid);
			HashMap<String, Object> cacheStorage = getCacheStorage(cacheClassName);

			if (cacheObj == null) {
				cacheStorage.put(objid, null);
				MkkLogger.log(MkkLevel.INFO, logPrefix + " object is null, removed from cache.");
			}
			else {
				putCacheObj(cacheClassName, cacheObj, objid);
				MkkLogger.log(MkkLevel.INFO, logPrefix + " has been loaded successfully.");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " could not be loaded", e);
		}
	}

	public void loadCacheForInstance(String cacheClassName, String objid, Object cacheObj) {
		String logPrefix = "loadCacheForInstance (cacheObj) >> Cache [" + cacheClassName + "], Objid [" + objid + "]";
		try {
			HashMap<String, Object> cacheStorage = getCacheStorage(cacheClassName);

			if (cacheObj == null) {
				cacheStorage.put(objid, null);
				MkkLogger.log(MkkLevel.INFO, logPrefix + " object is null, removed from cache.");
			}
			else {
				putCacheObj(cacheClassName, cacheObj, objid);
				MkkLogger.log(MkkLevel.INFO, logPrefix + " has been loaded successfully.");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " could not be loaded", e);
		}
	}

	protected Object getByOid(String oid, String cacheClassName) {
		if (StringUtils.isBlank(oid))
			return null;

		HashMap<String, Object> cacheStorage = getCacheStorage(cacheClassName);
		if (cacheStorage == null || !cacheStorage.containsKey(oid)) {
			CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(cacheClassName);
			if (cacheConfig.getCacheLoadTime().equals(CacheLoadTime.ON_DEMAND) && cacheConfig.getCacheLoadType().equals(CacheLoadType.PARTIAL))
				loadCache(cacheClassName, oid);
			else
				return null;
		}

		if (cacheStorage != null)
			return cacheStorage.get(oid);
		else
			return null;
	}

	@Override
	@SuppressWarnings({ "unchecked" })
	protected <T extends Serializable> T getCacheObjByFields(Class<T> clazz, List<FilterParam> filterParamList) {
		Object returnObj = _getCacheObjByFields(clazz, filterParamList);
		return returnObj != null ? (T) returnObj : null;
	}

	@SuppressWarnings({ "unchecked" })
	protected <T extends Serializable> T getCacheObjByFields(Class<?> clazz, Class<T> clazzCast, List<FilterParam> keyValuePairList) {
		Object returnObj = _getCacheObjByFields(clazz, keyValuePairList);
		return returnObj != null ? (T) returnObj : null;
	}

	@Override
	protected void loadCache(String cacheClassName) throws Exception {
		loadCacheForInstance(cacheClassName);
	}

	@Override
	protected void loadCache(String cacheClassName, String objid) {
		loadCacheForInstance(cacheClassName, objid);
	}

	@Override
	protected void loadCache(String cacheClassName, String objid, Object cacheObj) {
		loadCacheForInstance(cacheClassName, objid, cacheObj);
	}

	protected static boolean isInitialized() {
		return isInitialized;
	}
	
	@Override
	protected void removeObject(String cacheClassName, String objid) {
		getCacheStorage(cacheClassName).remove(objid);
	}

	protected void invalidateCacheStorage(String cacheClassName) {
		// Clear main cache
		getCacheStorage(cacheClassName).clear();

		// Clear field cache
		getCacheStorageByField(cacheClassName).clear();
	}
	
	protected void putCacheObj(String cacheClassName, Object cacheObj, String objid) throws Exception {
		ArrayList<IndexedField> cacheFields = CacheConfigStorage.getCacheConfigCacheFields(cacheClassName);
		Class<?> cacheClazz = Class.forName(cacheClassName);
		HashMap<String, Object> cacheStorage = getCacheStorage(cacheClassName);

		Object storeObject = getStoreObject(cacheClassName, cacheObj);
		cacheStorage.put(objid, storeObject);

		if (cacheFields != null && cacheFields.size() > 0) {
			HashMap<String, String> cacheByField = getCacheStorageByField(cacheClassName);
			String getMethodName;
			Object fieldValue;
			String cacheFieldStr;
			for (IndexedField cacheField : cacheFields) {
				if (!cacheField.isMapCache())
					continue;

				cacheFieldStr = cacheField.getFieldName();
				getMethodName = "get" + cacheFieldStr.substring(0, 1).toUpperCase(Locale.US) + cacheFieldStr.substring(1);
				try {
					fieldValue = cacheClazz.getMethod(getMethodName).invoke(cacheObj);
					if (fieldValue != null)
						cacheByField.put(getByFieldCacheKey(cacheFieldStr, fieldValue.toString()), objid);
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, "Cache [" + cacheClassName + "], Objid [" + objid + "]:  Error with method " + getMethodName, ex);
				}
			}
		}
	}

	@Override
	public void putObject(String cacheKey, Object cacheObject, String cacheObjectKey) throws Exception {
		HashMap<String, Object> cacheStorage = getCacheStorage(cacheKey);
		cacheStorage.put(cacheObjectKey, cacheObject);
	}

	@Override
	public void putObject(String cacheKey, Object cacheObject, String cacheObjectKey, long time2LiveInMinutes) throws Exception {
		HashMap<String, Object> cacheStorage = getCacheStorage(cacheKey);
		cacheStorage.put(cacheObjectKey, cacheObject);
	}

	@Override
	public Object getObject(String cacheKey, String cacheObjectKey) {
		return getCacheStorage(cacheKey).get(cacheObjectKey);
	}

	private String getObjidFromCacheByField(Class<?> clazz, String key) {
		String cacheClassName = clazz.getName();
		HashMap<String, String> classCache = getCacheStorageByField(cacheClassName);
		if (!classCache.containsKey(key))
			return null;

		return (String) classCache.get(key);
	}

	private HashMap<String, Object> getCacheStorage(String cacheClassName) {
		if (!cacheStorage.containsKey(cacheClassName))
			cacheStorage.put(cacheClassName, new HashMap<String, Object>());

		return cacheStorage.get(cacheClassName);
	}

	private HashMap<String, String> getCacheStorageByField(String cacheClassName) {
		if (!cacheStorageByField.containsKey(cacheClassName))
			cacheStorageByField.put(cacheClassName, new HashMap<String, String>());

		return cacheStorageByField.get(cacheClassName);
	}

	@Override
	protected Collection<Object> getAll(String cacheClassName) {
		Collection<Object> allValues = getCacheStorage(cacheClassName).values();
		Collection<Object> resultValues = new ArrayList<>();

		Iterator<Object> iterator = allValues.iterator();
		Object obj;
		while (iterator.hasNext()) {
			obj = iterator.next();
			if (obj != null)
				resultValues.add(obj);
		}

		return resultValues;
	}

	private String getByFieldCacheKey(String fieldName, String fieldValue) {
		return fieldName + CACHE_FIELDS_TOKENIZER + fieldValue + CACHE_FIELDS_TOKENIZER;
	}

	private Object _getCacheObjByFields(Class<?> clazz, List<FilterParam> filterParamList) {
		Object cacheObj = null;
		String cacheClassName = clazz.getName();
		try {
			// Not supported multiParam !
			FilterParam filterParam = filterParamList.get(0);

			String key = getByFieldCacheKey(filterParam.getKey(), filterParam.getValue());
			String objid = getObjidFromCacheByField(clazz, key);

			if (objid == null) {
				CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(cacheClassName);
				if (cacheConfig.getCacheLoadTime().equals(CacheLoadTime.ON_DEMAND) && cacheConfig.getCacheLoadType().equals(CacheLoadType.PARTIAL)) {
					cacheObj = getObjectByFieldParams(clazz, filterParamList);
					if (cacheObj != null) {
						objid = getObjid(cacheObj);
						putCacheObj(cacheClassName, cacheObj, objid);
						return getByOid(objid, clazz);
					}
					else {
						getCacheStorageByField(cacheClassName).put(key, "");
						MkkLogger.log(MkkLevel.INFO, "[" + getFilterParamListStr(filterParamList) + "] is empty for [" + cacheClassName + "]");
						return null;
					}
				}
			}
			else
				return getByOid(objid, clazz);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
		}

		return null;
	}
}