package tr.com.mkk.ksp.edistress.internal.enums;

/**
 * 
 * @author memek
 *
 * >> ENT_HACIZ_ISTEK.HAREKET_DURUM_KOD
 *
 */
public enum RequestDormantStatusCode {

	GIRIS                     ("GR"),
	HAREKETSIZLESTIRILDI      ("HE"),
	HAREKETSIZLESTIRME_IPTAL  ("HI"),
	TEKRAR_HACIZ_KALKTI       ("HK"),
	TEKRAR_HACIZ_YAPILMADI    ("HY"),
	TEKRAR_HACIZ_DEVAM        ("HD");
	
	private String dbValue;

	private RequestDormantStatusCode(String dbValue) {
		this.dbValue = dbValue;
	}

	public String getDbValue() {
		return dbValue;
	}

	public static RequestDormantStatusCode getrequestDormantStatusCodeFromDBValue(String dbValue) {
		for (RequestDormantStatusCode requestDormantStatusCode : RequestDormantStatusCode.values()) {
			if (requestDormantStatusCode.dbValue.equals(dbValue != null ? dbValue.trim() : ""))
				return requestDormantStatusCode;
		}

		return HAREKETSIZLESTIRILDI;
	}
}