package tr.com.mkk.ksp.notification.internal.constant;

public enum InvProcType {
	KOMİSYON("C"),
	PORTFOY("P"),
	EKSTRE("E");

	
	 
	
	private String mapValue;

	InvProcType(String mapValue){
		this.mapValue = mapValue;
	}
	
	public String getMapValue(){
		return this.mapValue;
	}
	
	public static InvProcType getByMapValue(String mapValue) {
		for (InvProcType channel : InvProcType.values()) {
			if(channel.getMapValue().equals(mapValue))
				return channel;
		}
		return null;
	}

	
}