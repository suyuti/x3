package tr.com.mkk.ksp.core.cache;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

import tr.com.mkk.dao.cache.enums.CacheLoadTime;
import tr.com.mkk.dao.cache.enums.CacheLoadType;
import tr.com.mkk.dao.cache.enums.CacheType;

public class CacheConfig implements Serializable {

	private static final long serialVersionUID = 1L;

	private String cacheName;
	private String className;
	private String storageClassName;
	private CacheType cacheType;
	private CacheLoadTime cacheLoadTime;
	private CacheLoadType cacheLoadType;
	private long ttl;
	private TimeUnit timeUnit;
	private String dataSource;
	private boolean cacheInvalidateBeforeLoad;
	private boolean loadedOnStartUp;
	private boolean customCache;
	private ArrayList<String> cacheFields;
	private ArrayList<String> cacheMapFields;
	private ArrayList<DisplayField> displayFields;
	private ArrayList<IndexedField> indexedFields;

	public CacheConfig() {
		cacheFields = new ArrayList<String>();
		cacheMapFields = new ArrayList<String>();
		displayFields = new ArrayList<DisplayField>();
		indexedFields = new ArrayList<IndexedField>();
	}

	public String getCacheName() {
		return cacheName;
	}

	public void setCacheName(String cacheName) {
		this.cacheName = cacheName;
	}

	public String getClassName() {
		return className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public String getStorageClassName() {
		return storageClassName;
	}

	public void setStorageClassName(String storageClassName) {
		this.storageClassName = storageClassName;
	}

	public CacheType getCacheType() {
		return cacheType;
	}

	public void setCacheType(CacheType cacheType) {
		this.cacheType = cacheType;
	}

	public ArrayList<String> getCacheFields() {
		return cacheFields;
	}

	public void setCacheFields(ArrayList<String> cacheFields) {
		this.cacheFields = cacheFields;
	}

	public ArrayList<String> getCacheMapFields() {
		return cacheMapFields;
	}

	public void setCacheMapFields(ArrayList<String> cacheMapFields) {
		this.cacheMapFields = cacheMapFields;
	}

	public ArrayList<DisplayField> getDisplayFields() {
		return displayFields;
	}

	public void setDisplayFields(ArrayList<DisplayField> displayFields) {
		this.displayFields = displayFields;
	}

	public CacheLoadTime getCacheLoadTime() {
		return cacheLoadTime;
	}

	public void setCacheLoadTime(CacheLoadTime cacheLoadTime) {
		this.cacheLoadTime = cacheLoadTime;
	}

	public CacheLoadType getCacheLoadType() {
		return cacheLoadType;
	}

	public void setCacheLoadType(CacheLoadType cacheLoadType) {
		this.cacheLoadType = cacheLoadType;
	}

	public ArrayList<IndexedField> getIndexedFields() {
		return indexedFields;
	}

	public void setIndexedFields(ArrayList<IndexedField> indexedFields) {
		this.indexedFields = indexedFields;
	}

	public long getTtl() {
		return ttl;
	}

	public void setTtl(long ttl) {
		this.ttl = ttl;
	}

	public TimeUnit getTimeUnit() {
		return timeUnit;
	}

	public void setTimeUnit(TimeUnit timeUnit) {
		this.timeUnit = timeUnit;
	}

	public boolean isCacheInvalidateBeforeLoad() {
		return cacheInvalidateBeforeLoad;
	}

	public void setCacheInvalidateBeforeLoad(boolean cacheInvalidateBeforeLoad) {
		this.cacheInvalidateBeforeLoad = cacheInvalidateBeforeLoad;
	}

	public boolean isLoadedOnStartUp() {
		return loadedOnStartUp;
	}

	public void setLoadedOnStartUp(boolean loadedOnStartUp) {
		this.loadedOnStartUp = loadedOnStartUp;
	}

	public boolean canReloadOnDemand() {
		return !isLoadedOnStartUp() && getCacheLoadTime().equals(CacheLoadTime.ON_DEMAND) && getCacheLoadType().equals(CacheLoadType.WHOLE);
	}

	public String getDataSource() {
		return dataSource;
	}

	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}

	public boolean isCustomCache() {
		return customCache;
	}

	public void setCustomCache(boolean customCache) {
		this.customCache = customCache;
	}

	public static class DisplayField implements Serializable {
		private static final long serialVersionUID = 1L;
		private String fieldName;
		private String fieldHeader;

		public String getFieldName() {
			return fieldName;
		}

		public void setFieldName(String fieldName) {
			this.fieldName = fieldName;
		}

		public String getFieldHeader() {
			return fieldHeader;
		}

		public void setFieldHeader(String fieldHeader) {
			this.fieldHeader = fieldHeader;
		}

		public DisplayField(String fieldName, String fieldHeader) {
			super();
			this.fieldName = fieldName;
			this.fieldHeader = fieldHeader;
		}
	}

	public static class IndexedField implements Serializable {
		private static final long serialVersionUID = 1L;
		private String fieldName;
		private String optionalFieldName;
		private boolean isMapCache;
		private boolean isOrdered;

		public String getFieldName() {
			return fieldName;
		}

		public void setFieldName(String fieldName) {
			this.fieldName = fieldName;
		}

		public String getOptionalFieldName() {
			return optionalFieldName;
		}

		public void setOptionalFieldName(String optionalFieldName) {
			this.optionalFieldName = optionalFieldName;
		}

		public boolean isOrdered() {
			return isOrdered;
		}

		public void setOrdered(boolean isOrdered) {
			this.isOrdered = isOrdered;
		}

		public boolean isMapCache() {
			return isMapCache;
		}

		public void setMapCache(boolean isMapCache) {
			this.isMapCache = isMapCache;
		}

		public IndexedField(String fieldName, String optionalFieldName, boolean isMapCache, boolean isOrdered) {
			super();
			this.fieldName = fieldName;
			this.optionalFieldName = optionalFieldName;
			this.isMapCache = isMapCache;
			this.isOrdered = isOrdered;
		}
	}
}