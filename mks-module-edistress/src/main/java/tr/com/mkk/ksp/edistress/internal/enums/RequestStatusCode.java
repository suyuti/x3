package tr.com.mkk.ksp.edistress.internal.enums;

/**
 * 
 * @author memek
 *
 * >> ENT_HACIZ_ISTEK.DURUM_KODU
 *
 */
public enum RequestStatusCode {

	KAYIT_YARATILMA_ASAMASINDA            ("0"),
	YATIRIMCI_YOK                         ("1"),
	HESAP_YOK                             ("2"),
	BAKIYE_YOK                            ("3"),
	BAKIYE_VAR                            ("4"),
	HACIZ_IPTAL                           ("5"),
	MUTABAKAT_SONRASI_BAKIYE_YOK          ("6"),
	CEVAP_HAZIRLARKEN_BAKIYE_YOK          ("7"),
	MUTABAKAT_SONRASI_BAKIYE_YOK_TEKRARLI ("8"),
	KUYRUKTA_ISLENIYOR                    ("9");
	
	private String dbValue;

	private RequestStatusCode(String dbValue) {
		this.dbValue = dbValue;
	}

	public String getDbValue() {
		return dbValue;
	}

	public static RequestStatusCode getRequestStatusFromDBValue(String dbValue) {
		for (RequestStatusCode requestStatus : RequestStatusCode.values()) {
			if (requestStatus.dbValue.equals(dbValue != null ? dbValue.trim() : ""))
				return requestStatus;
		}

		return KAYIT_YARATILMA_ASAMASINDA;
	}
}
