/**
 * 
 */
package tr.com.mkk.ksp.core.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import tr.com.mkk.ksp.core.constants.MksComponent;

/**
 * @author myildirim
 *
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Component {
	MksComponent name();
}