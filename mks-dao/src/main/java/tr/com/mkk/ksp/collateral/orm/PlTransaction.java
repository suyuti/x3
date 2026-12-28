package tr.com.mkk.ksp.collateral.orm;

import java.io.Serializable;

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
@Table(name = "PL_TRANSACTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class PlTransaction implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[PL_TRANSACTIONS] tablosundaki [PL_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "PL_TYPE")
	private String plType;

	/** nullable persistent field */
	@NotNull(message = "[PL_TRANSACTIONS] tablosundaki [ALT_ART_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "ALT_ART_FLAG")
	private String altArtFlag;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID ")
	private String msgIdOid;

	/** persistent field */
	@NotNull(message = "[PL_TRANSACTIONS] tablosundaki [PL_OWNER_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "PL_OWNER_MBR_ID_OID")
	private String plOwnerMbrIdOid;

	/** persistent field */
	@NotNull(message = "[PL_TRANSACTIONS] tablosundaki [PL_OWNER_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "PL_OWNER_ACC_ID_OID")
	private String plOwnerAccIdOid;

	/** nullable persistent field */
	@NotNull(message = "[PL_TRANSACTIONS] tablosundaki [PL_OWNER_SUBACC_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "PL_OWNER_SUBACC_NO_OID")
	private String plOwnerSubAccNoOid;

	/** nullable persistent field */
	@NotNull(message = "[PL_TRANSACTIONS] tablosundaki [SDR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[PL_TRANSACTIONS] tablosundaki [SDR_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_ACC_ID_OID")
	private String sdrAccIdOid;

	/** nullable persistent field */
	@NotNull(message = "[PL_TRANSACTIONS] tablosundaki [SDR_SUBACC_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_SUBACC_NO_OID")
	private String sdrSubAccNoOid;

	/** nullable persistent field */
	@NotNull(message = "[PL_TRANSACTIONS] tablosundaki [RCV_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[PL_TRANSACTIONS] tablosundaki [RCV_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_ACC_ID_OID")
	private String rcvAccIdOid;

	/** nullable persistent field */
	@NotNull(message = "[PL_TRANSACTIONS] tablosundaki [RCV_SUBACC_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_SUBACC_NO_OID")
	private String rcvSubAccNoOid;

	/** nullable persistent field */
	@Column(name = "PL_CONTRACT_NO")
	private String plContractNo;

	/** nullable persistent field */
	@Column(name = "PL_REASON")
	private String plReason;

	/** nullable persistent field */
	@Column(name = "RELATED_PL_CONTRACT_NO")
	private String relatedPlContractNo;

	/** nullable persistent field */
	@Column(name = "RELATED_PL_REASON")
	private String relatedPlReason;

	/** nullable persistent field */
	@Column(name = "PL_BALANCE_OID")
	private String plBalanceOid;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "REL_PL_TRANSACTION_OID")
	private String relPlTransactionOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public PlTransaction(String plType, String altArtFlag, String msgIdOid, String plOwnerMbrIdOid, String plOwnerAccIdOid, String plOwnerSubAccNoOid,
	        String sdrMbrIdOid, String sdrAccIdOid, String sdrSubAccNoOid, String rcvMbrIdOid, String rcvAccIdOid, String rcvSubAccNoOid,
	        String plContractNo, String plReason, String relatedPlContractNo, String relatedPlReason, String plBalanceOid, String opStat,
	        String relPlTransactionOid, String recordStatus) {
		this.plType = plType;
		this.altArtFlag = altArtFlag;
		this.msgIdOid = msgIdOid;
		this.plOwnerMbrIdOid = plOwnerMbrIdOid;
		this.plOwnerAccIdOid = plOwnerAccIdOid;
		this.plOwnerSubAccNoOid = plOwnerSubAccNoOid;
		this.sdrMbrIdOid = sdrMbrIdOid;
		this.sdrAccIdOid = sdrAccIdOid;
		this.sdrSubAccNoOid = sdrSubAccNoOid;
		this.rcvMbrIdOid = rcvMbrIdOid;
		this.rcvAccIdOid = rcvAccIdOid;
		this.rcvSubAccNoOid = rcvSubAccNoOid;
		this.plContractNo = plContractNo;
		this.plReason = plReason;
		this.relatedPlContractNo = relatedPlContractNo;
		this.relatedPlReason = relatedPlReason;
		this.plBalanceOid = plBalanceOid;
		this.opStat = opStat;
		this.relPlTransactionOid = relPlTransactionOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public PlTransaction() {
	}

	/** minimal constructor */
	public PlTransaction(String plOwnerMbrIdOid, String plOwnerAccIdOid) {
		this.plOwnerMbrIdOid = plOwnerMbrIdOid;
		this.plOwnerAccIdOid = plOwnerAccIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPlType() {
		return this.plType;
	}

	public void setPlType(String plType) {
		this.plType = plType;
	}

	public String getAltArtFlag() {
		return this.altArtFlag;
	}

	public void setAltArtFlag(String altArtFlag) {
		this.altArtFlag = altArtFlag;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getPlOwnerMbrIdOid() {
		return this.plOwnerMbrIdOid;
	}

	public void setPlOwnerMbrIdOid(String plOwnerMbrIdOid) {
		this.plOwnerMbrIdOid = plOwnerMbrIdOid;
	}

	public String getPlOwnerAccIdOid() {
		return this.plOwnerAccIdOid;
	}

	public void setPlOwnerAccIdOid(String plOwnerAccIdOid) {
		this.plOwnerAccIdOid = plOwnerAccIdOid;
	}

	public String getPlOwnerSubAccNoOid() {
		return this.plOwnerSubAccNoOid;
	}

	public void setPlOwnerSubAccNoOid(String plOwnerSubAccNoOid) {
		this.plOwnerSubAccNoOid = plOwnerSubAccNoOid;
	}

	public String getSdrMbrIdOid() {
		return this.sdrMbrIdOid;
	}

	public void setSdrMbrIdOid(String sdrMbrIdOid) {
		this.sdrMbrIdOid = sdrMbrIdOid;
	}

	public String getSdrAccIdOid() {
		return this.sdrAccIdOid;
	}

	public void setSdrAccIdOid(String sdrAccIdOid) {
		this.sdrAccIdOid = sdrAccIdOid;
	}

	public String getSdrSubAccNoOid() {
		return this.sdrSubAccNoOid;
	}

	public void setSdrSubAccNoOid(String sdrSubAccNoOid) {
		this.sdrSubAccNoOid = sdrSubAccNoOid;
	}

	public String getRcvMbrIdOid() {
		return this.rcvMbrIdOid;
	}

	public void setRcvMbrIdOid(String rcvMbrIdOid) {
		this.rcvMbrIdOid = rcvMbrIdOid;
	}

	public String getRcvAccIdOid() {
		return this.rcvAccIdOid;
	}

	public void setRcvAccIdOid(String rcvAccIdOid) {
		this.rcvAccIdOid = rcvAccIdOid;
	}

	public String getRcvSubAccNoOid() {
		return this.rcvSubAccNoOid;
	}

	public void setRcvSubAccNoOid(String rcvSubAccNoOid) {
		this.rcvSubAccNoOid = rcvSubAccNoOid;
	}

	public String getPlContractNo() {
		return this.plContractNo;
	}

	public void setPlContractNo(String plContractNo) {
		this.plContractNo = plContractNo;
	}

	public String getPlReason() {
		return this.plReason;
	}

	public void setPlReason(String plReason) {
		this.plReason = plReason;
	}

	public String getRelatedPlContractNo() {
		return this.relatedPlContractNo;
	}

	public void setRelatedPlContractNo(String relatedPlContractNo) {
		this.relatedPlContractNo = relatedPlContractNo;
	}

	public String getRelatedPlReason() {
		return this.relatedPlReason;
	}

	public void setRelatedPlReason(String relatedPlReason) {
		this.relatedPlReason = relatedPlReason;
	}

	public String getPlBalanceOid() {
		return this.plBalanceOid;
	}

	public void setPlBalanceOid(String plBalanceOid) {
		this.plBalanceOid = plBalanceOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRelPlTransactionOid() {
		return this.relPlTransactionOid;
	}

	public void setRelPlTransactionOid(String relPlTransactionOid) {
		this.relPlTransactionOid = relPlTransactionOid;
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
		if (!(other instanceof PlTransaction))
			return false;
		PlTransaction castOther = (PlTransaction) other;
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
