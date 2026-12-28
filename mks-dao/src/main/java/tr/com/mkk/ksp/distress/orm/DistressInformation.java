package tr.com.mkk.ksp.distress.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DIST_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class DistressInformation implements Serializable {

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
	@NotNull(message = "[DIST_INFOS] tablosundaki [NOTICE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "NOTICE_DATE")
	private Date noticeDate;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INFOS] tablosundaki [EXECUTIVE_OFFICE] kolonu zorunlu bir alandır.")
	@Column(name = "EXECUTIVE_OFFICE")
	private String executiveOffice;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INFOS] tablosundaki [CREDIT_AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "CREDIT_AMOUNT")
	private BigDecimal creditAmount;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INFOS] tablosundaki [IS_CREDIT] kolonu zorunlu bir alandır.")
	@Column(name = "IS_CREDIT")
	private String isCredit;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INFOS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "DIST_DESC")
	private String explanation;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INFOS] tablosundaki [DISTRESS_OWNER_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "DISTRESS_OWNER_FLAG")
	private String ownerFlag;

	/** nullable persistent field */
	@Column(name = "DIST_TYPE")
	private String distType;

	/** nullable persistent field */
	@Column(name = "TAX_OFFICE")
	private String taxOffice;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INFOS] tablosundaki [IS_SUBDIVISION] kolonu zorunlu bir alandır.")
	@Column(name = "IS_SUBDIVISION")
	private String isSubdivision;

	/** nullable persistent field */
	@Column(name = "DISTRESS_REF_NO")
	private BigDecimal refNo;

	/** persistent field */
	@Column(name = "INV_REGNO_OID")
	private String distressInvOid;

	/** nullable persistent field */
	@Column(name = "FILE_NO")
	private String fileNo;

	/** nullable persistent field */
	@Column(name = "CREDIT_MONEY_TYPE")
	private String creditMoneyType;

	/** nullable persistent field */
	@Column(name = "DIST_REASON")
	private String reason;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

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
	@Column(name = "AUTO_DISTRESS")
	private String autoDistress;

	/** nullable persistent field */
	@Column(name = "DIST_REMOVAL_FLAG")
	private String distRemovalFlag;

	@Column(name = "CREATION_DATE")
	@Convert(converter = DateStringConverter.class)
	private String creationDate;

	/** full constructor */
	public DistressInformation(Date noticeDate, String executiveOffice, BigDecimal creditAmount, String isCredit, String opStat, String explanation,
	        String ownerFlag, String isSubdivision, BigDecimal refNo, String distressInvOid, String fileNo, String creditMoneyType, String reaosn,
	        String recordStatus,  String autoDistress, String distRemovalFlag, String distType, String taxOffice) {
		this.noticeDate = noticeDate;
		this.executiveOffice = executiveOffice;
		this.creditAmount = creditAmount;
		this.isCredit = isCredit;
		this.opStat = opStat;
		this.explanation = explanation;
		this.ownerFlag = ownerFlag;
		this.taxOffice = taxOffice;
		this.distType = distType;
		this.isSubdivision = isSubdivision;
		this.refNo = refNo;
		this.distressInvOid = distressInvOid;
		this.fileNo = fileNo;
		this.creditMoneyType = creditMoneyType;
		this.reason = reaosn;
		this.recordStatus = recordStatus;
		this.autoDistress = autoDistress;
		this.distRemovalFlag = distRemovalFlag;
	}

	/** default constructor */
	public DistressInformation() {
	}

	/** minimal constructor */
	public DistressInformation(String distressInvOid) {
		this.distressInvOid = distressInvOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public String getDistRemovalFlag() {
		return distRemovalFlag;
	}

	public void setDistRemovalFlag(String distRemovalFlag) {
		this.distRemovalFlag = distRemovalFlag;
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

	public String getExecutiveOffice() {
		return this.executiveOffice;
	}

	public void setExecutiveOffice(String executiveOffice) {
		this.executiveOffice = executiveOffice;
	}

	public BigDecimal getCreditAmount() {
		return this.creditAmount;
	}

	public void setCreditAmount(BigDecimal creditAmount) {
		this.creditAmount = creditAmount;
	}

	public String getIsCredit() {
		return this.isCredit;
	}

	public void setIsCredit(String isCredit) {
		this.isCredit = isCredit;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getExplanation() {
		return this.explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public String getOwnerFlag() {
		return this.ownerFlag;
	}

	public void setOwnerFlag(String ownerFlag) {
		this.ownerFlag = ownerFlag;
	}

	public String getIsSubdivision() {
		return this.isSubdivision;
	}

	public void setIsSubdivision(String isSubdivision) {
		this.isSubdivision = isSubdivision;
	}

	public BigDecimal getRefNo() {
		return this.refNo;
	}

	public void setRefNo(BigDecimal refNo) {
		this.refNo = refNo;
	}

	public String getDistressInvOid() {
		return this.distressInvOid;
	}

	public void setDistressInvOid(String distressInvOid) {
		this.distressInvOid = distressInvOid;
	}

	public String getFileNo() {
		return this.fileNo;
	}

	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}

	public String getCreditMoneyType() {
		return this.creditMoneyType;
	}

	public void setCreditMoneyType(String creditMoneyType) {
		this.creditMoneyType = creditMoneyType;
	}

	public String getReason() {
		return this.reason;
	}

	public void setReason(String reaosn) {
		this.reason = reaosn;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getAutoDistress() {
		return this.autoDistress;
	}

	public void setAutoDistress(String autoDistress) {
		this.autoDistress = autoDistress;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DistressInformation))
			return false;
		DistressInformation castOther = (DistressInformation) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getUsercode() {
		return usercode;
	}

	public void setUsercode(String usercode) {
		this.usercode = usercode;
	}

	/**
	 * @return Returns the usercodeMbrIdOid.
	 */
	public String getUsercodeMbrIdOid() {
		return usercodeMbrIdOid;
	}

	/**
	 * @param usercodeMbrIdOid The usercodeMbrIdOid to set.
	 */
	public void setUsercodeMbrIdOid(String usercodeMbrIdOid) {
		this.usercodeMbrIdOid = usercodeMbrIdOid;
	}

	public String getDistType() {
		return distType;
	}

	public void setDistType(String distType) {
		this.distType = distType;
	}

	public String getTaxOffice() {
		return taxOffice;
	}

	public void setTaxOffice(String taxOffice) {
		this.taxOffice = taxOffice;
	}

	public String getCreationDate() {
		return this.creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}
}
