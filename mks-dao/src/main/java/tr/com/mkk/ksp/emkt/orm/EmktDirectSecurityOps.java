package tr.com.mkk.ksp.emkt.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EMKT_DIRECT_SECURITY_OPS")
@Where(clause = "RECORD_STATUS='A'")
public class EmktDirectSecurityOps implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccCodeOid;

	@NotNull(message = "[EMKT_DIRECT_SECURITY_OPS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[EMKT_DIRECT_SECURITY_OPS] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "ENTRY_DEPO_CODE")
	private String entryDepoCode;

	@Column(name = "DESCRIPTION")
	private String description;

	@NotNull(message = "[EMKT_DIRECT_SECURITY_OPS] tablosundaki [OP_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_CODE")
	private String opCode;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@Column(name = "ENTRY_USER_CODE_OID")
	private String entryUserCodeOid;

	@Column(name = "CONFIRM_MSG_ID_OID")
	private String confirmMsgIdOid;

	@Column(name = "CONFIRM_USER_CODE_OID")
	private String confirmUserCodeOid;

	@Column(name = "DEBIT_CREDIT_FLAG")
	private String debitCreditFlag;

	@Column(name = "EMKT_MASTER_OID")
	private String emktMasterOid;

	/**
	 * @return Returns the addDefCodeOid.
	 */
	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	/**
	 * @return Returns the subAccCodeOid.
	 */
	public String getSubAccCodeOid() {
		return subAccCodeOid;
	}

	/**
	 * @param subAccCodeOid The subAccCodeOid to set.
	 */
	public void setSubAccCodeOid(String subAccCodeOid) {
		this.subAccCodeOid = subAccCodeOid;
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
	 * @return Returns the confirmMsgIdOid.
	 */
	public String getConfirmMsgIdOid() {
		return confirmMsgIdOid;
	}

	/**
	 * @param confirmMsgIdOid The confirmMsgIdOid to set.
	 */
	public void setConfirmMsgIdOid(String confirmMsgIdOid) {
		this.confirmMsgIdOid = confirmMsgIdOid;
	}

	/**
	 * @return Returns the confirmUserCodeOid.
	 */
	public String getConfirmUserCodeOid() {
		return confirmUserCodeOid;
	}

	/**
	 * @param confirmUserCodeOid The confirmUserCodeOid to set.
	 */
	public void setConfirmUserCodeOid(String confirmUserCodeOid) {
		this.confirmUserCodeOid = confirmUserCodeOid;
	}

	/**
	 * @return Returns the csdAccIdOid.
	 */
	public String getCsdAccIdOid() {
		return csdAccIdOid;
	}

	/**
	 * @param csdAccIdOid The csdAccIdOid to set.
	 */
	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	/**
	 * @return Returns the debitCreditFlag.
	 */
	public String getDebitCreditFlag() {
		return debitCreditFlag;
	}

	/**
	 * @param debitCreditFlag The debitCreditFlag to set.
	 */
	public void setDebitCreditFlag(String debitCreditFlag) {
		this.debitCreditFlag = debitCreditFlag;
	}

	/**
	 * @return Returns the description.
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description The description to set.
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return Returns the emktMasterOid.
	 */
	public String getEmktMasterOid() {
		return emktMasterOid;
	}

	/**
	 * @param emktMasterOid The emktMasterOid to set.
	 */
	public void setEmktMasterOid(String emktMasterOid) {
		this.emktMasterOid = emktMasterOid;
	}

	/**
	 * @return Returns the entryDepoCode.
	 */
	public String getEntryDepoCode() {
		return entryDepoCode;
	}

	/**
	 * @param entryDepoCode The entryDepoCode to set.
	 */
	public void setEntryDepoCode(String entryDepoCode) {
		this.entryDepoCode = entryDepoCode;
	}

	/**
	 * @return Returns the entryMsgIdOid.
	 */
	public String getEntryMsgIdOid() {
		return entryMsgIdOid;
	}

	/**
	 * @param entryMsgIdOid The entryMsgIdOid to set.
	 */
	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	/**
	 * @return Returns the entryUserCodeOid.
	 */
	public String getEntryUserCodeOid() {
		return entryUserCodeOid;
	}

	/**
	 * @param entryUserCodeOid The entryUserCodeOid to set.
	 */
	public void setEntryUserCodeOid(String entryUserCodeOid) {
		this.entryUserCodeOid = entryUserCodeOid;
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
	 * @return Returns the mbrIdOid.
	 */
	public String getMbrIdOid() {
		return mbrIdOid;
	}

	/**
	 * @param mbrIdOid The mbrIdOid to set.
	 */
	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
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
	 * @return Returns the opCode.
	 */
	public String getOpCode() {
		return opCode;
	}

	/**
	 * @param opCode The opCode to set.
	 */
	public void setOpCode(String opCode) {
		this.opCode = opCode;
	}

	/** default constructor */
	public EmktDirectSecurityOps() {
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EmktDirectSecurityOps))
			return false;
		EmktDirectSecurityOps castOther = (EmktDirectSecurityOps) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

}