package tr.com.mkk.ksp.common.base;

import java.io.Serializable;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.enums.CacheLoadTime;
import tr.com.mkk.dao.cache.enums.CacheLoadType;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "MksServiceCache", cacheLoadTime = CacheLoadTime.ON_DEMAND, cacheLoadType = CacheLoadType.PARTIAL, ttl = 1L)
public class MksServiceCache implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	private String key;

	/** persistent field */
	private SP value;

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public SP getValue() {
		return value;
	}

	public void setValue(SP value) {
		this.value = value;
	}
}