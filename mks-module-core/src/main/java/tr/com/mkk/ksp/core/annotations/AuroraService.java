/**
 * 
 */
package tr.com.mkk.ksp.core.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;

/**
 * @author skilic
 *
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface AuroraService {
	AuroraServiceEnum serviceName();

	AuroraPurposeEnum messagePurpose() default AuroraPurposeEnum.PURPOSE_EMPTY;

	// Default MsgType = PQ (Page Query)
}