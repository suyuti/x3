package tr.com.mkk.ksp.common.enums;

public enum ServiceGroup {
	TURIB_INFORMATIONAL ("TuribInformationalServices"),
	TURIB_OPERATIONAL   ("TuribOperationalServices"  ),
	MEMBER_OPERATIONAL  ("MemberOperationalServices" ),
	EMTIA_OPERATIONAL   ("Emtia" 					 );

	private String serviceGroupName;
	
	ServiceGroup(String serviceGroupName){
		this.serviceGroupName = serviceGroupName;
	}

	public String getServiceGroupName() {
		return serviceGroupName;
	}

	void setServiceGroupName(String serviceGroupName) {
		this.serviceGroupName = serviceGroupName;
	}
}