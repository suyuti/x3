package tr.com.mkk.ksp.common.enums;

public enum EngineExecuterBean {

	KSP_BEAN		("KSPBean"		, "K", 1800000L),
	KSP_BATCH_BEAN	("KSPBatchBean"	, "B", 9000000L),
	LONG_BEAN		("KSPLongBean"	, "D", 3600000L); // For Distress Engines
	
	private EngineExecuterBean(String beanName, String dbValue, long timeout) {
		this.beanName = beanName;
		this.dbColumnValue = dbValue;
		this.timeout = timeout;
	}
	
	private String beanName; 
	private String dbColumnValue;
	private long timeout;
	
	public String getBeanName() {
		return beanName;
	}
	
	public String getDbValue() {
		return dbColumnValue;
	}
	
	public long getTimeout() {
		return timeout;
	}
	
	public static EngineExecuterBean getExecuterBeanFromDBColumnValue(String dbColumnValue) {
		for (EngineExecuterBean bean : EngineExecuterBean.values()) {
			if (bean.dbColumnValue.equals(dbColumnValue))
				return bean;
		}

		return KSP_BEAN;
	}
}