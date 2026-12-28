/**
 * 
 */
package tr.com.mkk.ksp.common;

import java.util.Locale;

/**
 * @author merden
 * 
 */
public class LangUtil {

	public static final Locale TR_LOCALE = new Locale("tr", "TR");
	public static final Locale US_LOCALE = new Locale("en", "US");

	LangUtil() {
	};

	public static String toUpperCase(String s) {
		return s.toUpperCase(TR_LOCALE);
	}

	public static String toLowerCase(String s) {
		return s.toLowerCase(TR_LOCALE);
	}
}
