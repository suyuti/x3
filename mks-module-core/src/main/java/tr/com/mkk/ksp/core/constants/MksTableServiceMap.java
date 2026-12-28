package tr.com.mkk.ksp.core.constants;

public enum MksTableServiceMap {

	SERVICE_NAME("BATCH_CONTROL_STATEMENTS,ENGINE_DEFS,BATCH_DEFS,CSV_MSG_FUNCTIONS,EMKT_SERVICES,NOTIF_RULES,REPORT_DEFINITIONS");
	;
	private String tables = null;

	private MksTableServiceMap(String tables) {
		this.tables = tables;
	}

	public String getTables() {
		return tables;
	}
}