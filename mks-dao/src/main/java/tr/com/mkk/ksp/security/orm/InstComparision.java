/*
 * Created on 28.Kas.2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.security.orm;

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
 * @author oatas
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INST_COMPARISIONS")
@Where(clause = "RECORD_STATUS='A'")
public class InstComparision {

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INST_COMPARISIONS] tablosundaki [MODULE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "MODULE_NAME")
	private String modulName;

	@Column(name = "OP_DETAIL")
	private String opDetail;

	@NotNull(message = "[INST_COMPARISIONS] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "MSG_ID_OID")
	private String messageOid;

	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrIdOid;

	@Column(name = "SDR_ACC_ID_OID")
	private String sdrAccIdOid;

	@Column(name = "SDR_SUB_ACC_CODE_OID")
	private String sdrSubAccCodeOid;

	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrIdOid;

	@Column(name = "RCV_ACC_ID_OID")
	private String rcvAccIdOid;

	@Column(name = "RCV_SUB_ACC_CODE_OID")
	private String rcvSubAccCodeOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "EXPLANATION")
	private String explanation;

	@Column(name = "BATCH_MSG_ID_OID")
	private String batchMessageOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public InstComparision() {
	}

	/**
	 * full constructor
	 */
	public InstComparision(String modulName, String opDetail, Date opDate,
	        String messageOid, BigDecimal msgSeqNo, String sdrMbrIdOid,
	        String sdrAccIdOid, String sdrSubAccCodeOid, String rcvMbrIdOid,
	        String rcvAccIdOid, String rcvSubAccCodeOid, String isinMicOid,
	        String addDefCodeOid, BigDecimal amount, String explanation,
	        String batchMessageOid) {
		super();
		this.modulName = modulName;
		this.opDetail = opDetail;
		this.opDate = opDate;
		this.messageOid = messageOid;
		this.msgSeqNo = msgSeqNo;
		this.sdrMbrIdOid = sdrMbrIdOid;
		this.sdrAccIdOid = sdrAccIdOid;
		this.sdrSubAccCodeOid = sdrSubAccCodeOid;
		this.rcvMbrIdOid = rcvMbrIdOid;
		this.rcvAccIdOid = rcvAccIdOid;
		this.rcvSubAccCodeOid = rcvSubAccCodeOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.amount = amount;
		this.explanation = explanation;
		this.batchMessageOid = batchMessageOid;
	}

	/**
	 * @return Returns the addDefCodeOid.
	 */
	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	/**
	 * @param addDefCodeOid The addDefCodeOid to set.
	 */
	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	/**
	 * @return Returns the amount.
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @param amount The amount to set.
	 */
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	/**
	 * @return Returns the batchMessageOid.
	 */
	public String getBatchMessageOid() {
		return batchMessageOid;
	}

	/**
	 * @param batchMessageOid The batchMessageOid to set.
	 */
	public void setBatchMessageOid(String batchMessageOid) {
		this.batchMessageOid = batchMessageOid;
	}

	/**
	 * @return Returns the explanation.
	 */
	public String getExplanation() {
		return explanation;
	}

	/**
	 * @param explanation The explanation to set.
	 */
	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	/**
	 * @return Returns the isinMicOid.
	 */
	public String getIsinMicOid() {
		return isinMicOid;
	}

	/**
	 * @param isinMicOid The isinMicOid to set.
	 */
	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	/**
	 * @return Returns the messageOid.
	 */
	public String getMessageOid() {
		return messageOid;
	}

	/**
	 * @param messageOid The messageOid to set.
	 */
	public void setMessageOid(String messageOid) {
		this.messageOid = messageOid;
	}

	/**
	 * @return Returns the modulName.
	 */
	public String getModulName() {
		return modulName;
	}

	/**
	 * @param modulName The modulName to set.
	 */
	public void setModulName(String modulName) {
		this.modulName = modulName;
	}

	/**
	 * @return Returns the msgSeqNo.
	 */
	public BigDecimal getMsgSeqNo() {
		return msgSeqNo;
	}

	/**
	 * @param msgSeqNo The msgSeqNo to set.
	 */
	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the opDate.
	 */
	public Date getOpDate() {
		return opDate;
	}

	/**
	 * @param opDate The opDate to set.
	 */
	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	/**
	 * @return Returns the opDetail.
	 */
	public String getOpDetail() {
		return opDetail;
	}

	/**
	 * @param opDetail The opDetail to set.
	 */
	public void setOpDetail(String opDetail) {
		this.opDetail = opDetail;
	}

	/**
	 * @return Returns the rcvAccIdOid.
	 */
	public String getRcvAccIdOid() {
		return rcvAccIdOid;
	}

	/**
	 * @param rcvAccIdOid The rcvAccIdOid to set.
	 */
	public void setRcvAccIdOid(String rcvAccIdOid) {
		this.rcvAccIdOid = rcvAccIdOid;
	}

	/**
	 * @return Returns the rcvMbrIdOid.
	 */
	public String getRcvMbrIdOid() {
		return rcvMbrIdOid;
	}

	/**
	 * @param rcvMbrIdOid The rcvMbrIdOid to set.
	 */
	public void setRcvMbrIdOid(String rcvMbrIdOid) {
		this.rcvMbrIdOid = rcvMbrIdOid;
	}

	/**
	 * @return Returns the rcvSubAccCodeOid.
	 */
	public String getRcvSubAccCodeOid() {
		return rcvSubAccCodeOid;
	}

	/**
	 * @param rcvSubAccCodeOid The rcvSubAccCodeOid to set.
	 */
	public void setRcvSubAccCodeOid(String rcvSubAccCodeOid) {
		this.rcvSubAccCodeOid = rcvSubAccCodeOid;
	}

	/**
	 * @return Returns the sdrAccIdOid.
	 */
	public String getSdrAccIdOid() {
		return sdrAccIdOid;
	}

	/**
	 * @param sdrAccIdOid The sdrAccIdOid to set.
	 */
	public void setSdrAccIdOid(String sdrAccIdOid) {
		this.sdrAccIdOid = sdrAccIdOid;
	}

	/**
	 * @return Returns the sdrMbrIdOid.
	 */
	public String getSdrMbrIdOid() {
		return sdrMbrIdOid;
	}

	/**
	 * @param sdrMbrIdOid The sdrMbrIdOid to set.
	 */
	public void setSdrMbrIdOid(String sdrMbrIdOid) {
		this.sdrMbrIdOid = sdrMbrIdOid;
	}

	/**
	 * @return Returns the sdrSubAccCodeOid.
	 */
	public String getSdrSubAccCodeOid() {
		return sdrSubAccCodeOid;
	}

	/**
	 * @param sdrSubAccCodeOid The sdrSubAccCodeOid to set.
	 */
	public void setSdrSubAccCodeOid(String sdrSubAccCodeOid) {
		this.sdrSubAccCodeOid = sdrSubAccCodeOid;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InstComparision))
			return false;
		InstComparision castOther = (InstComparision) other;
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
