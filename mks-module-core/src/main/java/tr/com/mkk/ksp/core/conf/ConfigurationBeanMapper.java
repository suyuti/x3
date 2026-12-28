package tr.com.mkk.ksp.core.conf;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.beans.PropertyEditor;
import java.beans.PropertyEditorManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Properties;

public class ConfigurationBeanMapper {

	interface TypeConverter {

		/**
		 * Converts the given String value to an object that can be passed to a
		 * set method using reflection
		 *
		 * @param value the value as String
		 * @return the object
		 */
		public Object getObject(String value);
	}

	static class CharConverter implements TypeConverter {

		public CharConverter() {
		}

		public Object getObject(String value) {
			if (value != null) {
				return Character.valueOf(value.charAt(0));
			}
			else {
				return null;
			}
		}

	}

	// a list of primitives that we will take care of
	private static HashMap primitives = new HashMap();

	public static HashMap getPrimitives() {
		if (!primitives.containsKey("int")) {
			primitives.put("int", Integer.class);
			primitives.put("boolean", Boolean.class);
			primitives.put("double", Double.class);
			primitives.put("float", Float.class);
			primitives.put("long", Long.class);
		}
		return primitives;
	}

	// the char is special and we need a TypeConverter here
	private static HashMap converters = new HashMap();

	public static HashMap getConverters() {
		if (!converters.containsKey("char")) {
			converters.put("char", new CharConverter());
		}
		return converters;
	}

	// none should instantiate this one
	private ConfigurationBeanMapper() {
	}

	public static void mapBean(Object obj, Properties fieldMappings) {
		try {
			BeanInfo binfo = Introspector.getBeanInfo(obj.getClass());
			PropertyDescriptor[] pds = binfo.getPropertyDescriptors();
			for (int i = 0; i < pds.length; i++) {
				PropertyDescriptor pd = pds[i];
				String propName = pd.getName();
				String dbValue = (String) fieldMappings.get(propName);
				if (dbValue != null) {
					Class typeClass;
					String typeName = pd.getPropertyType().getName();
					Object curObject = null;
					if (getConverters().containsKey(typeName)) {
						TypeConverter tc = (TypeConverter) getConverters().get(typeName);
						curObject = tc.getObject(dbValue);
					}
					else if (getPrimitives().containsKey(typeName)) {
						typeClass = (Class) getPrimitives().get(typeName);
						curObject = getParameter(typeClass, dbValue);
					}
					else {
						typeClass = Class.forName(typeName);
						curObject = getParameter(typeClass, dbValue);
					}

					Method setter = pd.getWriteMethod();
					if (setter != null) {
						if (curObject == null && pd.getPropertyType().isPrimitive()) {
							throw new IllegalArgumentException("Null property value for primitive property " + propName);
						}
						setter.invoke(obj, new Object[] { curObject });
					}
					else {
						throw new ConfigurationException("ConfigurationBeanMapper: No setter method found for:" + propName);
					}
				}
			}
		}
		catch (Exception e) {
			throw new ConfigurationException("ConfigurationBeanMapper: Exception while trying to configure bean:" + e.getMessage());
		}
	}

	private static Object getParameter(Class clazz, String value) {
		Object obj = null;
		try {
			PropertyEditor editor = PropertyEditorManager.findEditor(clazz);
			if (editor != null) {
				editor.setAsText(value);
				obj = editor.getValue();
			}
			else {
				Constructor constr = clazz.getDeclaredConstructor(new Class[] { String.class });
				obj = constr.newInstance(new Object[] { value });
			}
		}
		catch (Exception e) {
			throw new ConfigurationException("ConfigurationBeanMapper: Exception while trying to define parameter:" + e.getMessage());
		}
		return obj;
	}
}
