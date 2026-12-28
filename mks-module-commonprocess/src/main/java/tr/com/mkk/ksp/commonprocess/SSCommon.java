package tr.com.mkk.ksp.commonprocess;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLASS_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTITY_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIELD_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INPUT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROPERTY_DESC_OBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATED_FIELD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UPDATED_ROW_OID;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SSCommonLog;
import tr.com.mkk.ksp.common.process.orm.DynamicComponent;
import tr.com.mkk.ksp.common.process.orm.DynamicPageConfig;
import tr.com.mkk.ksp.common.process.orm.DynamicTableColumn;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.CommonProcess)
public class SSCommon {

	@MksService(serviceName = MksServiceEnum.SERVICE_SS_COMMON_SAVE_OPERATION)
	public static SP save(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String pageConfigOid = spin.getAsString(PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID);
			DynamicPageConfig pageConfig = CacheHelper.getCacheByOid(pageConfigOid, DynamicPageConfig.class);

			checkValidity(spin, null, pageConfig);

			Class<?> clazz = Class.forName(pageConfig.getConfigClassName());

			BeanInfo info = Introspector.getBeanInfo(clazz);
			Object object = clazz.newInstance();

			for (DynamicComponent dd : pageConfig.getPanelComponents()) {
				for (PropertyDescriptor p : info.getPropertyDescriptors()) {
					if (p.getWriteMethod() != null && StringUtils.equalsIgnoreCase(p.getName(), StringUtils.replace(dd.getParameterName(), KSPConstants.SS_OBJECT_KEY, ""))) {
						p.getWriteMethod().invoke(object, getValueWithFieldType(p.getPropertyType().getName(), spin.getAsString(dd.getParameterName())));
						break;
					}
				}
			}

			insertDefaults(info.getPropertyDescriptors(), object, spin);

			session.save(object);

			PropertyDescriptor p = new PropertyDescriptor("objid", clazz);
			SSCommonLog ssCommonLog = new SSCommonLog(spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), clazz.getSimpleName(), p.getReadMethod().invoke(object).toString(), "NEW_RECORD", null, null,
			        new MKKDateTime(true).getTime());

