package tr.com.mkk.ksp.core.cache;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksCacheableColumn;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.ksp.core.cache.CacheConfig.DisplayField;
import tr.com.mkk.ksp.core.cache.CacheConfig.IndexedField;
import tr.com.mkk.ksp.core.util.ReflectionsUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class CacheConfigStorage {
	private static final Map<String, CacheConfig> cacheConfigMap = new HashMap<>();

	public static void init() {
		Set<Class<?>> cacheableClasses = ReflectionsUtil.getMksReflections().getTypesAnnotatedWith(MksCacheable.class);
		CacheConfig cacheConf;
		MksCacheable annotation;
		for (Class<?> cacheableClass : cacheableClasses) {
			cacheConf = new CacheConfig();
			cacheConf.setClassName(cacheableClass.getName());
			annotation = cacheableClass.getAnnotation(MksCacheable.class);
			cacheConf.setCacheName(annotation.cacheName());
			cacheConf.setStorageClassName(annotation.storageCacheClass());
			cacheConf.setCacheType(annotation.cacheType());
			cacheConf.setCacheLoadTime(annotation.cacheLoadTime());
			cacheConf.setCacheLoadType(annotation.cacheLoadType());
			cacheConf.setTtl(annotation.ttl());
			cacheConf.setTimeUnit(annotation.timeUnit());
			cacheConf.setCacheInvalidateBeforeLoad(annotation.cacheInvalidateBeforeLoad());
			cacheConf.setDataSource(annotation.datasource());
			cacheConf.setCustomCache(annotation.customCache());

			if (StringUtils.isEmpty(cacheConf.getStorageClassName()))
				cacheConf.setStorageClassName(cacheConf.getClassName());

			for (Field field : cacheableClass.getDeclaredFields()) {
				if (field.isAnnotationPresent(MksDisplayField.class))
					cacheConf.getDisplayFields().add(new DisplayField(field.getName(), field.getAnnotation(MksDisplayField.class).header()));
				
				if (field.isAnnotationPresent(MksCacheableColumn.class))
					cacheConf.getCacheMapFields().add(field.getName());

				if (field.isAnnotationPresent(MksIndexedField.class)) {
					MksIndexedField indexedFieldAnn = field.getAnnotation(MksIndexedField.class);
					cacheConf.getIndexedFields().add(
					        new IndexedField(field.getName(), indexedFieldAnn.optionalFieldName(), indexedFieldAnn.isMapCache(), indexedFieldAnn.isOrdered()));
				}
			}
			
			setCacheConfig(cacheConf.getClassName(), cacheConf);
		}

		MkkLogger.log(MkkLevel.INFO, "CacheConfigStorage initialized successfully");
	}

	protected static CacheConfig getCacheConfig(Class<?> clazz) {
		if (clazz != null)
			return getCacheConfig(clazz.getName());

		return null;
	}

	protected static void setCacheConfig(String cacheClassName, CacheConfig cacheConfig) {
		try {
			cacheConfigMap.put(cacheClassName, cacheConfig);
		}
		catch (Exception e) {
			throw new RuntimeException("[ " + cacheClassName + " ] cacheConfigStorage couldn't put to cache !", e);
		}
	}

	protected static CacheConfig getCacheConfig(String cacheClassName) {
		try {
			if (StringUtils.isNotBlank(cacheClassName))
				return cacheConfigMap.get(cacheClassName);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Error occured while getting [" + cacheClassName + "] cacheConfigStorage", e);
			return null;
		}

		return null;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	protected static List<CacheConfig> getCacheConfigList() {
		return new ArrayList(cacheConfigMap.values());
	}

	protected static ArrayList<IndexedField> getCacheConfigCacheFields(String cacheClassName) {
		CacheConfig cacheConfig = getCacheConfig(cacheClassName);
		return cacheConfig.getIndexedFields();
	}

	protected static ArrayList<String> getCacheConfigCacheMapFields(String cacheClassName) {
		CacheConfig cacheConfig = getCacheConfig(cacheClassName);
		return cacheConfig.getCacheMapFields();
	}
}