package tr.com.mkk.ksp.common.enums;

public enum BatchType {

	BATCH			("BATCH_GROUP",			"BATCH", 			"quartz-batch", 		"0"),
	BATCH_TVS		("BATCH_TVS_GROUP", 	"BATCH_TVS",		"quartz-batch-tvs", 	"1");

	BatchType(String groupName, String batchDesc, String propertyParamKey, String dbColumnValue) {
		this.groupName = groupName;
		this.batchDesc = batchDesc;
		this.propertyParamKey = propertyParamKey;
		this.dbColumnValue = dbColumnValue;
	}

	private String groupName;
	private String batchDesc;
	private String propertyParamKey;
	private String dbColumnValue;

	public String getGroupName() {
		return groupName;
	}

	public String getPropertyParamKey() {
		return propertyParamKey;
	}

	public String getDbColumnValue() {
		return dbColumnValue;
	}
	
	public String getBatchDesc() {
		return batchDesc;
	}

	public static BatchType getBatchTypeFromDBColumnValue(String dbColumnValue) {
		for (BatchType batchType : BatchType.values()) {
			if (batchType.dbColumnValue.equals(dbColumnValue))
				return batchType;
		}

		return BATCH;
	}
}