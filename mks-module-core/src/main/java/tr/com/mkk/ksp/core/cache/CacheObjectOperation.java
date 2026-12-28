package tr.com.mkk.ksp.core.cache;

import java.io.Serializable;

import tr.com.mkk.dao.cache.enums.CacheType;

public class CacheObjectOperation implements Serializable {

	private static final long serialVersionUID = 1L;

	private CacheType cacheType;
	private String opType; // P(UT), D(DELETE)
	private String cacheKey;
	private Object cacheObject;
	private String cacheObjectKey;
	private long time2LiveInMinutes;
	private boolean isDBObject;

	public CacheType getCacheType() {
		return cacheType;
	}

	public void setCacheType(CacheType cacheType) {
		this.cacheType = cacheType;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getCacheKey() {
		return cacheKey;
	}

	public void setCacheKey(String cacheKey) {
		this.cacheKey = cacheKey;
	}

	public Object getCacheObject() {
		return cacheObject;
	}

	public void setCacheObject(Object cacheObject) {
		this.cacheObject = cacheObject;
	}

	public String getCacheObjectKey() {
		return cacheObjectKey;
	}

	public void setCacheObjectKey(String cacheObjectKey) {
		this.cacheObjectKey = cacheObjectKey;
	}

	public long getTime2LiveInMinutes() {
		return time2LiveInMinutes;
	}

	public void setTime2LiveInMinutes(long time2LiveInMinutes) {
		this.time2LiveInMinutes = time2LiveInMinutes;
	}

	public boolean isDBObject() {
		return isDBObject;
	}

	public void setDBObject(boolean isDBObject) {
		this.isDBObject = isDBObject;
	}
	
}