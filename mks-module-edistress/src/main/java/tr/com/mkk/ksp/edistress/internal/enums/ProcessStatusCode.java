package tr.com.mkk.ksp.edistress.internal.enums;

/**
 * 
 * @author memek
 *
 * >> ENT_HACIZ_ISLEM.OP_STAT
 *
 */
public enum ProcessStatusCode {

	ISLENMEDI("0"),
	ISLENDI  ("1"),
	KUYRUKTA_ISLENIYOR("2");
	
	private String dbValue;

	private ProcessStatusCode(String dbValue) {
		this.dbValue = dbValue;
	}

	public String getDbValue() {
		return dbValue;
	}

	public static ProcessStatusCode getProcessStatusCodeFromDBValue(String dbValue) {
		for (ProcessStatusCode processStatus : ProcessStatusCode.values()) {
			if (processStatus.dbValue.equals(dbValue != null ? dbValue.trim() : ""))
				return processStatus;
		}

		return ISLENMEDI;
	}
}
