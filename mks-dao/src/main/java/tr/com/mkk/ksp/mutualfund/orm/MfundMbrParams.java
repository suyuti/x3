package tr.com.mkk.ksp.mutualfund.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MFUND_MBR_PARAMS")
@Where(clause = "RECORD_STATUS='A'")
public class MfundMbrParams implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_MBR_PARAMS] tablosundaki [DAYS_FOR_NOTIF] kolonu zorunlu bir alandır.")
	@Column(name = "DAYS_FOR_NOTIF")
	private BigDecimal daysForNotification;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_MBR_PARAMS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[MFUND_MBR_PARAMS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "LATEST_NOT_TIME")
	private String latestNotTime;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** full constructor */
	public MfundMbrParams(String msgIdOid, BigDecimal daysForNotification,
	        String mbrIdOid, String isinMicOid, String latestNotTime,
	        String recordStatus, String opStat) {
		this.daysForNotification = daysForNotification;
		this.mbrIdOid = mbrIdOid;
		this.isinMicOid = isinMicOid;
		this.latestNotTime = latestNotTime;
		this.recordStatus = recordStatus;
		this.opStat = opStat;
	}

	/** default constructor */
	public MfundMbrParams() {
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

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MfundMbrParams))
			return false;
		MfundMbrParams castOther = (MfundMbrParams) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

}
