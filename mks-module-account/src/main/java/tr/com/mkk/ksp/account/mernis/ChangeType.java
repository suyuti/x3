package tr.com.mkk.ksp.account.mernis;

public enum ChangeType {

	YERLESIMYERI("YERLESIMYERI", 1),
	KISIBILGISI("KISIBILGISI", 2),
	KISIVEYERLESIMYERI("KISIVEYERLESIMYERI", 3),
	CUZDAN("CUZDAN", 4),
	YERLESIMYERIVECUZDAN("YERLESIMYERIVECUZDAN", 5),
	KISIVECUZDAN("KISIVECUZDAN", 6),
	KISIVEYERLESIMYERIVECUZDAN("KISIVEYERLESIMYERIVECUZDAN", 7);

	private String type;
	private Integer code;

	private ChangeType(String type, Integer code) {
		this.code = code;
	}

	public String getType() {
		return type;
	}

	public Integer getCode() {
		return code;
	}

	public static boolean isAddressChanged(Integer changeType) {
		return changeType.equals(YERLESIMYERI.getCode()) || changeType.equals(KISIVEYERLESIMYERI.getCode()) || changeType.equals(YERLESIMYERIVECUZDAN.getCode())
		        || changeType.equals(KISIVEYERLESIMYERIVECUZDAN.getCode());
	}

	public static boolean isPersonChanged(Integer changeType) {
		return !changeType.equals(YERLESIMYERI.getCode());
	}
}