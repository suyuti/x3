package tr.com.mkk.ksp.core.cache;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.hibernate.type.StringType;

import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.process.orm.DynamicPageConfig;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.core.cache.custom.CustomCache;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;
import tr.com.mkk.ksp.notification.orm.NotificationTemplate;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public abstract class CacheStorage {

	protected static final String FIELD_CACHE_POSTFIX = "FIELD_CACHE";

	protected abstract Object getObject(String cacheKey, String cacheObjectKey);

	protected abstract Collection<Object> getAll(String cacheClassName);

	protected abstract Object getByOid(String oid, String className);

	protected abstract <T extends Serializable> T getCacheObjByFields(Class<T> clazz, List<FilterParam> keyValuePairList);

	protected abstract <T extends Serializable> T getCacheObjByFields(Class<?> clazz, Class<T> clazzCast, List<FilterParam> keyValuePairList);

	protected abstract void putObject(String cacheKey, Object cacheObject, String cacheObjectKey) throws Exception;

	protected abstract void putObject(String cacheKey, Object cacheObject, String cacheObjectKey, long time2LiveInMinutes) throws Exception;

	protected abstract void putCacheObj(String cacheClassName, Object cacheObj, String objid) throws Exception;

	protected abstract void loadCache(String cacheClassName) throws Exception;

	protected abstract void loadCache(String cacheClassName, String objid) throws Exception;

	protected abstract void loadCache(String cacheClassName, String objid, Object cacheObject) throws Exception;

	protected abstract void removeObject(String cacheKey, String cacheObjectKey);

	protected abstract void invalidateCacheStorage(String cacheClassName);

	protected Collection<Object> getAll(String cacheClassName, List<FilterParam> keyValuePairList) {
		// Not supported for Map implementation, only Hazelcast
		return getAll(cacheClassName);
	}

	protected void reLoadCache(String cacheClassName) throws Exception {
		loadCache(cacheClassName);
	}

	protected void reLoadCache(String cacheClassName, String objid) throws Exception {
		loadCache(cacheClassName, objid);
	}

	protected void reLoadCache(String cacheClassName, String objid, Object cacheObject) throws Exception {
		loadCache(cacheClassName, objid, cacheObject);
	}

	@SuppressWarnings("unchecked")
	public static void alterAnnotationValue(Class<?> targetClass, Class<? extends Annotation> targetAnnotation, Annotation targetValue) throws KSPException {
		try {
			Field annotations = Class.class.getDeclaredField("annotations");
			annotations.setAccessible(true);
			Map<Class<? extends Annotation>, Annotation> map = (Map<Class<? extends Annotation>, Annotation>) annotations.get(targetClass);
			map.put(targetAnnotation, targetValue);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	protected Object getByOid(String oid, Class<?> clazz) {
		Object obj = getByOid(oid, clazz.getName());
		if (obj == null)
			MkkLogger.log(MkkLevel.WARN, "Cache [" + clazz.getName() + "], objid [" + oid + "] not found");

		return obj;
	}

	protected Object getStoreObject(String cacheClass, Object cacheObj) throws Exception {
		Object storeObject;
		if (NotificationTemplate.class.getName().equals(cacheClass))
			storeObject = storeValueTemplate(cacheObj);
		else if (ReportDefinition.class.getName().equals(cacheClass))
			storeObject = storeValueReportInfo(cacheObj);
		else if (DynamicPageConfig.class.getName().equals(cacheClass))
			storeObject = storeValueDynamicPageConfig(cacheObj);
		else {
			ArrayList<String> cacheFields = CacheConfigStorage.getCacheConfigCacheMapFields(cacheClass);
			if (cacheFields != null && cacheFields.size() > 0) {
				Class<?> cacheClazz = Class.forName(cacheClass);
				storeObject = cacheClazz.newInstance();
				String getMethodName;
				Object fieldValue;
				String fieldName = "";
				for (String cacheField : cacheFields) {
					fieldName = cacheField.substring(0, 1).toUpperCase(Locale.US) + cacheField.substring(1);
					getMethodName = "get" + fieldName;
					try {
						fieldValue = cacheClazz.getMethod(getMethodName).invoke(cacheObj);
						if (fieldValue != null) {
							cacheClazz.getMethod("set" + fieldName, cacheClazz.getMethod(getMethodName).getReturnType()).invoke(storeObject, fieldValue);
						}
					}
					catch (Exception ex) {
						MkkLogger.log(MkkLevel.WARN, "Cache [" + cacheClass + "]:  Error with method " + getMethodName, ex);
					}
				}
			}
			else
				storeObject = cacheObj;
		}

		return storeObject;
	}

	public static String getObjid(Object cacheObj) throws Exception {
		Method getObjidMethod = cacheObj.getClass().getMethod("getObjid");
		return getObjidMethod.invoke(cacheObj).toString();
	}

	protected void loadCacheCommon(String cacheClassName) throws Exception {
		long t1 = System.currentTimeMillis();
		int entityCount = 0;
		CacheConfig cacheConfig = null;
		try {
			cacheConfig = CacheHelper.getCacheConfig(cacheClassName);
			if(cacheConfig == null)
				throw new KSPException(BaseErrorConstants.XS021_errorCode, "Cache tanımı bulunamadı");
			
			if (cacheConfig.isCustomCache()) {
				Class<?> clazz = Class.forName(cacheClassName);
				((CustomCache) clazz.newInstance()).loadCache();
			}
			else {
				Session session = HibernateUtil.getSession(cacheConfig.getDataSource());

				StringBuilder sbSql = new StringBuilder();
				sbSql.append("select c from ").append(cacheClassName).append(" c ");

				Query<?> query = session.createQuery(sbSql.toString());
				List<?> list = query.list();

				if (cacheConfig.isCacheInvalidateBeforeLoad()) {
					// Clear cache
					invalidateCacheStorage(cacheClassName);

					MkkLogger.log(MkkLevel.WARN, "Cache [ " + cacheClassName + " ] was invalidated !");
				}

				String objid;
				for (Object cacheObj : list) {
					objid = getObjid(cacheObj);

					putCacheObj(cacheClassName, cacheObj, objid);

					entityCount++;
				}
			}
			
			MkkLogger.log(MkkLevel.INFO, String.format("[%-9s] Cache [%-75s] has been loaded successfully. Entity Count : [%6d] Elapsed Time : [%6d]",
					cacheConfig.getCacheType(), cacheClassName, entityCount, (System.currentTimeMillis() - t1)));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.FATAL, "Cache [ " + cacheClassName + " ] could not be loaded", e);
			ExceptionHandler.throwException(e);
		}

	}

	protected Object getObjectByFieldParams(Class<?> clazz, List<FilterParam> keyValuePairList) throws KSPException {
		Iterator<?> iterator = null;
		String cacheClassName = clazz.getName();
		try {
			CacheConfig cacheConfig = CacheHelper.getCacheConfig(cacheClassName);
			if(cacheConfig == null)
				throw new KSPException(BaseErrorConstants.XS021_errorCode, "Cache tanımı bulunamadı");

			Session session = HibernateUtil.getSession(cacheConfig.getDataSource());
			StringBuilder sbSql = new StringBuilder();
			sbSql.append("select c from ").append(cacheClassName).append(" c ");
			sbSql.append(" where 1 = 1");
			int paramNo = 0;
			for (FilterParam keyValuePair : keyValuePairList)
				sbSql.append(" and ").append(keyValuePair.getKey()).append(" = :").append("param_" + paramNo++);

			Query<?> query = session.createQuery(sbSql.toString());
			paramNo = 0;
			for (FilterParam keyValuePair : keyValuePairList)
				query.setParameter("param_" + paramNo++, keyValuePair.getValue(), StringType.INSTANCE);

			iterator = query.iterate();
			if (iterator.hasNext())
				return iterator.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return null;
	}

	protected static String getFilterParamListStr(List<FilterParam> filterParamList) {
		StringBuilder filterParamBuilder = new StringBuilder();
		for (FilterParam filterParam : filterParamList) {
			filterParamBuilder.append(filterParam.toString());
			filterParamBuilder.append(", ");
		}

		return StringUtils.removeEnd(filterParamBuilder.toString(), ", ");
	}

	private Object storeValueTemplate(Object obj) {
		NotificationSimpleTemplate simpleTemplate = new NotificationSimpleTemplate();
		String templateCode = "-";
		try {
			NotificationTemplate temp = (NotificationTemplate) obj;
			templateCode = temp.getTemplateCode();
			simpleTemplate.setObjid(temp.getObjid());
			simpleTemplate.setMsgFunctionOid(temp.getMsgFunctionOid());
			simpleTemplate.setRendererType(TemplateRendererType.getTemplateRendererTypeByRendererType(temp.getRendererType()));
			simpleTemplate.setTemplateCode(templateCode);
			simpleTemplate.setTemplateDesc(temp.getTemplateDesc());
			simpleTemplate.setTemplateObject(HibernateUtil.clobToString(temp.getTemplate()));
			simpleTemplate.setAttachType(temp.getAttachType());
			simpleTemplate.setAttachFileName(temp.getAttachFileName());
			simpleTemplate.setAttachTemplate(temp.getAttachTemplate() != null ? temp.getAttachTemplate().getBytes(1, (int) temp.getAttachTemplate().length()) : null);
			simpleTemplate.setSwiftMessageType(temp.getSwiftMessageType());
			simpleTemplate.setLanguage(temp.getLanguage());
			simpleTemplate.setEcasType(temp.getEcasType());
			simpleTemplate.setCategory(temp.getCategory());
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.ERROR, "NotificationSimpleTemplate olusturulurken hata alinmistir !! Template_Code : [ " + templateCode + " ] ", ex);
		}

		return simpleTemplate;
	}

	private Object storeValueReportInfo(Object obj) {
		String reportName = "-";
		try {
			ReportDefinition reportDefinition = (ReportDefinition) obj;
			reportName = reportDefinition.getReportName();
			return new ReportInfo(reportDefinition);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "ReportInfo olusturulurken hata alinmistir !! Report_Name : [ " + reportName + " ] ", e);
		}

		return null;
	}

	private Object storeValueDynamicPageConfig(Object obj) {
		String pageConfigName = "-";
		try {
			DynamicPageConfig pageConfig = (DynamicPageConfig) obj;
			pageConfigName = pageConfig.getPageName();
			pageConfig.addDefaultColumns();
			return pageConfig;
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "DynamicPageConfig olusturulurken hata alinmistir !! PageConif_Name : [ " + pageConfigName + " ] ", e);
		}

		return null;
	}
}