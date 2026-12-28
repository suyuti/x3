package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "GIP_ISIN_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class GipIsinEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "GIP_ISIN_OID")
	private String gipIsinOid;

	@Column(name = "COMM_MULTIPLIER")
	private BigDecimal commisionMultiplier;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APP_CAN_MSG_ID_OID")
	private String appCanMsgIdOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENTRY_DATE")
	private Date entryDate;

	@Column(name = "CANCEL_DATE")
	private Date cancelDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public GipIsinEntry(String isinMicOid, String gipIsinOid, BigDecimal commisionMultiplier, String entryMsgIdOid, String appCanMsgIdOid,
	        String opStat, Date entryDate, Date cancelDate, String recordStatus) {
		this.isinMicOid = isinMicOid;
		this.gipIsinOid = gipIsinOid;
		this.commisionMultiplier = commisionMultiplier;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appCanMsgIdOid = appCanMsgIdOid;
		this.opStat = opStat;
		this.entryDate = entryDate;
		this.cancelDate = cancelDate;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public GipIsinEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getGipIsinOid() {
		return this.gipIsinOid;
	}

	public void setGipIsinOid(String gipIsinOid) {
		this.gipIsinOid = gipIsinOid;
	}

	public BigDecimal getCommisionMultiplier() {
		return this.commisionMultiplier;
	}

	public void setCommisionMultiplier(BigDecimal commisionMultiplier) {
		this.commisionMultiplier = commisionMultiplier;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getAppCanMsgIdOid() {
		return this.appCanMsgIdOid;
	}

	public void setAppCanMsgIdOid(String appCanMsgIdOid) {
		this.appCanMsgIdOid = appCanMsgIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Date getEntryDate() {
		return this.entryDate;
	}

	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}

	public Date getCancelDate() {
		return this.cancelDate;
	}

	public void setCancelDate(Date cancelDate) {
		this.cancelDate = cancelDate;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof GipIsinEntry))
			return false;
		GipIsinEntry castOther = (GipIsinEntry) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

}
