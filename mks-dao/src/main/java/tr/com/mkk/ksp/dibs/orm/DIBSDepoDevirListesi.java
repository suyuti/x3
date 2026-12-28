package tr.com.mkk.ksp.dibs.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DIBS_DEPO_DEVIR_LISTESI")
@Where(clause = "RECORD_STATUS='A'")
public class DIBSDepoDevirListesi implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	@Column(name = "CONFIRM_MSG_ID_OID")
	private String confirmMsgIdOid;

	@Column(name = "REL_MSG_ID_OID")
	private String relMsgIdOid;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [SDR_BANK_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_BANK_CODE_OID")
	private String sdrBankCodeOid;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [SDR_BANK_BRANCH_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_BANK_BRANCH_OID")
	private String sdrBankBranchCodeOid;

	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrIdOid;

	@Column(name = "SDR_ACC_ID_OID")
	private String sdrAccIdOid;

	@Column(name = "SDR_SUB_ACC_CODE_OID")
	private String sdrSubAccIdOid;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [RCV_BANK_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_BANK_CODE_OID")
	private String rcvBankCodeOid;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [RCV_BANK_BRANCH_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_BANK_BRANCH_OID")
	private String rcvBankBranchCodeOid;

	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrIdOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [ADD_DEF_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE")
	private String addDefCode;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "ENTRY_DEPO_CODE")
	private String entryDepoCode;

	@Column(name = "EXIT_DEPO_CODE")
	private String exitDepoCode;

	@Column(name = "PURCHASING_DATE")
	private Date purchasingDate;

	@Column(name = "RCV_INV_NAME")
	private String rcvInvName;

	@Column(name = "PURCHASING_COST")
	private BigDecimal purchasingCost;

	@Column(name = "RCV_ACC_ID_OID")
	private String rcvAccIdOid;

	@Column(name = "RCV_ACC_NO")
	private String rcvAccNo;

	@Column(name = "RCV_SUB_ACC_CODE_OID")
	private String rcvSubAccIdOid;

	@Column(name = "DEPO_TRANSFER_COMMENT")
	private String description;

	@Column(name = "CANCEL_UPDATE_REASON")
	private String cancelUpdateReason;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [ENTRY_EXIT_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRY_EXIT_CODE")
	private String entryExitCode;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String state;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [ERROR_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@Column(name = "ENTRY_USERCODE_OID")
	private String entryUserCodeOid;

	@Column(name = "CONFIRM_USERCODE_OID")
	private String confirmUserCodeOid;

	@Column(name = "EMKTMASTER_OID")
	private String emktMasterOid;

	@NotNull(message = "[DIBS_DEPO_DEVIR_LISTESI] tablosundaki [MESAJ_TARIHI] kolonu zorunlu bir alandır.")
	@Column(name = "MESAJ_TARIHI")
	private Date msgDate;

	/**
	 * @return Returns the addDefCode.
	 */
	public String getAddDefCode() {
		return addDefCode;
	}

	/**
	 * @return Returns the rcvSubAccIdOid.
	 */
	public String getRcvSubAccIdOid() {
		return rcvSubAccIdOid;
	}

	/**
	 * @param rcvSubAccIdOid The rcvSubAccIdOid to set.
	 */
	public void setRcvSubAccIdOid(String rcvSubAccIdOid) {
		this.rcvSubAccIdOid = rcvSubAccIdOid;
	}

	/**
	 * @return Returns the creationDate.
	 */
	public Date getMsgDate() {
		return msgDate;
	}

	/**
	 * @param addDefCode The addDefCode to set.
	 */
	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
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
	 * @return Returns the cancelUpdateReason.
	 */
	public String getCancelUpdateReason() {
		return cancelUpdateReason;
	}

	/**
	 * @param cancelUpdateReason The cancelUpdateReason to set.
	 */
	public void setCancelUpdateReason(String cancelUpdateReason) {
		this.cancelUpdateReason = cancelUpdateReason;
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
	 * @return Returns the entryExitCode.
	 */
	public String getEntryExitCode() {
		return entryExitCode;
	}

	/**
	 * @param entryExitCode The entryExitCode to set.
	 */
	public void setEntryExitCode(String entryExitCode) {
		this.entryExitCode = entryExitCode;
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
	 * @return Returns the errorCodeOid.
	 */
	public String getErrorCodeOid() {
		return errorCodeOid;
	}

	/**
	 * @param errorCodeOid The errorCodeOid to set.
	 */
	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	/**
	 * @return Returns the exitDepoCode.
	 */
	public String getExitDepoCode() {
		return exitDepoCode;
	}

	/**
	 * @param exitDepoCode The exitDepoCode to set.
	 */
	public void setExitDepoCode(String exitDepoCode) {
		this.exitDepoCode = exitDepoCode;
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
	 * @return Returns the msgIdOid.
	 */
	public String getMsgIdOid() {
		return msgIdOid;
	}

	/**
	 * @param msgIdOid The msgIdOid to set.
	 */
	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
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
	 * @return Returns the purchasingDate.
	 */
	public Date getPurchasingDate() {
		return purchasingDate;
	}

	/**
	 * @param purchasingDate The purchasingDate to set.
	 */
	public void setPurchasingDate(Date purchasingDate) {
		this.purchasingDate = purchasingDate;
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
	 * @return Returns the rcvBankBranchCodeOid.
	 */
	public String getRcvBankBranchCodeOid() {
		return rcvBankBranchCodeOid;
	}

	/**
	 * @param rcvBankBranchCodeOid The rcvBankBranchCodeOid to set.
	 */
	public void setRcvBankBranchCodeOid(String rcvBankBranchCodeOid) {
		this.rcvBankBranchCodeOid = rcvBankBranchCodeOid;
	}

	/**
	 * @return Returns the rcvBankCodeOid.
	 */
	public String getRcvBankCodeOid() {
		return rcvBankCodeOid;
	}

	/**
	 * @param rcvBankCodeOid The rcvBankCodeOid to set.
	 */
	public void setRcvBankCodeOid(String rcvBankCodeOid) {
		this.rcvBankCodeOid = rcvBankCodeOid;
	}

	/**
	 * @return Returns the rcvInvName.
	 */
	public String getRcvInvName() {
		return rcvInvName;
	}

	/**
	 * @param rcvInvName The rcvInvName to set.
	 */
	public void setRcvInvName(String rcvInvName) {
		this.rcvInvName = rcvInvName;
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
	 * @return Returns the sdrBankBranchCodeOid.
	 */
	public String getSdrBankBranchCodeOid() {
		return sdrBankBranchCodeOid;
	}

	/**
	 * @param sdrBankBranchCodeOid The sdrBankBranchCodeOid to set.
	 */
	public void setSdrBankBranchCodeOid(String sdrBankBranchCodeOid) {
		this.sdrBankBranchCodeOid = sdrBankBranchCodeOid;
	}

	/**
	 * @return Returns the sdrBankCodeOid.
	 */
	public String getSdrBankCodeOid() {
		return sdrBankCodeOid;
	}

	/**
	 * @param sdrBankCodeOid The sdrBankCodeOid to set.
	 */
	public void setSdrBankCodeOid(String sdrBankCodeOid) {
		this.sdrBankCodeOid = sdrBankCodeOid;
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
	 * @return Returns the sdrSubAccIdOid.
	 */
	public String getSdrSubAccIdOid() {
		return sdrSubAccIdOid;
	}

	/**
	 * @param sdrSubAccIdOid The sdrSubAccIdOid to set.
	 */
	public void setSdrSubAccIdOid(String sdrSubAccIdOid) {
		this.sdrSubAccIdOid = sdrSubAccIdOid;
	}

	/**
	 * @return Returns the state.
	 */
	public String getState() {
		return state;
	}

	/**
	 * @param state The state to set.
	 */
	public void setState(String state) {
		this.state = state;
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
	 * @return Returns the cancelMsgIdOid.
	 */
	public String getCancelMsgIdOid() {
		return cancelMsgIdOid;
	}

	/**
	 * @param cancelMsgIdOid The cancelMsgIdOid to set.
	 */
	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	/**
	 * @return Returns the purchasingCost.
	 */
	public BigDecimal getPurchasingCost() {
		return purchasingCost;
	}

	/**
	 * @param purchasingCost The purchasingCost to set.
	 */
	public void setPurchasingCost(BigDecimal purchasingCost) {
		this.purchasingCost = purchasingCost;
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
	 * @return Returns the relMsgIdOid.
	 */
	public String getRelMsgIdOid() {
		return relMsgIdOid;
	}

	/**
	 * @param relMsgIdOid The relMsgIdOid to set.
	 */
	public void setRelMsgIdOid(String relMsgIdOid) {
		this.relMsgIdOid = relMsgIdOid;
	}

	/**
	 * @param creationDate The creationDate to set.
	 */
	public void setMsgDate(Date msgDate) {
		this.msgDate = msgDate;
	}

	/**
	 * @return Returns the rcvAccNo.
	 */
	public String getRcvAccNo() {
		return rcvAccNo;
	}

	/**
	 * @param rcvAccNo The rcvAccNo to set.
	 */
	public void setRcvAccNo(String rcvAccNo) {
		this.rcvAccNo = rcvAccNo;
	}

	/** default constructor */
	public DIBSDepoDevirListesi() {
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DIBSDepoDevirListesi))
			return false;
		DIBSDepoDevirListesi castOther = (DIBSDepoDevirListesi) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

}