package tr.com.mkk.ksp.notification.internal.constant;

public enum InvNotificationChannel {
	EMAIL("E"),
	SMS("S"),
	PUSH("P");
	
	private String mapValue;

	InvNotificationChannel(String mapValue){
		this.mapValue = mapValue;
	}
	
	public String getMapValue(){
		return this.mapValue;
	}
	
	public static InvNotificationChannel getByMapValue(String mapValue) {
		for (InvNotificationChannel channel : InvNotificationChannel.values()) {
			if(channel.getMapValue().equals(mapValue))
				return channel;
		}
		return null;
	}

	public static InvNotificationChannel getByNotifChannelOid(String notifChannelOid) {
		if (notifChannelOid.equals("EM"))
			return EMAIL;
		else if (notifChannelOid.equals("PS"))
			return PUSH;
		else
			return SMS;
	}
}