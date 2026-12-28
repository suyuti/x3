package tr.com.mkk.ksp.mutualfund.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MFUND_MBR_PRM_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MfundMbrParamEntry implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4276520419914851505L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_MBR_PRM_ENTRIES] tablosundaki [DAYS_FOR_NOTIF] kolonu zorunlu bir alandır.")
	@Column(name = "DAYS_FOR_NOTIF")
	private BigDecimal daysForNotification;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_MBR_PRM_ENTRIES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_MBR_PRM_ENTRIES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_MBR_PRM_ENTRIES] tablosundaki [LATEST_NOT_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "LATEST_NOT_TIME")
	private String latestNotTime;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_MBR_PRM_ENTRIES] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_MBR_PRM_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MFUND_PRM_ID_OID")
	private MfundMbrParams mfundParam;

	/** full constructor */
	public MfundMbrParamEntry(BigDecimal daysForNotification, String mbrIdOid, String isinMicOid, String latestNotTime, String msgIdOid,
	        String opType, String opStat, String recordStatus, tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams mfundParam) {
		this.daysForNotification = daysForNotification;
		this.mbrIdOid = mbrIdOid;
		this.isinMicOid = isinMicOid;
		this.latestNotTime = latestNotTime;
		this.msgIdOid = msgIdOid;
		this.opType = opType;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.mfundParam = mfundParam;
	}

	/** default constructor */
	public MfundMbrParamEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getDaysForNotification() {
		return this.daysForNotification;
	}

	public void setDaysForNotification(BigDecimal daysForNotification) {
		this.daysForNotification = daysForNotification;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getLatestNotTime() {
		return this.latestNotTime;
	}

	public void setLatestNotTime(String latestNotTime) {
		this.latestNotTime = latestNotTime;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams getMfundParam() {
		return this.mfundParam;
	}

	public void setMfundParam(tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams mfundParam) {
		this.mfundParam = mfundParam;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MfundMbrParamEntry))
			return false;
		MfundMbrParamEntry castOther = (MfundMbrParamEntry) other;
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
