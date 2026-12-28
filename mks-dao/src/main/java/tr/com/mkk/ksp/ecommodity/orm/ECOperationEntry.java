package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_OPERATION_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class ECOperationEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@Column(name = "DEPOSIT_MERNIS_TAXNO")
	private String depositMernisTaxNo;

	@Column(name = "DEPOSIT_DATE")
	private Date depositDate;

	@Column(name = "CUSTODY_TYPE")
	private String custodyType;

	@NotNull(message = "[EC_OPERATION_ENTRIES] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "DELIVERED_COMM_AMOUNT")
	private BigDecimal deliveredAmount;

	@Column(name = "REFERENCE")
	private String reference;

	@NotNull(message = "[EC_OPERATION_ENTRIES] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@NotNull(message = "[EC_OPERATION_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[EC_OPERATION_ENTRIES] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@NotNull(message = "[EC_OPERATION_ENTRIES] tablosundaki [OP_START_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "OP_START_MBR_ID_OID")
	private String opStartMbrIdOid;

	@Column(name = "INST_ID")
	private String instId;

	@Column(name = "INST_DATE")
	private Date instDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_MIC_OID")
	private IsinsMic isinMic;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REASON_OID")
	private ECOperationReason reason;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BRANCH_OID")
	private ECBranch ecBranch;

	@OneToMany(mappedBy = "ecOperationEntry", fetch = FetchType.LAZY)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<ECOperationStateLog> ecOperationStateLog;

	@OneToMany(mappedBy = "ecOperationEntry", fetch = FetchType.LAZY)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<ECAnalysisResult> ecAnalysisResult;

	/** default constructor */
	public ECOperationEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getDepositMernisTaxNo() {
		return this.depositMernisTaxNo;
	}

	public void setDepositMernisTaxNo(String depositMernisTaxNo) {
		this.depositMernisTaxNo = depositMernisTaxNo;
	}

	public Date getDepositDate() {
		return this.depositDate;
	}

	public void setDepositDate(Date depositDate) {
		this.depositDate = depositDate;
	}

	public String getCustodyType() {
		return this.custodyType;
	}

	public void setCustodyType(String custodyType) {
		this.custodyType = custodyType;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getDeliveredAmount() {
		return this.deliveredAmount;
	}

	public void setDeliveredAmount(BigDecimal deliveredAmount) {
		this.deliveredAmount = deliveredAmount;
	}

	public String getReference() {
		return this.reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getOpStartMbrIdOid() {
		return this.opStartMbrIdOid;
	}

	public void setOpStartMbrIdOid(String opStartMbrIdOid) {
		this.opStartMbrIdOid = opStartMbrIdOid;
	}

	public String getInstId() {
		return this.instId;
	}

	public void setInstId(String instId) {
		this.instId = instId;
	}

	public Date getInstDate() {
		return this.instDate;
	}

	public void setInstDate(Date instDate) {
		this.instDate = instDate;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public IsinsMic getIsinMic() {
		return this.isinMic;
	}

	public void setIsinMic(IsinsMic isinMic) {
		this.isinMic = isinMic;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECOperationReason getReason() {
		return this.reason;
	}

	public void setReason(tr.com.mkk.ksp.ecommodity.orm.ECOperationReason reason) {
		this.reason = reason;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECBranch getEcBranch() {
		return this.ecBranch;
	}

	public void setEcBranch(tr.com.mkk.ksp.ecommodity.orm.ECBranch ecBranch) {
		this.ecBranch = ecBranch;
	}

	public Set<ECOperationStateLog> getEcOperationStateLog() {
		return this.ecOperationStateLog;
	}

	public void setEcOperationStateLog(Set<ECOperationStateLog> ecOperationStateLog) {
		this.ecOperationStateLog = ecOperationStateLog;
	}

	public Set<ECAnalysisResult> getEcAnalysisResult() {
		return this.ecAnalysisResult;
	}

	public void setEcAnalysisResult(Set<ECAnalysisResult> ecAnalysisResult) {
		this.ecAnalysisResult = ecAnalysisResult;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECOperationEntry))
			return false;
		ECOperationEntry castOther = (ECOperationEntry) other;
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
