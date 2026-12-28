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
@Table(name = "DIST_RMV_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class DistressRemoveInformation implements Serializable {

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
	@NotNull(message = "[DIST_RMV_INFOS] tablosundaki [NOTICE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "NOTICE_DATE")
	private Date noticeDate;

	/** nullable persistent field */
	@NotNull(message = "[DIST_RMV_INFOS] tablosundaki [FILE_NO] kolonu zorunlu bir alandır.")
	@Column(name = "FILE_NO")
	private String fileNo;

	/** nullable persistent field */
	@Column(name = "DIST_REM_COMMENT")
	private String explanation;

	/** nullable persistent field */
	@NotNull(message = "[DIST_RMV_INFOS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "DIST_RMV_REF_NO")
	private BigDecimal refNo;

	/** nullable persistent field */
	@NotNull(message = "[DIST_RMV_INFOS] tablosundaki [RMV_REASON_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "RMV_REASON_FLAG")
	private String reason;

	/** nullable persistent field */
	@NotNull(message = "[DIST_RMV_INFOS] tablosundaki [EXECUTIVE_OFFICE] kolonu zorunlu bir alandır.")
	@Column(name = "EXECUTIVE_OFFICE")
	private String executiveOffice;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@NotNull(message = "[DIST_RMV_INFOS] tablosundaki [INV_REG_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INV_REG_NO_OID")
	private String invRegNoOid;

	/** nullable persistent field */
	@Column(name = "CREDIT_INV_REGNO_OID")
	private String creditInvRegNoOid;

	/** nullable persistent field */
	@Column(name = "CREDIT_MBR_OID")
	private String creditMbrOid;

	/** nullable persistent field */
	@Column(name = "CREDIT_CSD_ACC_ID_OID")
	private String creditCsdAccIdOid;

	/** nullable persistent field */
	@Column(name = "CREDIT_SUB_ACC_ID_OID")
	private String creditSubAccIdOid;

	/** nullable persistent field */
	@Column(name = "MBR_USERCODE")
	private String usercode;

	/** nullable persistent field */
	@Column(name = "USERCODE_MBR_ID_OID")
	private String usercodeMbrIdOid;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "DIST_INFO_OID")
	private String distInfoOid;

	/** nullable persistent field */
	@Column(name = "DIST_REMOVAL_FLAG")
	private String distRemovalFlag;

	/** nullable persistent field */
	@Column(name = "DIST_RMV_TYPE")
	private String distRmvType;

	/** full constructor */
	public DistressRemoveInformation(Date noticeDate, String fileNo, String explanation, String opStat, BigDecimal refNo, String reason,
	        String executiveOffice, String recordStatus, String invRegNoOid, String creditInvRegNoOid, String creditMbrOid, String creditCsdAccIdOid,
	        String creditSubAccIdOid, String usercode, String usercodeMbrIdOid, String msgIdOid, String distInfoOid, String distRemovalFlag,
	        String distRmvType) {
		this.noticeDate = noticeDate;
		this.fileNo = fileNo;
		this.explanation = explanation;
		this.opStat = opStat;
		this.refNo = refNo;
		this.reason = reason;
		this.executiveOffice = executiveOffice;
		this.recordStatus = recordStatus;
		this.invRegNoOid = invRegNoOid;
		this.creditInvRegNoOid = creditInvRegNoOid;
		this.creditMbrOid = creditMbrOid;
		this.creditCsdAccIdOid = creditCsdAccIdOid;
		this.creditSubAccIdOid = creditSubAccIdOid;
		this.usercode = usercode;
		this.usercodeMbrIdOid = usercodeMbrIdOid;
		this.msgIdOid = msgIdOid;
		this.distInfoOid = distInfoOid;
		this.distRemovalFlag = distRemovalFlag;
		this.distRmvType = distRmvType;
	}

	/** default constructor */
	public DistressRemoveInformation() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getNoticeDate() {
		return this.noticeDate;
	}

	public void setNoticeDate(Date noticeDate) {
		this.noticeDate = noticeDate;
	}

	public String getFileNo() {
		return this.fileNo;
	}

	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}

	public String getExplanation() {
		return this.explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public BigDecimal getRefNo() {
		return this.refNo;
	}

	public void setRefNo(BigDecimal refNo) {
		this.refNo = refNo;
	}

	public String getReason() {
		return this.reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getExecutiveOffice() {
		return this.executiveOffice;
	}

	public void setExecutiveOffice(String executiveOffice) {
		this.executiveOffice = executiveOffice;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getInvRegNoOid() {
		return this.invRegNoOid;
	}

	public void setInvRegNoOid(String invRegNoOid) {
		this.invRegNoOid = invRegNoOid;
	}

	public String getCreditInvRegNoOid() {
		return this.creditInvRegNoOid;
	}

	public void setCreditInvRegNoOid(String creditInvRegNoOid) {
		this.creditInvRegNoOid = creditInvRegNoOid;
	}

	public String getCreditMbrOid() {
		return this.creditMbrOid;
	}

	public void setCreditMbrOid(String creditMbrOid) {
		this.creditMbrOid = creditMbrOid;
	}

	public String getCreditCsdAccIdOid() {
		return this.creditCsdAccIdOid;
	}

	public void setCreditCsdAccIdOid(String creditCsdAccIdOid) {
		this.creditCsdAccIdOid = creditCsdAccIdOid;
	}

	public String getCreditSubAccIdOid() {
		return this.creditSubAccIdOid;
	}

	public void setCreditSubAccIdOid(String creditSubAccIdOid) {
		this.creditSubAccIdOid = creditSubAccIdOid;
	}

	public String getUsercode() {
		return this.usercode;
	}

	public void setUsercode(String usercode) {
		this.usercode = usercode;
	}

	public String getUsercodeMbrIdOid() {
		return this.usercodeMbrIdOid;
	}

	public void setUsercodeMbrIdOid(String usercodeMbrIdOid) {
		this.usercodeMbrIdOid = usercodeMbrIdOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getDistInfoOid() {
		return this.distInfoOid;
	}

	public void setDistInfoOid(String distInfoOid) {
		this.distInfoOid = distInfoOid;
	}

	public String getDistRemovalFlag() {
		return this.distRemovalFlag;
	}

	public void setDistRemovalFlag(String distRemovalFlag) {
		this.distRemovalFlag = distRemovalFlag;
	}

	public String getDistRmvType() {
		return this.distRmvType;
	}

	public void setDistRmvType(String distRmvType) {
		this.distRmvType = distRmvType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DistressRemoveInformation))
			return false;
		DistressRemoveInformation castOther = (DistressRemoveInformation) other;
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
