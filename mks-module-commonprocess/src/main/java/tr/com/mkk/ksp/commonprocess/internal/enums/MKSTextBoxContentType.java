package tr.com.mkk.ksp.commonprocess.internal.enums;

public enum MKSTextBoxContentType {
	Plain("P"),
	Alpha("A"),
	Numeric("N"),
	AlphaNumeric("AN");

	private String dbValue;

	private MKSTextBoxContentType(String dbValue) {
		this.dbValue = dbValue;
	}

	public static MKSTextBoxContentType getContentTypeFromDBValue(String dbValue) {
		for (MKSTextBoxContentType contentType : MKSTextBoxContentType.values()) {
			if (contentType.dbValue.equals(dbValue != null ? dbValue.trim() : ""))
				return contentType;
		}

		return Plain;
	}
}