package tr.com.mkk.ksp.distress.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
@Table(name = "DIST_INFO_UPDATE_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class DistInfoUpdateLog implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[DIST_INFO_UPDATE_LOGS] tablosundaki [REC_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "REC_DATE")
	private Date recDate;

	/** persistent field */
	@NotNull(message = "[DIST_INFO_UPDATE_LOGS] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	/** persistent field */
	@NotNull(message = "[DIST_INFO_UPDATE_LOGS] tablosundaki [RELATED_REF_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RELATED_REF_OID")
	private String relatedRefOid;

	/** nullable persistent field */
	@Column(name = "EXECUTIVE_OFFICE")
	private String executiveOffice;

	/** nullable persistent field */
	@Column(name = "FILE_NO")
	private String fileNo;

	/** nullable persistent field */
	@Column(name = "CREDIT_AMOUNT")
	private BigDecimal creditAmount;

	/** nullable persistent field */
	@Column(name = "DESCRIPTION")
	private String explanation;

	/** nullable persistent field */
	@Column(name = "REASON")
	private String reason;

	/** nullable persistent field */
	@Column(name = "DIST_REMOVAL_FLAG")
	private String distRemovalFlag;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INFO_UPDATE_LOGS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INFO_UPDATE_LOGS] tablosundaki [SDR_MBR_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_USERCODE_OID")
	private String sdrMbrUserOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DistInfoUpdateLog(Date recDate, String opType, String relatedRefOid, String executiveOffice, String fileNo, BigDecimal creditAmount,
	        String explanation, String reason, String distRemovalFlag, String msgIdOid, String sdrMbrUserOid, String recordStatus) {
		this.recDate = recDate;
		this.opType = opType;
		this.relatedRefOid = relatedRefOid;
		this.executiveOffice = executiveOffice;
		this.fileNo = fileNo;
		this.creditAmount = creditAmount;
		this.explanation = explanation;
		this.reason = reason;
		this.distRemovalFlag = distRemovalFlag;
		this.msgIdOid = msgIdOid;
		this.sdrMbrUserOid = sdrMbrUserOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DistInfoUpdateLog() {
	}

	/** minimal constructor */
	public DistInfoUpdateLog(Date recDate, String opType, String relatedRefOid) {
		this.recDate = recDate;
		this.opType = opType;
		this.relatedRefOid = relatedRefOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getRecDate() {
		return this.recDate;
	}

	public void setRecDate(Date recDate) {
		this.recDate = recDate;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getRelatedRefOid() {
		return this.relatedRefOid;
	}

	public void setRelatedRefOid(String relatedRefOid) {
		this.relatedRefOid = relatedRefOid;
	}

	public String getExecutiveOffice() {
		return this.executiveOffice;
	}

	public void setExecutiveOffice(String executiveOffice) {
		this.executiveOffice = executiveOffice;
	}

	public String getFileNo() {
		return this.fileNo;
	}

	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}

	public BigDecimal getCreditAmount() {
		return this.creditAmount;
	}

	public void setCreditAmount(BigDecimal creditAmount) {
		this.creditAmount = creditAmount;
	}

	public String getExplanation() {
		return this.explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public String getReason() {
		return this.reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getDistRemovalFlag() {
		return this.distRemovalFlag;
	}

	public void setDistRemovalFlag(String distRemovalFlag) {
		this.distRemovalFlag = distRemovalFlag;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getSdrMbrUserOid() {
		return this.sdrMbrUserOid;
	}

	public void setSdrMbrUserOid(String sdrMbrUserOid) {
		this.sdrMbrUserOid = sdrMbrUserOid;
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
		if (!(other instanceof DistInfoUpdateLog))
			return false;
		DistInfoUpdateLog castOther = (DistInfoUpdateLog) other;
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