			session.save(ssCommonLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_SS_COMMON_UPDATE_OPERATION)
	public static SP update(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String pageConfigOid = spin.getAsString(PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID);
			DynamicPageConfig pageConfig = CacheHelper.getCacheByOid(pageConfigOid, DynamicPageConfig.class);

			Class<?> clazz = Class.forName(pageConfig.getConfigClassName());
			BeanInfo info = Introspector.getBeanInfo(clazz);
			Map<String, PropertyDescriptor> propertyDescriptorMap = new HashMap<>();

			checkValidity(spin, spin, pageConfig);

			for (DynamicTableColumn dc : pageConfig.getTableColumns()) {
				for (PropertyDescriptor p : info.getPropertyDescriptors()) {
					if (p.getWriteMethod() != null && StringUtils.equalsIgnoreCase(p.getName(), StringUtils.replace(dc.getColumnName(), KSPConstants.SS_OBJECT_KEY, ""))) {
						propertyDescriptorMap.put(dc.getColumnName(), p);
						break;
					}
				}
			}

			Object object = session.get(clazz, spin.getAsString(DynamicPageConfig.COLUMN_NAME_OBJID));
			SP ssCommonLogSP = new SP();
			
			for (Map.Entry<String, PropertyDescriptor> propertyDescriptor : propertyDescriptorMap.entrySet()) {
				Object readValue = propertyDescriptor.getValue().getReadMethod().invoke(object);
				Object writeValue = getValueWithFieldType(propertyDescriptor.getValue().getPropertyType().getName(), spin.getAsString(propertyDescriptor.getKey()));

				Object oldValue = readValue;
				if (oldValue == null)
					oldValue = "";

				if (hasChanged(readValue, writeValue)) {
					
					ssCommonLogSP.clear();
					ssCommonLogSP.put(PARAM_KEY_MSG_ID_OID, spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					ssCommonLogSP.put(PARAM_KEY_ENTITY_NAME, clazz.getSimpleName());
					ssCommonLogSP.put(PARAM_KEY_UPDATED_ROW_OID, spin.getAsString(DynamicPageConfig.COLUMN_NAME_OBJID));
					ssCommonLogSP.put(PARAM_KEY_UPDATED_FIELD,  propertyDescriptor.getKey());
					ssCommonLogSP.put(PARAM_KEY_OLD_VALUE,oldValue.toString());
					ssCommonLogSP.put(PARAM_KEY_NEW_VALUE, String.valueOf(writeValue));
					ssCommonLogSP.putObject(PARAM_KEY_PROPERTY_DESC_OBJECT, propertyDescriptor.getValue());					
					ssCommonLogSP.put(PARAM_KEY_CLASS_NAME, pageConfig.getConfigClassName());
					ssCommonLogSP.put(PARAM_KEY_FIELD_TYPE, propertyDescriptor.getValue().getPropertyType().getName());
					ssCommonLogSP.put(PARAM_KEY_INPUT     , spin.getAsString(propertyDescriptor.getKey()));
					
					ssCommonLogSP.setServiceName(MksServiceEnum.COMMON_PROCESS_SS_COMMON_LOGS_FOR_UPDATE);
					ServiceExecuter.execute(ssCommonLogSP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	
	@MksService(serviceName = MksServiceEnum.COMMON_PROCESS_SS_COMMON_LOGS_FOR_UPDATE)
	public SP ssCommonLogForUpdate(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			MKKDateTime sysdate = new MKKDateTime(true);
			
			String msgIdOid = spIn.getAsString(PARAM_KEY_MSG_ID_OID);
			String entityName = spIn.getAsString(PARAM_KEY_ENTITY_NAME);
			String updatedRowOid = spIn.getAsString(PARAM_KEY_UPDATED_ROW_OID);
			String updatedField = spIn.getAsString(PARAM_KEY_UPDATED_FIELD);
			String oldValue = spIn.getAsString(PARAM_KEY_OLD_VALUE);
			String newValue = spIn.getAsString(PARAM_KEY_NEW_VALUE);
			String className = spIn.getAsString(PARAM_KEY_CLASS_NAME);
			String fieldType = spIn.getAsString(PARAM_KEY_FIELD_TYPE);
			String input = spIn.getAsString(PARAM_KEY_INPUT);
			
			SSCommonLog ssCommonLog = new SSCommonLog(msgIdOid, entityName, updatedRowOid, updatedField, oldValue, newValue, sysdate.getTime());
			session.save(ssCommonLog);
			
			PropertyDescriptor property = (PropertyDescriptor)spIn.getAsObject(PARAM_KEY_PROPERTY_DESC_OBJECT);
			
			Class<?> clazz = Class.forName(className);
			Object object = session.get(clazz, updatedRowOid);
			
			Object writeValue = getValueWithFieldType(fieldType,input);
			property.getWriteMethod().invoke(object, writeValue);
			session.update(object);
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	
	
	
	@MksService(serviceName = MksServiceEnum.SERVICE_SS_COMMON_DELETE_OPERATION)
	public static SP delete(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String pageConfigOid = spin.getAsString(PARAM_KEY_DYNAMIC_PAGE_CONFIG_OID);
			DynamicPageConfig pageConfig = CacheHelper.getCacheByOid(pageConfigOid, DynamicPageConfig.class);

			Class<?> clazz = Class.forName(pageConfig.getConfigClassName());
			BeanInfo info = Introspector.getBeanInfo(clazz);

			checkValidity(spin, spin, pageConfig);

			Object object = session.get(clazz, spin.getAsString(DynamicPageConfig.COLUMN_NAME_OBJID));
			SP ssCommonLogSP = new SP();
			for (PropertyDescriptor p : info.getPropertyDescriptors()) {
				if (p.getWriteMethod() != null && StringUtils.containsIgnoreCase(p.getName(), "record") && StringUtils.containsIgnoreCase(p.getName(), "status")) {

					ssCommonLogSP.clear();
					ssCommonLogSP.put(PARAM_KEY_MSG_ID_OID, spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
					ssCommonLogSP.put(PARAM_KEY_ENTITY_NAME, clazz.getSimpleName());
					ssCommonLogSP.put(PARAM_KEY_UPDATED_ROW_OID, spin.getAsString(DynamicPageConfig.COLUMN_NAME_OBJID));
					ssCommonLogSP.put(PARAM_KEY_UPDATED_FIELD,  p.getName());
					ssCommonLogSP.put(PARAM_KEY_OLD_VALUE, p.getReadMethod().invoke(object).toString());
					ssCommonLogSP.putObject(PARAM_KEY_PROPERTY_DESC_OBJECT, p);
					ssCommonLogSP.put(PARAM_KEY_CLASS_NAME, pageConfig.getConfigClassName());
					ssCommonLogSP.setServiceName(MksServiceEnum.COMMON_PROCESS_SS_COMMON_LOGS_FOR_DELETE);
					ServiceExecuter.execute(ssCommonLogSP);
					break;
				}
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	
	
	@MksService(serviceName = MksServiceEnum.COMMON_PROCESS_SS_COMMON_LOGS_FOR_DELETE)
	public SP ssCommonLogforDelete(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			MKKDateTime sysdate = new MKKDateTime(true);
			
			String msgIdOid = spIn.getAsString(PARAM_KEY_MSG_ID_OID);
			String entityName = spIn.getAsString(PARAM_KEY_ENTITY_NAME);
			String updatedRowOid = spIn.getAsString(PARAM_KEY_UPDATED_ROW_OID);
			String updatedField = spIn.getAsString(PARAM_KEY_UPDATED_FIELD);
			String oldValue = spIn.getAsString(PARAM_KEY_OLD_VALUE);
			String className = spIn.getAsString(PARAM_KEY_CLASS_NAME);
			PropertyDescriptor property = (PropertyDescriptor)spIn.getAsObject(PARAM_KEY_PROPERTY_DESC_OBJECT);
			 
			SSCommonLog ssCommonLog = new SSCommonLog( msgIdOid, entityName, updatedRowOid, updatedField, oldValue, KSPConstants.STATUS_DELETED, sysdate.getTime());
			
			session.save(ssCommonLog);
			
			Class<?> clazz = Class.forName(className);
			Object object = session.get(clazz, updatedRowOid);

			property.getWriteMethod().invoke(object, KSPConstants.STATUS_DELETED);
			session.update(object);

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	
	private static void insertDefaults(PropertyDescriptor[] propertyDescriptors, Object object, SP spin) throws IllegalAccessException, InvocationTargetException, KSPException {

		for (PropertyDescriptor p : propertyDescriptors) {
			if (p.getWriteMethod() != null && (StringUtils.equalsIgnoreCase(p.getName(), "msgIdOid"))) {
				p.getWriteMethod().invoke(object, spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}

			else if (p.getWriteMethod() != null && (StringUtils.equalsIgnoreCase(p.getName(), "msgSeqNo"))) {
				p.getWriteMethod().invoke(object, getValueWithFieldType(p.getPropertyType().getName(), (spin.existsKey("MSG_SEQ_NO") ? spin.getAsString("MSG_SEQ_NO") : "1")));
			}
		}
	}

	private static boolean hasChanged(Object o1, Object o2) {
		boolean result = false;
		if (o1 != null && o2 != null) {
			if (o1 instanceof Date && o2 instanceof Date) {
				if ((((Date) o1).compareTo(((Date) o2)) != 0))
					result = true;
			}
			else {
				if (!o1.toString().equals(o2.toString()))
					result = true;
			}
		}
		else if (o1 != null)
			result = true;
		else if (o2 != null)
			result = true;
		else
			result = false;

		return result;
	}

	private static Object getValueWithFieldType(String fieldType, String input) throws KSPException {
		if (StringUtils.isBlank(input))
			return fieldType.equals(String.class.getName()) ? input : null;
		
		Object output;
		if (fieldType.equals(Date.class.getName())) {
			output = new MKKDateTime(input).getTime();
		}
		else if (fieldType.equals(BigDecimal.class.getName())) {
			output = new BigDecimal(input);
		}
		else if (fieldType.equals(Boolean.class.getName()) || fieldType.equals(boolean.class.getName()))
			output = StringUtils.equals(input, "1") ? Boolean.TRUE : Boolean.valueOf(input);
		else
			output = input;

		return output;

	}

	private static SP checkValidity(SP spin, SP subSP, DynamicPageConfig pageConfig) throws KSPException {
		try {
			SP validitySP = subSP != null ? new SP(spin).putAll(subSP) : new SP(spin);
			if (StringUtils.isNotBlank(pageConfig.getValidateServiceName())) {
				validitySP.setServiceName(MksServiceEnum.valueOf(pageConfig.getValidateServiceName()));
				validitySP.removeAll(KSPConstants.SS_TABLE);

				ServiceExecuter.execute(validitySP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}