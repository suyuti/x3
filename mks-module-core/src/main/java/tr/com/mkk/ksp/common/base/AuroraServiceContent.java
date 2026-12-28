package tr.com.mkk.ksp.common.base;

import java.io.Serializable;

import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;

public class AuroraServiceContent implements Serializable {

	private static final long serialVersionUID = 1L;

	private AuroraServiceEnum serviceName;
	private String className;
	private AuroraPurposeEnum messagePurpose;

	public AuroraServiceContent(AuroraServiceEnum serviceNameVal, String classNameVal, AuroraPurposeEnum messagePurposeVal) {
		serviceName = serviceNameVal;
		className = classNameVal;
		messagePurpose = messagePurposeVal;
	}

	public AuroraServiceEnum getServiceName() {
		return serviceName;
	}

	public void setServiceName(AuroraServiceEnum serviceName) {
		this.serviceName = serviceName;
	}

	public String getClassName() {
		return className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public AuroraPurposeEnum getMessagePurpose() {
		return messagePurpose;
	}

	public void setMessagePurpose(AuroraPurposeEnum messagePurpose) {
		this.messagePurpose = messagePurpose;
	}

	public String getMessagePurposeStr() {
		return messagePurpose != null ? messagePurpose.toString() : "";
	}
}