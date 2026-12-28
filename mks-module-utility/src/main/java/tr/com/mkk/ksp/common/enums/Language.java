package tr.com.mkk.ksp.common.enums;

public enum Language {

	TURKISH		("tr"),
	ENGLISH		("en"),
	ARABIC		("ar");

	private String dbValue;

	private Language(String dbValue) {
		this.dbValue = dbValue;
	}

	public String getDbValue() {
		return dbValue;
	}

	public static Language getLanguageFromDBValue(String dbValue) {
		for (Language language : Language.values()) {
			if (language.dbValue.equals(dbValue != null ? dbValue.trim() : ""))
				return language;
		}

		return TURKISH;
	}
}