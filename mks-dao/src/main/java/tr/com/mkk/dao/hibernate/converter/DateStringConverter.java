package tr.com.mkk.dao.hibernate.converter;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

import org.apache.commons.lang3.StringUtils;

@Converter
public class DateStringConverter implements AttributeConverter<Object, Date> {

	private static final String MKK_DATE_FORMAT = "yyyyMMdd";

	@Override
	public Date convertToDatabaseColumn(Object attributeValue) {
		if (attributeValue instanceof String) {
			String attributeValueStr = (String) attributeValue;
			if (StringUtils.isNoneBlank(attributeValueStr))
				return java.util.Date.from(LocalDate.parse(attributeValueStr, DateTimeFormatter.ofPattern(MKK_DATE_FORMAT)).atStartOfDay()
				        .atZone(getDefautlTimeZone())
				        .toInstant());
		}
		else if (attributeValue instanceof Date)
			return (Date) attributeValue;

		return null;
	}

	@Override
	public String convertToEntityAttribute(Date dbColumnValue) {
		if (dbColumnValue != null) {
			Instant instant = Instant.ofEpochMilli(dbColumnValue.getTime());
			return instant.atZone(getDefautlTimeZone()).toLocalDateTime().format(DateTimeFormatter.ofPattern(MKK_DATE_FORMAT));
		}

		return null;
	}

	private static ZoneId getDefautlTimeZone() {
		// No DST (UTC-3)
		return ZoneId.ofOffset("UTC", ZoneOffset.ofHours(3));
	}
}