package tr.com.mkk.ksp.core.cache;

import java.io.Serializable;

public class CacheRefreshMessage implements Serializable {

	private static final long serialVersionUID = 1L;

	private String messageOid;

	private String objid;

	private String groupName;

	private CacheConfig cacheConfig;

	private boolean isCacheInvalidateBeforeLoad;

	private boolean isUpdateCacheConfig;

	public String getMessageOid() {
		return messageOid;
	}

	public void setMessageOid(String messageOid) {
		this.messageOid = messageOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public CacheConfig getCacheConfig() {
		return cacheConfig;
	}

	public void setCacheConfig(CacheConfig cacheConfig) {
		this.cacheConfig = cacheConfig;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public boolean isCacheInvalidateBeforeLoad() {
		return isCacheInvalidateBeforeLoad;
	}

	public void setCacheInvalidateBeforeLoad(boolean isCacheInvalidateBeforeLoad) {
		this.isCacheInvalidateBeforeLoad = isCacheInvalidateBeforeLoad;
	}


	public boolean isUpdateCacheConfig() {
		return isUpdateCacheConfig;
	}


	public void setUpdateCacheConfig(boolean isUpdateCacheConfig) {
		this.isUpdateCacheConfig = isUpdateCacheConfig;
	}

}