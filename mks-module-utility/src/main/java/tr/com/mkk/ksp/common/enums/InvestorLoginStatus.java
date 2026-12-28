package tr.com.mkk.ksp.common.enums;

public enum InvestorLoginStatus {

	SUCCEEDED("S", "Başarılı Giriş"),
	FAILED("F", "Hatalı Deneme"),
	BLOCKED("B", "Bloke Oldu"),
	INVALID("I", "Geçersiz Yatırımcı");
	
	private String dbValue;
	private String statusDesc;
	
	private InvestorLoginStatus(String dbValue, String statusDesc) {
		this.dbValue = dbValue;
		this.statusDesc = statusDesc;
	}

	public String getDbValue() {
		return dbValue;
	}

	public String getStatusDesc() {
		return statusDesc;
	}

	public static InvestorLoginStatus getLoginStatusFromDBValue(String dbValue) {
		for (InvestorLoginStatus opType : InvestorLoginStatus.values()) {
			if (opType.dbValue.equals(dbValue != null ? dbValue.trim() : ""))
				return opType;
		}

		return SUCCEEDED;
	}
}