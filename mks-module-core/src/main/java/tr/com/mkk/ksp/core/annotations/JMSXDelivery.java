package tr.com.mkk.ksp.core.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import tr.com.mkk.ksp.core.constants.MksRedeliveryParam;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public abstract @interface JMSXDelivery {
	public abstract boolean check() default true;

	public abstract int limit() default 10;

	public abstract MksRedeliveryParam redeliveryParam() default MksRedeliveryParam.DEFAULT_MDB;
}