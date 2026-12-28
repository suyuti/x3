package tr.com.mkk.dao.cache.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.concurrent.TimeUnit;

import tr.com.mkk.dao.cache.enums.CacheLoadTime;
import tr.com.mkk.dao.cache.enums.CacheLoadType;
import tr.com.mkk.dao.cache.enums.CacheType;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface MksCacheable {
	String cacheName();

	String storageCacheClass() default "";

	CacheType cacheType() default CacheType.HAZELCAST;

	CacheLoadTime cacheLoadTime() default CacheLoadTime.MKS_START_UP;

	CacheLoadType cacheLoadType() default CacheLoadType.WHOLE;

	boolean cacheInvalidateBeforeLoad() default false;

	long ttl() default 30L;

	TimeUnit timeUnit() default TimeUnit.DAYS;

	String datasource() default "MKKDS";

	boolean customCache() default false;
}