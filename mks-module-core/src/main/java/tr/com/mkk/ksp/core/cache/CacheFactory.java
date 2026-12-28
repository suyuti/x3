package tr.com.mkk.ksp.core.cache;

import tr.com.mkk.dao.cache.enums.CacheType;

public class CacheFactory {

	public static CacheStorage getInstance(String cacheName) {
		CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(cacheName);
		return getInstance(cacheConfig);
	}

	public static CacheStorage getInstance(Class<?> clazz) {
		CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(clazz);
		return getInstance(cacheConfig);
	}
	
	public static CacheStorage getInstance(CacheType cacheType) {
		switch (cacheType) {
		case MAP:
			return MapCacheStorage.getInstance();
		case HAZELCAST:
			return HazelcastCacheStorage.getInstance();
		default:
			return HazelcastCacheStorage.getInstance();
		}
	}
	
	private static CacheStorage getInstance(CacheConfig cacheConfig) {
		if (cacheConfig == null)
			return HazelcastCacheStorage.getInstance();

		switch (cacheConfig.getCacheType()) {
		case MAP:
			return MapCacheStorage.getInstance();
		case HAZELCAST:
			return HazelcastCacheStorage.getInstance();
		default:
			return HazelcastCacheStorage.getInstance();
		}
	}

	public static CacheStorage getTestInstance(String cacheType) {
		return getInstance(CacheType.valueOf(cacheType));
	}
}