package tr.com.mkk.ksp.edistress.internal.enums;

/**
 * 
 * @author memek
 *
 *	>> BANKA_IN.PAKET_TIPI
 *
 */
public enum PackageType {

	HACIZ_ISTEK(1),
	HACIZ_ISLEM(2),
	HACIZ_CEVAP(3),
	HACIZ_IPTAL(4);

	private int dbValue;

	private PackageType(int dbValue) {
		this.dbValue = dbValue;
	}

	public int getDbValue() {
		return dbValue;
	}

	public static PackageType getPackageTypeFromDBValue(int dbValue) {
		for (PackageType packageType : PackageType.values()) {
			if (packageType.dbValue == dbValue)
				return packageType;
		}

		return HACIZ_ISTEK;
	}
}