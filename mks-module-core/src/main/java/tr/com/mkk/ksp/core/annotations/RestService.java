package tr.com.mkk.ksp.core.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface RestService {

	/**
	 * Use comma (,) for seperating multiple channel names >> i.e : "EYAT,KAP,KFS"
	 * @return
	 */
	String allowedChannelNames() default "";
}