package tr.com.mkk.ksp.common.enums;

public enum InvestorPasswordOpType {

	ACTIVE("A"),
	PASSIVE("P"),
	E_DEVLET("E"),
	NEW_PASSWORD("N"),
	UPDATE_PASSWORD("U"),
	UPDATE_GREETING_MSG("G");

	private String dbValue;
	
	private InvestorPasswordOpType(String dbValue) {
		this.dbValue = dbValue;
	}

	public String getDbValue() {
		return dbValue;
	}

	public static InvestorPasswordOpType getOpTypeFromDBValue(String dbValue) {
		for (InvestorPasswordOpType opType : InvestorPasswordOpType.values()) {
			if (opType.dbValue.equals(dbValue != null ? dbValue.trim() : ""))
				return opType;
		}

		return NEW_PASSWORD;
	}
}