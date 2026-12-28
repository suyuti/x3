package tr.com.mkk.ksp.edistress.internal.enums;


/**
 * 
 * @author memek
 *
 * >> ENT_HACIZ_CVP_HESAP_BIL_DHA.KOD
 * >> DIST_INFOS.DIST_TYPE
 * >> DIST_INFO_RELS.DIST_TYPE
 */
public enum DistressType {
	
	E_HACIZ        ("9" ),
	E_SGK_HACIZ    ("12"),
	REHINDEN_HACIZ ("11");
	
	private String dbValue;

	private DistressType(String dbValue) {
		this.dbValue = dbValue;
	}

	public String getDbValue() {
		return dbValue;
	}

	public static DistressType getDhaDecisionCodeFromDBValue(String dbValue) {
		for (DistressType distressType : DistressType.values()) {
			if (distressType.dbValue.equals(dbValue != null ? dbValue.trim() : ""))
				return distressType;
		}

		return E_HACIZ;
	}
}