package tr.com.mkk.ksp.core.cache;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.StringUtils;

import com.hazelcast.cluster.Member;
import com.hazelcast.config.CacheDeserializedValues;
import com.hazelcast.config.Config;
import com.hazelcast.config.InMemoryFormat;
import com.hazelcast.config.IndexType;
import com.hazelcast.config.JoinConfig;
import com.hazelcast.config.NearCacheConfig;
import com.hazelcast.config.NetworkConfig;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;
import com.hazelcast.map.listener.MapListener;
import com.hazelcast.query.Predicate;
import com.hazelcast.query.Predicates;
import com.hazelcast.topic.ITopic;

import tr.com.mkk.dao.cache.enums.CacheLoadType;
import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.core.cache.CacheConfig.IndexedField;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public final class HazelcastCacheStorage extends CacheStorage {

	private static HazelcastCacheStorage instance;
	private static boolean isInitialized = false;

	private static final int TIME_TO_LIVE_SECOND = 6000;
	private static final int BACK_UP_COUNT = 1;
	private static final String MAP_CONFIG_NAME = "tr.com.mkk.ksp.*";
	private static final String EMPTY_OBJECT_CACHE = "EMPTY_OBJECT_CACHE";

	private String groupName;
	private String instanceName;
	private HazelcastInstance hazelcastInstance;

	private HazelcastCacheStorage(Map<String, String> parameterMap) {
		try {
			long startTime = System.currentTimeMillis();
			String instanceNameParam = parameterMap.containsKey("instanceName") ? parameterMap.get("instanceName") : "Hazelcast_Instance";
			String memberList = parameterMap.get("clusterMemberList");
			String port = parameterMap.get("port");
			String clusterGroupNameParam = parameterMap.get("clusterGroupName");
			String maxNoHeartbeatParam = parameterMap.get("maxNoHeartbeatParam");

			boolean isDevelopmentEnv = parameterMap.containsKey("isDevelopmentEnv") ? parameterMap.get("isDevelopmentEnv").equals("true") : false;

			if (StringUtils.isBlank(memberList) || StringUtils.isBlank(port))
				throw new RuntimeException("Hazelcast instance couldn't initialize. memberList/port parameters can not be empty !");

			setGroupName(clusterGroupNameParam);

			setInstanceName(instanceNameParam);

			Config config = new Config(instanceNameParam);
			config.setClusterName(clusterGroupNameParam); // Groupname

			config.setProperty("hazelcast.logging.type", "log4j");
			if (StringUtils.isNotBlank(maxNoHeartbeatParam))
				config.setProperty("hazelcast.max.no.heartbeat.seconds", maxNoHeartbeatParam);

			// Network Config
			NetworkConfig networkConfig = config.getNetworkConfig();
			networkConfig.setPort(Integer.parseInt(port))
			        .setPortAutoIncrement(true);

			JoinConfig join = networkConfig.getJoin();
			join.getMulticastConfig().setEnabled(false);
			join.getTcpIpConfig().setEnabled(true)
			        .addMember(memberList);

			config.setNetworkConfig(networkConfig);

			NearCacheConfig nearCacheConfig = new NearCacheConfig()
			        .setInMemoryFormat(InMemoryFormat.OBJECT)
			        .setInvalidateOnChange(false)
			        .setTimeToLiveSeconds(TIME_TO_LIVE_SECOND)
			        .setCacheLocalEntries(true);

			config.getMapConfig(MAP_CONFIG_NAME)
			        .setNearCacheConfig(nearCacheConfig)
			        .setBackupCount(BACK_UP_COUNT)
			        .setCacheDeserializedValues(CacheDeserializedValues.INDEX_ONLY);

			/*
			 * Development ortamında 2 farklı classloader dan ayni hazelcast jar i geliyordu. Bu da MKS2-5015 da belirtilen hataya yol aciyordu ve hazelcast initialize olamiyordu.
			 * 
			 * Sadece development ortamlari icin gecerli asagidaki kod ile tek bir classloader olmasi saglanmistir.
			 * 
			 * Bknz : MKS2-5015
			 * 
			 */
			if (isDevelopmentEnv) {
				ClassLoader coreClassLoader = ServiceLoader.class.getClassLoader();
				Thread current = Thread.currentThread();
				current.setContextClassLoader(coreClassLoader);

				config.setClassLoader(coreClassLoader);
			}

			hazelcastInstance = Hazelcast.newHazelcastInstance(config);

			MkkLogger.log(MkkLevel.INFO, "Hazelcast instance initialized successfully in " + (System.currentTimeMillis() - startTime) + " msn.");

			isInitialized = true;
		}
		catch (Exception e) {
			throw new RuntimeException("Hazelcast instance couldn't initialize !", e);
		}
	}

	synchronized public static void initializeStorage(Map<String, String> parameterMap) {
		String instanceName = parameterMap.containsKey("instanceName") ? parameterMap.get("instanceName") : "Hazelcast_Instance";

		HazelcastInstance currentInstance = Hazelcast.getHazelcastInstanceByName(instanceName);
		if (currentInstance != null) {
			MkkLogger.log(MkkLevel.INFO, "Current hazelcast instance is shutting down...");
			currentInstance.shutdown();
			MkkLogger.log(MkkLevel.INFO, "Current hazelcast instance has been shutdown");
		}

		instance = new HazelcastCacheStorage(parameterMap);
	}

	public static HazelcastCacheStorage getInstance() {
		if (null == instance)
			throw new RuntimeException("Hazelcast instance couldn't initialize !");

		return instance;
	}

	public String getInstanceName() {
		return instanceName;
	}

	public void setInstanceName(String instanceName) {
		this.instanceName = instanceName;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public Member getLocalMember() {
		return hazelcastInstance.getCluster().getLocalMember();
	}

	public void setIndexedFields() {
		List<CacheConfig> cacheConfigList = CacheConfigStorage.getCacheConfigList();
		for (CacheConfig cacheConfig : cacheConfigList) {
			if (cacheConfig.getCacheType().equals(CacheType.HAZELCAST) && !cacheConfig.getIndexedFields().isEmpty()) {
				for (IndexedField indexedField : cacheConfig.getIndexedFields())
					getCacheStorage(cacheConfig.getClassName())
					        .addIndex(IndexType.HASH, StringUtils.isNotBlank(indexedField.getOptionalFieldName()) ? indexedField.getOptionalFieldName() : indexedField.getFieldName());
			}
		}
	}

	public <T extends Serializable> ITopic<T> getTopic(String topicName, Class<T> clazz) {
		return hazelcastInstance.getTopic(topicName);
	}

	public void sendMessageToTopic(String topicName, Object messageObj) {
		hazelcastInstance.getTopic(topicName).publish(messageObj);
	}

	@Override
	public Object getObject(String cacheKey, String cacheObjectKey) {
		return getCacheStorage(cacheKey).get(cacheObjectKey);
	}

	public void addEntryListener(String cacheClassName, MapListener mapListener) {
		getCacheStorage(cacheClassName).addEntryListener(mapListener, true);
	}

	protected Collection<Object> getAll(String cacheClassName) {
		Collection<Object> objectList = getCacheStorage(cacheClassName).values();

		if (!objectList.isEmpty()) {
			// remove null values
			Collection<Object> resultValues = new ArrayList<>();

			Iterator<Object> iterator = objectList.iterator();
			Object obj;
			while (iterator.hasNext()) {
				obj = iterator.next();
				if (obj != null)
					resultValues.add(obj);
			}

			return resultValues;

		}
		else { // Cache may be expired so reload cache by CacheLoadType
			CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(cacheClassName);
			if (cacheConfig.getCacheLoadType().equals(CacheLoadType.WHOLE)) {
				try {
					MkkLogger.log(MkkLevel.WARN, "getAll >> loading all caches for " + cacheClassName);
					loadCache(cacheClassName);
					return getCacheStorage(cacheClassName).values();
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, e.getMessage(), e);
					return new ArrayList<>();
				}
			}
		}

		return new ArrayList<>();
	}

	@SuppressWarnings("unchecked")
	@Override
	protected Collection<Object> getAll(String cacheClassName, List<FilterParam> filterParamList) {
		Collection<Object> objectList = getCacheStorage(cacheClassName).values(buildPredicate(filterParamList));

		if (!objectList.isEmpty()) {
			// remove null values
			Collection<Object> resultValues = new ArrayList<>();

			Iterator<Object> iterator = objectList.iterator();
			Object obj;
			while (iterator.hasNext()) {
				obj = iterator.next();
				if (obj != null)
					resultValues.add(obj);
			}

			return resultValues;
		}
		else { // Cache may be expired so reload cache by CacheLoadType
			CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(cacheClassName);
			if (cacheConfig.getCacheLoadType().equals(CacheLoadType.WHOLE)) {
				try {
					MkkLogger.log(MkkLevel.WARN, "getAll (filterParamList) >> loading all caches for " + cacheClassName);
					loadCache(cacheClassName);
					return getCacheStorage(cacheClassName).values(buildPredicate(filterParamList));
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, e.getMessage(), e);
					return new ArrayList<>();
				}
			}
		}

		return new ArrayList<>();
	}

	protected Object getByOid(String oid, String cacheClassName) {
		if (StringUtils.isBlank(oid))
			return null;

		IMap<Object, Object> cacheStorage = getCacheStorage(cacheClassName);
		if (!cacheStorage.containsKey(oid)) {
			CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(cacheClassName);
			// Cache may be expired so reload cache by CacheLoadType
			if (cacheConfig.getCacheLoadType().equals(CacheLoadType.PARTIAL))
				loadCache(cacheClassName, oid);
			else { // Load all cache
				try {
					MkkLogger.log(MkkLevel.WARN, "getByOid >> loading all caches for " + cacheClassName);
					loadCache(cacheClassName);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, e.getMessage(), e);
					return null;
				}
			}
		}

		return cacheStorage.get(oid);
	}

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
		// From parent
		CacheUtil.loadCacheFromDB(cacheClassName);

		clearEmptyObjectCache(cacheClassName);
	}

	@Override
	protected void loadCache(String cacheClassName, String objid) {
		try {
			CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(cacheClassName);
			Object cacheObj = HibernateUtil.getSession(cacheConfig.getDataSource()).get(Class.forName(cacheClassName), objid);
			IMap<Object, Object> cacheStorage = getCacheStorage(cacheClassName);

			if (cacheObj == null)
				cacheStorage.remove(objid);
			else
				putCacheObj(cacheClassName, cacheObj, objid);

			MkkLogger.log(MkkLevel.INFO, "Cache [ " + cacheClassName + " ], Objid [" + objid + "] has been loaded successfully.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Cache [ " + cacheClassName + " ], Objid [" + objid + "] could not be loaded", e);
		}
	}

	@Override
	protected void loadCache(String cacheClassName, String objid, Object cacheObj) {
		try {
			IMap<Object, Object> cacheStorage = getCacheStorage(cacheClassName);

			if (cacheObj == null)
				cacheStorage.remove(objid);
			else
				putCacheObj(cacheClassName, cacheObj, objid);

			MkkLogger.log(MkkLevel.INFO, "Cache [ " + cacheClassName + " ], Objid [ " + objid + " ] has been loaded successfully.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Cache [ " + cacheClassName + " ], Objid [ " + objid + " ] could not be loaded", e);
		}
	}

	protected static boolean isInitialized() {
		return isInitialized;
	}

	@Override
	public void putObject(String cacheKey, Object cacheObject, String cacheObjectKey) throws Exception {
		IMap<Object, Object> cacheStorage = getCacheStorage(cacheKey);
		CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(cacheKey);
		if (cacheConfig != null)
			cacheStorage.put(cacheObjectKey, cacheObject, cacheConfig.getTtl(), cacheConfig.getTimeUnit());
		else
			cacheStorage.put(cacheObjectKey, cacheObject);
	}

	@Override
	public void putObject(String cacheKey, Object cacheObject, String cacheObjectKey, long time2LiveInMinutes) throws Exception {
		IMap<Object, Object> cacheStorage = getCacheStorage(cacheKey);
		cacheStorage.put(cacheObjectKey, cacheObject, time2LiveInMinutes, TimeUnit.MINUTES);
	}

	protected void putCacheObj(String cacheClassName, Object cacheObj, String objid) throws Exception {
		CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(cacheClassName);
		IMap<Object, Object> cacheStorage = getCacheStorage(cacheClassName);

		Object storeObject = getStoreObject(cacheClassName, cacheObj);
		cacheStorage.put(objid, storeObject, cacheConfig.getTtl(), cacheConfig.getTimeUnit());
	}

	protected void removeObject(String cacheKey, String cacheObjectKey) {
		getCacheStorage(cacheKey).remove(cacheObjectKey);
	}

	protected void invalidateCacheStorage(String cacheClassName) {
		// Clear main cache
		getCacheStorage(cacheClassName).clear();
	}

	protected IMap<Object, Object> getCacheStorage(String cacheClassName) {
		return hazelcastInstance.getMap(cacheClassName);
	}

	@SuppressWarnings("rawtypes")
	private Object getByPredicate(String cacheClassName, Predicate predicate) {
		IMap<Object, Object> cacheStorage = getCacheStorage(cacheClassName);
		Collection<Object> cacheValues = cacheStorage.values(predicate);

		Iterator<Object> it = cacheValues.iterator();
		while (it.hasNext())
			return it.next();

		return null;
	}

	@SuppressWarnings("rawtypes")
	private Predicate buildPredicate(List<FilterParam> filterParamList) {
		Predicate predicate = null;
		for (FilterParam filterParam : filterParamList) {
			if (predicate == null)
				predicate = buildPredicate(filterParam);
			else {
				predicate = Predicates.and(predicate, buildPredicate(filterParam));
			}
		}

		return predicate;
	}

	@SuppressWarnings("rawtypes")
	private Predicate buildPredicate(FilterParam filterParam) {
		if (filterParam.isUseLike())
			return Predicates.like(filterParam.getKey(), filterParam.getValue());
		else
			return Predicates.equal(filterParam.getKey(), filterParam.getValue());
	}

	@SuppressWarnings("unchecked")
	private void putEmptyObjectList(String cacheClassName, List<FilterParam> filterParamList) {
		IMap<Object, Object> cacheStorage = getCacheStorage(EMPTY_OBJECT_CACHE);
		Object object = cacheStorage.get(cacheClassName);
		Set<String> filterParamSet;
		if (object == null)
			filterParamSet = new HashSet<String>();
		else
			filterParamSet = (HashSet<String>) object;

		filterParamSet.add(getFilterParamListStr(filterParamList));

		cacheStorage.put(cacheClassName, filterParamSet);
	}

	@SuppressWarnings("unchecked")
	private boolean isEmptyObject(String cacheClassName, List<FilterParam> filterParamList) {
		IMap<Object, Object> cacheStorage = getCacheStorage(EMPTY_OBJECT_CACHE);
		Object object = cacheStorage.get(cacheClassName);
		if (object == null)
			return false;

		Set<String> filterParamSet = (HashSet<String>) object;
		return filterParamSet.contains(getFilterParamListStr(filterParamList));
	}

	private void clearEmptyObjectCache(String cacheClassName) {
		IMap<Object, Object> cacheStorage = getCacheStorage(EMPTY_OBJECT_CACHE);
		cacheStorage.remove(cacheClassName);
	}

	private Object _getCacheObjByFields(Class<?> clazz, List<FilterParam> filterParamList) {
		String cacheClassName = clazz.getName();

		try {
			boolean isEmptyValue = false;
			for (FilterParam filterParam : filterParamList) {
				if (StringUtils.isEmpty(filterParam.getValue())) {
					isEmptyValue = true;
					break;
				}
			}
			
			Object cacheObj = null;
			if (!isEmptyValue)
				cacheObj = getByPredicate(cacheClassName, buildPredicate(filterParamList));
			
			if (cacheObj != null)
				return cacheObj;
			else {
				if (!isEmptyObject(cacheClassName, filterParamList)) {
					cacheObj = getObjectByFieldParams(clazz, filterParamList);
					if (cacheObj == null) {
						MkkLogger.log(MkkLevel.INFO, "[" + getFilterParamListStr(filterParamList) + "] is empty for [" + cacheClassName + "]");
						putEmptyObjectList(cacheClassName, filterParamList);
						return null;
					}
					
					// Cache may be expired so reload cache by CacheLoadType
					CacheConfig cacheConfig = CacheConfigStorage.getCacheConfig(cacheClassName);
					if (cacheConfig.getCacheLoadType().equals(CacheLoadType.PARTIAL)) {
						String objid = getObjid(cacheObj);
						putCacheObj(cacheClassName, cacheObj, objid);

						return getByOid(objid, clazz);
					}
					else { // Load all cache
						try {
							MkkLogger.log(MkkLevel.WARN, "getCacheObjByFields >> loading all caches for " + cacheClassName);
							loadCache(cacheClassName);

							cacheObj = getByPredicate(cacheClassName, buildPredicate(filterParamList));
							if (cacheObj != null)
								return cacheObj;
						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, e.getMessage(), e);
							return null;
						}
					}
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
		}

		return null;
	}
}