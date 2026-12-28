package tr.com.mkk.ksp.core.cache;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.hazelcast.map.IMap;

import tr.com.mkk.dao.cache.annotation.MksFindByField;
import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class CacheHelper {

	// --------------------------------------------------- GET Methods ------------------------------------------- //
	public static Object[] getCacheAllByCacheName(Class<?> clazz) {
		return getAll(clazz).toArray();
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static <T> List<T> getCacheAllListByCacheName(Class<T> clazz) {
		return new ArrayList(getAll(clazz));
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static <T> List<T> getCacheAllListByCacheName(Class<?> clazz, Class<T> clazzCast) {
		return new ArrayList(getAll(clazz));
	}

	public static Collection<Object> getCacheAllCollectionByCacheName(Class<?> clazz) {
		return getAll(clazz);
	}

	public static Collection<Object> getAll(Class<?> clazz) {
		// If necessary
		reloadCacheOnDemand(clazz);

		return CacheFactory.getInstance(clazz).getAll(clazz.getName());
	}

	public static Collection<Object> getAll(Class<?> clazz, List<FilterParam> keyValuePairList) {
		// If necessary
		reloadCacheOnDemand(clazz);

		return CacheFactory.getInstance(clazz).getAll(clazz.getName(), keyValuePairList);
	}

	@SuppressWarnings("unchecked")
	public static <T extends Serializable> T getCacheByOid(String cacheOid, Class<T> clazz) {
		return (T) getCacheObjectByOid(cacheOid, clazz);
	}

	@SuppressWarnings("unchecked")
	public static <T extends Serializable> T getCacheByOid(String cacheOid, Class<?> clazz, Class<T> clazzCast) {
		return (T) getCacheObjectByOid(cacheOid, clazz);
	}

	public static <T extends Serializable> T getCacheByOid(Class<T> clazz, List<FilterParam> keyValuePairList) {
		return (T) CacheFactory.getInstance(clazz.getName()).getCacheObjByFields(clazz, keyValuePairList);
	}
	
	public static <T extends Serializable> T getCacheByOid(Class<?> clazz, Class<T> clazzCast, List<FilterParam> keyValuePairList) {
		return (T) CacheFactory.getInstance(clazz.getName()).getCacheObjByFields(clazz, clazzCast, keyValuePairList);
	}

	public static <T extends Serializable> T findByField(String fieldValue) {
		// 0: java.lang.Thread >> 1:CacheFactory.getByField >> 2:CacheHelper.findByField >> 3: Result
		StackTraceElement element = Thread.currentThread().getStackTrace()[2];

		return findByField(element, new String[] { fieldValue });
	}

	public static <T extends Serializable> T findByField(String[] fieldValues) {
		// 0: java.lang.Thread >> 1:CacheFactory.getByField >> 2:CacheHelper.findByField >> 3: Result
		StackTraceElement element = Thread.currentThread().getStackTrace()[2];

		return findByField(element, fieldValues);
	}

	public static <T extends Serializable> T findByField(Class<T> clazz, String fieldName, String fieldValue) {
		List<FilterParam> keyValuePairList = new ArrayList<>();
		keyValuePairList.add(new FilterParam(fieldName, fieldValue));

		// If necessary
		reloadCacheOnDemand(clazz);

		return getCacheByOid(clazz, keyValuePairList);
	}

	public static <T extends Serializable> T findByField(Class<?> clazz, Class<T> castClazz, String fieldName, String fieldValue) {
		List<FilterParam> keyValuePairList = new ArrayList<>();
		keyValuePairList.add(new FilterParam(fieldName, fieldValue));

		// If necessary
		reloadCacheOnDemand(clazz);

		return getCacheByOid(clazz, castClazz, keyValuePairList);
	}
	
	public static List<CacheConfig> getCacheConfigList() {
		List<CacheConfig> cacheConfigList = CacheConfigStorage.getCacheConfigList();
		Collections.sort(cacheConfigList, new Comparator<CacheConfig>() {
			@Override
			public int compare(CacheConfig o1, CacheConfig o2) {
				return o1.getCacheName().compareTo(o2.getCacheName());
			}
		});

		return cacheConfigList;
	}

	public static CacheConfig getCacheConfig(Class<?> clazz) {
		return CacheConfigStorage.getCacheConfig(clazz);
	}

	public static CacheConfig getCacheConfig(String className) {
		return CacheConfigStorage.getCacheConfig(className);
	}

	public static Object getObject(String cacheKey, String cacheObjectKey) {
		return CacheFactory.getInstance(cacheKey).getObject(cacheKey, cacheObjectKey);
	}

	public static Object getObject(CacheType cacheType, String cacheKey, String cacheObjectKey) throws Exception {
		return CacheFactory.getInstance(cacheType).getObject(cacheKey, cacheObjectKey);
	}

	public static Object getCacheObjectByOid(String cacheOid, Class<?> clazz) {
		// If necessary
		reloadCacheOnDemand(clazz);

		return CacheFactory.getInstance(clazz).getByOid(cacheOid, clazz);
	}

	// --------------------------------------------------- PUT Methods ------------------------------------------- //
	public static void putDBObject(String cacheClassName, Object cacheObject, String objid) throws Exception {
		CacheClusterUtil.makeCacheOperationOnAllInstances(BaseConstants.CACHE_OPERATION_PUT, null, cacheClassName, objid, cacheObject, 0, true);
	}
	
	public static void putObject(CacheType cacheType, String cacheKey, Object cacheObject, String cacheObjectKey, long time2LiveInMinutes) throws Exception {
		CacheClusterUtil.makeCacheOperationOnAllInstances(BaseConstants.CACHE_OPERATION_PUT, cacheType, cacheKey, cacheObjectKey, cacheObject, time2LiveInMinutes);
	}

	public static void putObjectForInstance(CacheType cacheType, String cacheKey, Object cacheObject, String cacheObjectKey) throws Exception {
		CacheFactory.getInstance(cacheType).putObject(cacheKey, cacheObject, cacheObjectKey);
	}

	public static void putObjectForInstance(CacheType cacheType, String cacheKey, Object cacheObject, String cacheObjectKey, long time2LiveInMinutes) throws Exception {
		CacheFactory.getInstance(cacheType).putObject(cacheKey, cacheObject, cacheObjectKey, time2LiveInMinutes);
	}
	
	public static void putCacheObjectForInstance(String cacheClassName, Object cacheObject, String objid) throws Exception {
		CacheFactory.getInstance(cacheClassName).putCacheObj(cacheClassName, cacheObject, objid);
	}

	// --------------------------------------------------- Other Methods ------------------------------------------- //
	public static void invalidateCacheStorage(CacheType cacheType, String cacheClassName) {
		CacheFactory.getInstance(cacheType).invalidateCacheStorage(cacheClassName);
	}
	
	public static void removeDBObject(String cacheKey, String cacheObjectKey) throws KSPException {
		CacheClusterUtil.makeCacheOperationOnAllInstances(BaseConstants.CACHE_OPERATION_REMOVE, null, cacheKey, cacheObjectKey, null, 0, true);
	}

	public static void removeObject(CacheType cacheType, String cacheKey, String cacheObjectKey) throws KSPException {
		CacheClusterUtil.makeCacheOperationOnAllInstances(BaseConstants.CACHE_OPERATION_REMOVE, cacheType, cacheKey, cacheObjectKey, null, 0);
	}

	public static void removeObjectForInstance(CacheType cacheType, String cacheKey, String cacheObjectKey) {
		CacheFactory.getInstance(cacheType).removeObject(cacheKey, cacheObjectKey);
	}

	public static IMap<Object, Object> getHazelcastMap(String mapName) {
		return HazelcastCacheStorage.getInstance().getCacheStorage(mapName);
	}

	// -------------------------------------------- Private Methods ------------------------------------------------------//
	@SuppressWarnings({ "rawtypes", "unchecked" })
	private static <T extends Serializable> T findByField(StackTraceElement element, String[] fieldValues) {
		Class cacheClass = null;
		Method callerMethod = null;
		String cacheClassName = element.getClassName();
		String methodName = element.getMethodName();
		try {
			Class[] classes = new Class[fieldValues.length];
			for (int i = 0; i < fieldValues.length; i++)
				classes[i] = String.class;

			cacheClass = Class.forName(cacheClassName);
			callerMethod = cacheClass.getDeclaredMethod(methodName, classes);
		}
		catch (NoSuchMethodException e) {
			throw new RuntimeException(element.getMethodName() + " isimli metot bulunamamıştır !", e);
		}
		catch (SecurityException e) {
			throw new RuntimeException("Belirtilen metoda ulaşılamamıştır (SecurityException)", e);
		}
		catch (ClassNotFoundException e) {
			throw new RuntimeException(element.getClassName() + " isimli sınıf bulunamamıştır !", e);
		}

		String[] fieldNames = null;
		List<FilterParam> keyValuePairList = new ArrayList<>();
		if (callerMethod != null && callerMethod.isAnnotationPresent(MksFindByField.class)) {
			fieldNames = callerMethod.getAnnotation(MksFindByField.class).fieldName();
			for (int i = 0; i < fieldValues.length; i++)
				keyValuePairList.add(new FilterParam(fieldNames[i], fieldValues[i]));
		}

		if (fieldNames == null || fieldNames.length == 0)
			throw new RuntimeException("MksFindByField ile belirtilen alan bulunamamıştır.");

		// If necessary
		reloadCacheOnDemand(cacheClass);

		Object result = getCacheByOid(cacheClass, keyValuePairList);

		return (T) result;
	}

	private static void reloadCacheOnDemand(Class<?> clazz) {
		String cacheClassName = clazz.getName();
		try {
			CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(cacheClassName);
			if (cacheConfig != null && cacheConfig.canReloadOnDemand()) {
				MkkLogger.log(MkkLevel.INFO, "Cache [" + cacheClassName + "] is loading (OnDemand)");
				CacheUtil.refreshCache(cacheConfig);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Cache [" + cacheClassName + "] could not be loaded", e);
		}
	}

}