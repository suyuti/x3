package tr.com.mkk.ksp.edistress.internal.enums;

/**
 * 
 * @author memek
 *
 * >> ENT_HACIZ_ISTEK.YANIT_FLAG
 *
 */
public enum RequestReplyFlag {

	YANIT_VERILMEDI("0"),
	YANIT_VERILDI  ("1"),
	CEVAP_MEVCUT   ("2"),
	CEVAP_ISLENIYOR("3");
	
	private String dbValue;

	private RequestReplyFlag(String dbValue) {
		this.dbValue = dbValue;
	}

	public String getDbValue() {
		return dbValue;
	}

	public static RequestReplyFlag getReplyFlagFromDBValue(String dbValue) {
		for (RequestReplyFlag replyFlag : RequestReplyFlag.values()) {
			if (replyFlag.dbValue.equals(dbValue != null ? dbValue.trim() : ""))
				return replyFlag;
		}

		return YANIT_VERILMEDI;
	}
}
