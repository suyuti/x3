package tr.com.mkk.ksp.unknownshare.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "UNKNOWN_INV_SHARES")
@Where(clause = "RECORD_STATUS='A'")
public class UnknownShare implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@NotNull(message = "[UNKNOWN_INV_SHARES] tablosundaki [ISSUER_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISSUER_MBR_ID_OID")
	private String sdrMbrOid;

	@NotNull(message = "[UNKNOWN_INV_SHARES] tablosundaki [RCV_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrOid;

	@NotNull(message = "[UNKNOWN_INV_SHARES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[UNKNOWN_INV_SHARES] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefOid;

	@NotNull(message = "[UNKNOWN_INV_SHARES] tablosundaki [INV_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INV_ACC_ID_OID")
	private String invAccIdOid;

	@NotNull(message = "[UNKNOWN_INV_SHARES] tablosundaki [MBR_KBOH_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_KBOH_ACC_ID_OID")
	private String isrAccIdOid;

	@NotNull(message = "[UNKNOWN_INV_SHARES] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal Amount;

	@NotNull(message = "[UNKNOWN_INV_SHARES] tablosundaki [UNKNOWN_REF_NO] kolonu zorunlu bir alandır.")
	@Column(name = "UNKNOWN_REF_NO")
	private BigDecimal refNo;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "REGISTRY_NO_OID")
	private String invRegNoOid;

	@Column(name = "APPROVAL_DATE")
	@Convert(converter = DateStringConverter.class)
	private String approvalDate;

	@Column(name = "PROCESS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String processDate;

	/** full constructor */
	public UnknownShare(String msgIdOid, BigDecimal msgSeqNo, String sdrMbrOid, String rcvMbrOid, String isinMicOid, String addDefOid,
	        String invAccIdOid, String isrAccIdOid, BigDecimal Amount, BigDecimal refNo, String opStat, String recordStatus, String processDate) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.sdrMbrOid = sdrMbrOid;
		this.rcvMbrOid = rcvMbrOid;
		this.isinMicOid = isinMicOid;
		this.addDefOid = addDefOid;
		this.invAccIdOid = invAccIdOid;
		this.isrAccIdOid = isrAccIdOid;
		this.Amount = Amount;
		this.refNo = refNo;
		this.opStat = opStat;
		this.processDate = processDate;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public UnknownShare() {
	}

	/** minimal constructor */
	public UnknownShare(String sdrMbrOid, String rcvMbrOid, String isinMicOid, String addDefOid, String invAccIdOid, String isrAccIdOid) {
		this.sdrMbrOid = sdrMbrOid;
		this.rcvMbrOid = rcvMbrOid;
		this.isinMicOid = isinMicOid;
		this.addDefOid = addDefOid;
		this.invAccIdOid = invAccIdOid;
		this.isrAccIdOid = isrAccIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getSdrMbrOid() {
		return this.sdrMbrOid;
	}

	public void setSdrMbrOid(String sdrMbrOid) {
		this.sdrMbrOid = sdrMbrOid;
	}

	public String getRcvMbrOid() {
		return this.rcvMbrOid;
	}

	public void setRcvMbrOid(String rcvMbrOid) {
		this.rcvMbrOid = rcvMbrOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefOid() {
		return this.addDefOid;
	}

	public void setAddDefOid(String addDefOid) {
		this.addDefOid = addDefOid;
	}

	public String getInvAccIdOid() {
		return this.invAccIdOid;
	}

	public void setInvAccIdOid(String invAccIdOid) {
		this.invAccIdOid = invAccIdOid;
	}

	public String getIsrAccIdOid() {
		return this.isrAccIdOid;
	}

	public void setIsrAccIdOid(String isrAccIdOid) {
		this.isrAccIdOid = isrAccIdOid;
	}

	public BigDecimal getAmount() {
		return this.Amount;
	}

	public void setAmount(BigDecimal Amount) {
		this.Amount = Amount;
	}

	public BigDecimal getRefNo() {
		return this.refNo;
	}

	public void setRefNo(BigDecimal refNo) {
		this.refNo = refNo;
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
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof UnknownShare))
			return false;
		UnknownShare castOther = (UnknownShare) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the invOid.
	 */
	public String getInvRegNoOid() {
		return invRegNoOid;
	}

	/**
	 * @param invOid The invOid to set.
	 */
	public void setInvRegNoOid(String invRegNoOid) {
		this.invRegNoOid = invRegNoOid;
	}

	/**
	 * @return Returns the approvalDate.
	 */
	public String getApprovalDate() {
		return approvalDate;
	}

	/**
	 * @param approvalDate The approvalDate to set.
	 */
	public void setApprovalDate(String approvalDate) {
		this.approvalDate = approvalDate;
	}

	public String getProcessDate() {
		return processDate;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}
}
