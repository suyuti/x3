package tr.com.mkk.ksp.common.csv.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CSV_DAILY_LIMIT")
@Where(clause = "RECORD_STATUS='A'")
public class CSVDailyLimit implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[CSV_DAILY_LIMIT] tablosundaki [DAILY_LIMIT] kolonu zorunlu bir alandır.")
	@Column(name = "DAILY_LIMIT")
	private BigDecimal dailyLimit;

	@NotNull(message = "[CSV_DAILY_LIMIT] tablosundaki [PROCESS_ROW] kolonu zorunlu bir alandır.")
	@Column(name = "PROCESS_ROW")
	private BigDecimal processRow;

	@NotNull(message = "[CSV_DAILY_LIMIT] tablosundaki [PROCESS_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "PROCESS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String processDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[CSV_DAILY_LIMIT] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CSV_MSG_FUNCTION_OID")
	private CsvMsgFunction csvMsgFunction;

	/** default constructor */
	public CSVDailyLimit() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CSVDailyLimit))
			return false;
		CSVDailyLimit castOther = (CSVDailyLimit) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction getCsvMsgFunction() {
		return csvMsgFunction;
	}

	public void setCsvMsgFunction(
	        tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction csvMsgFunction) {
		this.csvMsgFunction = csvMsgFunction;
	}

	public BigDecimal getDailyLimit() {
		return dailyLimit;
	}

	public void setDailyLimit(BigDecimal dailyLimit) {
		this.dailyLimit = dailyLimit;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getProcessRow() {
		return processRow;
	}

	public void setProcessRow(BigDecimal processRow) {
		this.processRow = processRow;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getProcessDate() {
		return processDate;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

}
