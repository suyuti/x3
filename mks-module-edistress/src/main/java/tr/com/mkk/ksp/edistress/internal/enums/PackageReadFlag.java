package tr.com.mkk.ksp.edistress.internal.enums;

/**
 * 
 * @author memek
 *
 * >> BANKA_IN.OKUNDU
 * 
 */
public enum PackageReadFlag {
	
	OKUNMADI (0),
	OKUNDU   (1);

	private int dbValue;

	private PackageReadFlag(int dbValue) {
		this.dbValue = dbValue;
	}

	public int getDbValue() {
		return dbValue;
	}

	public static PackageReadFlag getPackageReadFlagFromDBValue(int dbValue) {
		for (PackageReadFlag packageReadFlag : PackageReadFlag.values()) {
			if (packageReadFlag.dbValue == dbValue)
				return packageReadFlag;
		}

		return OKUNMADI;
	}
}