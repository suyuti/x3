package tr.com.mkk.dao.cache.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface MksIndexedField {
	String optionalFieldName() default "";

	boolean isOrdered() default false;

	boolean isMapCache() default true;
}