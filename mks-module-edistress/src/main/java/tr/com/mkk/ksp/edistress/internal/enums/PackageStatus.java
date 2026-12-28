package tr.com.mkk.ksp.edistress.internal.enums;


/**
 * 
 * @author memek
 *
 * >> BANKA_IN.PAKET_DURUM
 * 
 */
public enum PackageStatus {
	
    GIRIS                ("GR"),
    KUYRUKTA_ISLENIYOR   ("W" ),
	CEVAPLAR_HAZIRLANDI  ("ON"),
	ISTEK_GONDERILDI     ("OK"),
	IPTAL_GONDERILDI     ("IP"),
	ISLEM_GONDERILDI     ("IS");
	
	private String dbValue;

	private PackageStatus(String dbValue) {
		this.dbValue = dbValue;
	}

	public String getDbValue() {
		return dbValue;
	}

	public static PackageStatus getPackageStatusFromDBValue(String dbValue) {
		for (PackageStatus packageStatus : PackageStatus.values()) {
			if (packageStatus.dbValue.equals(dbValue != null ? dbValue.trim() : ""))
				return packageStatus;
		}

		return GIRIS;
	}
}