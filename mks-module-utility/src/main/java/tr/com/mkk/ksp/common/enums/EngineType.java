package tr.com.mkk.ksp.common.enums;

public enum EngineType {

	ENGINE			("ENGINE_GROUP",			"Normal", 	"quartz-engine", 			"0"),
	ENGINE_CRITICAL	("ENGINE_CRITICAL_GROUP", 	"Kritik",	"quartz-engine-critical", 	"1"),
	ENGINE_OI		("ENGINE_OI_GROUP", 		"Online",	"quartz-engine-oi", 		"2"),
	ENGINE_TVS		("ENGINE_TVS_GROUP", 		"Takas",	"quartz-engine-tvs", 		"3"),
	ENGINE_EDISTRESS("ENGINE_EDISTRESS_GROUP", 	"E-Haciz",	"quartz-engine-edistress",	"4"),
	ENGINE_TURIB	("ENGINE_TURIB_GROUP", 		"Turib",	"quartz-engine-turib",		"5");


	EngineType(String groupName, String engineDesc, String propertyParamKey, String dbColumnValue) {
		this.groupName = groupName;
		this.engineDesc = engineDesc;
		this.propertyParamKey = propertyParamKey;
		this.dbColumnValue = dbColumnValue;
	}

	private String groupName;
	private String engineDesc;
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
	
	public String getEngineDesc() {
		return engineDesc;
	}

	public static EngineType getEngineTypeFromDBColumnValue(String dbColumnValue) {
		for (EngineType engineType : EngineType.values()) {
			if (engineType.dbColumnValue.equals(dbColumnValue))
				return engineType;
		}

		return ENGINE;
	}
}