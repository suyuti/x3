package tr.com.mkk.ksp.fop.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "FOP_MATCHED_ORDERS")
@Where(clause = "RECORD_STATUS='A'")
public class FopMatchedOrder implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MATCH_DATE")
	private Date matchedDate;

	@Column(name = "FOP_ORDER_OID")
	private String fopOrderOid;

	@Column(name = "MATCHED_FOP_ORDER_OID")
	private String fopMatchedOrderOid;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "REASON_CODE")
	private String reasonCode;

	@Column(name = "UPDATE_DATE")
	private Date updateDate;

	@Column(name = "MATCHED_NOTIF")
	private String matchedNotif;

	@Column(name = "SETTLED_NOTIF")
	private String settledNotif;

	@Column(name = "INST_OID")
	private String instructionOid;

	@Column(name = "SEC_TRANS_ENTRY_OID")
	private String secTransOid;

	@Column(name = "DVP_CONTRACT_OID")
	private String dvpContractOid;

	@Column(name = "DVP_NOTIF")
	private BigDecimal dvpNotif;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public FopMatchedOrder(Date matchedDate, String fopOrderOid, String fopMatchedOrderOid, String opType, String reasonCode, Date updateDate,
	        String matchedNotif, String settledNotif, String instructionOid, String secTransOid, String dvpContractOid, BigDecimal dvpNotif,
	        String recordStatus) {
		this.matchedDate = matchedDate;
		this.fopOrderOid = fopOrderOid;
		this.fopMatchedOrderOid = fopMatchedOrderOid;
		this.opType = opType;
		this.reasonCode = reasonCode;
		this.updateDate = updateDate;
		this.matchedNotif = matchedNotif;
		this.settledNotif = settledNotif;
		this.instructionOid = instructionOid;
		this.secTransOid = secTransOid;
		this.dvpContractOid = dvpContractOid;
		this.dvpNotif = dvpNotif;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public FopMatchedOrder() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getMatchedDate() {
		return this.matchedDate;
	}

	public void setMatchedDate(Date matchedDate) {
		this.matchedDate = matchedDate;
	}

	public String getFopOrderOid() {
		return this.fopOrderOid;
	}

	public void setFopOrderOid(String fopOrderOid) {
		this.fopOrderOid = fopOrderOid;
	}

	public String getFopMatchedOrderOid() {
		return this.fopMatchedOrderOid;
	}

	public void setFopMatchedOrderOid(String fopMatchedOrderOid) {
		this.fopMatchedOrderOid = fopMatchedOrderOid;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getReasonCode() {
		return this.reasonCode;
	}

	public void setReasonCode(String reasonCode) {
		this.reasonCode = reasonCode;
	}

	public Date getUpdateDate() {
		return this.updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String getMatchedNotif() {
		return this.matchedNotif;
	}

	public void setMatchedNotif(String matchedNotif) {
		this.matchedNotif = matchedNotif;
	}

	public String getSettledNotif() {
		return this.settledNotif;
	}

	public void setSettledNotif(String settledNotif) {
		this.settledNotif = settledNotif;
	}

	public String getInstructionOid() {
		return this.instructionOid;
	}

	public void setInstructionOid(String instructionOid) {
		this.instructionOid = instructionOid;
	}

	public String getSecTransOid() {
		return this.secTransOid;
	}

	public void setSecTransOid(String secTransOid) {
		this.secTransOid = secTransOid;
	}

	public String getDvpContractOid() {
		return this.dvpContractOid;
	}

	public void setDvpContractOid(String dvpContractOid) {
		this.dvpContractOid = dvpContractOid;
	}

	public BigDecimal getDvpNotif() {
		return this.dvpNotif;
	}

	public void setDvpNotif(BigDecimal dvpNotif) {
		this.dvpNotif = dvpNotif;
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
		if (!(other instanceof FopMatchedOrder))
			return false;
		FopMatchedOrder castOther = (FopMatchedOrder) other;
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
