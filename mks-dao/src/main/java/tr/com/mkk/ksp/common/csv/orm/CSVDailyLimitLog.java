package tr.com.mkk.ksp.common.csv.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CSV_DAILY_LIMIT_LOG")
@Where(clause = "RECORD_STATUS='A'")
public class CSVDailyLimitLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[CSV_DAILY_LIMIT_LOG] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[CSV_DAILY_LIMIT_LOG] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[CSV_DAILY_LIMIT_LOG] tablosundaki [INCREASE_ROW] kolonu zorunlu bir alandır.")
	@Column(name = "INCREASE_ROW")
	private BigDecimal increaseRow;

	@NotNull(message = "[CSV_DAILY_LIMIT_LOG] tablosundaki [UPDATE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "UPDATE_DATE")
	private Date updateDate;

	@NotNull(message = "[CSV_DAILY_LIMIT_LOG] tablosundaki [UPDATE_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "UPDATE_TIME")
	private String updateTime;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CSV_MSG_FUNCTION_OID")
	private CsvMsgFunction csvMsgFunction;

	/** default constructor */
	public CSVDailyLimitLog() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CSVDailyLimitLog))
			return false;
		CSVDailyLimitLog castOther = (CSVDailyLimitLog) other;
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

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public BigDecimal getIncreaseRow() {
		return increaseRow;
	}

	public void setIncreaseRow(BigDecimal increaseRow) {
		this.increaseRow = increaseRow;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(String updateTime) {
		this.updateTime = updateTime;
	}

}
