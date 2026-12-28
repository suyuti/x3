package tr.com.mkk.ksp.core.util;

import java.lang.reflect.Field;

import org.apache.commons.lang3.ArrayUtils;
import org.reflections.Reflections;
import org.reflections.scanners.MethodAnnotationsScanner;
import org.reflections.scanners.SubTypesScanner;
import org.reflections.scanners.TypeAnnotationsScanner;
import org.reflections.util.ClasspathHelper;
import org.reflections.util.ConfigurationBuilder;

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class ReflectionsUtil {

	private static final Reflections mksReflections = new Reflections(new ConfigurationBuilder()
	        .setUrls(ClasspathHelper.forPackage("tr.com.mkk"))
	        .setScanners(new MethodAnnotationsScanner(), new TypeAnnotationsScanner(), new SubTypesScanner()));

	public static void init() {
		MkkLogger.log(MkkLevel.INFO, "ReflectionsUtil initialized.");
	}

	public static Reflections getMksReflections() {
		return mksReflections;
	}

	public static Field[] getAllFields(Class<?> clazz) {
		if (clazz.getSuperclass() != null) {
			return (Field[]) ArrayUtils.addAll(getAllFields(clazz.getSuperclass()), clazz.getDeclaredFields());
		}
		return clazz.getDeclaredFields();
	}
}