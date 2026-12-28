package tr.com.mkk.ksp.common;

import javax.xml.bind.JAXBElement;

public class JsonUtil {

	public static String getJsonStringValue(JAXBElement<String> element) {
		return (element == null || element.isNil()) ? "" : element.getValue();
	}

	public static Integer getJsonIntValue(JAXBElement<Integer> element) {
		return (element == null || element.isNil()) ? Integer.valueOf(0) : element.getValue();
	}

	public static Long getJsonLongValue(JAXBElement<Long> element) {
		return (element == null || element.isNil()) ? Long.valueOf(0) : element.getValue();
	}
}