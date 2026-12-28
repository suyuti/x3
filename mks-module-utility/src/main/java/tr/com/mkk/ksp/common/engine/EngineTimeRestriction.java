package tr.com.mkk.ksp.common.engine;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.date.MKKDateTime;

public class EngineTimeRestriction {

	public static final String PROCESS_TYPE_ADD = "A";
	public static final String PROCESS_TYPE_UPDATE = "U";
	public static final String PROCESS_TYPE_DELETE = "D";

	public static final String TIME_RESTRICTION_RECORD_SEPERATOR = "~";

	private static final int POSITION_KEYCODE = 0;
	private static final int POSITION_START_HOUR = 1;
	private static final int POSITION_START_MINUTE = 2;
	private static final int POSITION_START_SECOND = 3;
	private static final int POSITION_END_HOUR = 4;
	private static final int POSITION_END_MINUTE = 5;
	private static final int POSITION_END_SECOND = 6;

	private final static String FIELD_SEPERATOR = ",";

	private String keyCode;
	private String startHour;
	private String startMinute;
	private String startSecond;
	private String endHour;
	private String endMinute;
	private String endSecond;

	public EngineTimeRestriction() {

	}

	public EngineTimeRestriction(String recordStr) {
		initFields(recordStr);
	}
	
	public void initFields(String recordStr) {
		if (StringUtils.isEmpty(recordStr))
			return;

		String[] fields = recordStr.split(FIELD_SEPERATOR);
		if (fields.length != 7)
			return;

		keyCode = fields[POSITION_KEYCODE];
		startHour = fields[POSITION_START_HOUR];
		startMinute = fields[POSITION_START_MINUTE];
		startSecond = fields[POSITION_START_SECOND];
		endHour = fields[POSITION_END_HOUR];
		endMinute = fields[POSITION_END_MINUTE];
		endSecond = fields[POSITION_END_SECOND];
	}

	public String getKeyCode() {
		return keyCode;
	}

	public void setKeyCode(String keyCode) {
		this.keyCode = keyCode;
	}

	public String getStartHour() {
		return startHour;
	}

	public void setStartHour(String startHour) {
		this.startHour = startHour;
	}

	public String getStartMinute() {
		return startMinute;
	}

	public void setStartMinute(String startMinute) {
		this.startMinute = startMinute;
	}

	public String getEndHour() {
		return endHour;
	}

	public void setEndHour(String endHour) {
		this.endHour = endHour;
	}

	public String getEndMinute() {
		return endMinute;
	}

	public void setEndMinute(String endMinute) {
		this.endMinute = endMinute;
	}

	public String getStartSecond() {
		return startSecond;
	}

	public void setStartSecond(String startSecond) {
		this.startSecond = startSecond;
	}

	public String getEndSecond() {
		return endSecond;
	}

	public void setEndSecond(String endSecond) {
		this.endSecond = endSecond;
	}

	public MKKDateTime getStartTime() {
		return new MKKDateTime(Integer.parseInt(startHour), Integer.parseInt(startMinute), Integer.parseInt(startSecond), 0);
	}

	public MKKDateTime getEndTime() {
		return new MKKDateTime(Integer.parseInt(endHour), Integer.parseInt(endMinute), Integer.parseInt(endSecond), 0);
	}

	@Override
	public String toString() {
		return keyCode.concat(FIELD_SEPERATOR).concat(startHour).concat(FIELD_SEPERATOR).concat(startMinute).concat(FIELD_SEPERATOR).concat(startSecond).concat(FIELD_SEPERATOR).concat(endHour).concat(FIELD_SEPERATOR).concat(endMinute).concat(FIELD_SEPERATOR).concat(endSecond);
	}
}
