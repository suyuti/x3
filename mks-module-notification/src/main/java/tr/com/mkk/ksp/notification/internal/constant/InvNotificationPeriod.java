package tr.com.mkk.ksp.notification.internal.constant;

public enum InvNotificationPeriod {
	INSTANT("I"),
	DAILY("D"),
	WEEKLY("W"),
	MONTHLY("M"),
	DWORK("D"),
	AWORK("A"),
	QUARTERLY("Q");
	
	private String mapValue;

	InvNotificationPeriod(String mapValue){
		this.mapValue = mapValue;
	}
	
	public String getMapValue(){
		return this.mapValue;
	}
	
	public static InvNotificationPeriod getByMapValue(String mapValue) {
		for (InvNotificationPeriod channel : InvNotificationPeriod.values()) {
			if(channel.getMapValue().equals(mapValue))
				return channel;
		}
		return null;
	}
}


