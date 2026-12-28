package tr.com.mkk.ksp.common.date;

public enum MKKDateTimeFormat {
	MonthYearWithSlash("MM/yyyy",MKKDateTimeFormatType.DATE),
	YearMonth("yyyyMM",MKKDateTimeFormatType.DATE),
	DayMonthShortYear("ddMMyy",MKKDateTimeFormatType.DATE),
	Time("HHmmss",MKKDateTimeFormatType.TIME),
	TimeWithHourMin("HHmm",MKKDateTimeFormatType.TIME),
	Time_Colon("HH:mm:ss",MKKDateTimeFormatType.TIME),

	Date("ddMMyyyy",MKKDateTimeFormatType.DATE),
	Date_Slash_Short_Year("dd/MM/yy",MKKDateTimeFormatType.DATE),
	Date_Slash("dd/MM/yyyy",MKKDateTimeFormatType.DATE),
	Date_Dot("dd.MM.yyyy",MKKDateTimeFormatType.DATE),
	Date_Dash("dd-MM-yyyy",MKKDateTimeFormatType.DATE),
	DateWithHourMin("ddMMyyyyHHmm", MKKDateTimeFormatType.DATE_TIME),
	DateWithHourMin_Dot("dd.MM.yyyy HH:mm",MKKDateTimeFormatType.DATE_TIME),
	DateTime("ddMMyyyyHHmmss",MKKDateTimeFormatType.DATE_TIME),
	DateTime_Slash("dd/MM/yyyy HH:mm:ss",MKKDateTimeFormatType.DATE_TIME),
	DateTime_Dot("dd.MM.yyyy HH:mm:ss",MKKDateTimeFormatType.DATE_TIME),
	DateTimeWithSS_Dot("dd.MM.yyyy HH:mm:ss.SSS",MKKDateTimeFormatType.DATE_TIME),

	MKKDate("yyyyMMdd",MKKDateTimeFormatType.DATE),
	MKKDate_Dot("yyyy.MM.dd",MKKDateTimeFormatType.DATE),
	MKKDate_Slash("yyyy/MM/dd",MKKDateTimeFormatType.DATE),
	MKKDate_Dash("yyyy-MM-dd",MKKDateTimeFormatType.DATE),
	MKKDateWithHour("yyyyMMddHH",MKKDateTimeFormatType.DATE_TIME),
	MKKDateWithHourMin("yyyyMMddHHmm",MKKDateTimeFormatType.DATE_TIME),
	MKKDateWithHourMinUnderscore("yyyyMMdd_HHmm",MKKDateTimeFormatType.DATE_TIME),
	MKKDateTime("yyyyMMddHHmmss",MKKDateTimeFormatType.DATE_TIME),
	MKKDateTimeDash("yyyy-MM-dd HH:mm:ss",MKKDateTimeFormatType.DATE_TIME),
	MKKDateTimeWithT("yyyy-MM-dd'T'HH:mm:ss", MKKDateTimeFormatType.DATE_TIME),
	MKKDateTimeWithTWithTimeZone("yyyy-MM-dd'T'HH:mm:ssZ",MKKDateTimeFormatType.ZONED_DATE_TIME),
	MKKDate_ShortYear("yyMMdd",MKKDateTimeFormatType.DATE),
	
	Turib_DateTime("yyyyMMdd HHmmss",MKKDateTimeFormatType.DATE_TIME),
	OracleDateTime("yyyy-MM-dd HH:mm:ss.S",MKKDateTimeFormatType.DATE_TIME);

	private String format = "";
	private MKKDateTimeFormatType formatType;

	private MKKDateTimeFormat(String formatStr, MKKDateTimeFormatType formatTypeVal) {
		format = formatStr;
		formatType = formatTypeVal;
	}

	public String getFormat() {
		return format;
	}
	
	public MKKDateTimeFormatType getFormatType() {
		return formatType;
	}
	
	public static MKKDateTimeFormat getMKKDateTimeFormat(String formatVal){
		for (MKKDateTimeFormat mkkDateTimeFormat : MKKDateTimeFormat.values())
			if(mkkDateTimeFormat.getFormat().equals(formatVal))
				return mkkDateTimeFormat;

		throw new IllegalArgumentException("[ " + formatVal + " ] MKK tarih formatları arasında yer almamaktadır.");
	}
}