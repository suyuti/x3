/**
 * 
 */
package tr.com.mkk.ksp.core.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import tr.com.mkk.ksp.core.constants.MksServiceEnum;

/**
 * @author myildirim
 *
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface MksService {
	MksServiceEnum serviceName() default MksServiceEnum.EMPTY;
	
	String serviceNameStr() default "";

	String queueName() default "";

	String validatorMethod() default "";

	boolean isLogging() default false;
	
	boolean isSanitize() default false;

	String className() default "";

	boolean isCacheable() default false;

	String cacheParamKey() default "";

	long cacheTTLInMinutes() default 1440; // 1 day
	
	String msgType() default "";
	
	String msgFunction() default "";
}