package tr.com.mkk.ksp.edistress.internal.enums;

/**
 * 
 * @author memek
 *
 * >>  ENT_HACIZ_ISLEM_HESAP_BIL -> TIP
 *
 */
public enum ProcessType {

	HACZIN_TATBIKI  ("1"),
	BLOKE_KALDIRMA  ("2"),
	HACZIN_DEVAMI   ("3");
	
	private String dbValue;

	private ProcessType(String dbValue) {
		this.dbValue = dbValue;
	}

	public String getDbValue() {
		return dbValue;
	}

	public static ProcessType getProcessTypeFromDBValue(String dbValue) {
		for (ProcessType processType : ProcessType.values()) {
			if (processType.dbValue.equals(dbValue != null ? dbValue.trim() : ""))
				return processType;
		}

		return HACZIN_TATBIKI;
	}
}