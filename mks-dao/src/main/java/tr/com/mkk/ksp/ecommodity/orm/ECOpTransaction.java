package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_OP_TRANSACTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class ECOpTransaction implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_OP_TRANSACTIONS] tablosundaki [EC_BRANCH_CAPACITY_OID] kolonu zorunlu bir alandır.")
	@Column(name = "EC_BRANCH_CAPACITY_OID")
	private String branchCapacityOid;

	@NotNull(message = "[EC_OP_TRANSACTIONS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[EC_OP_TRANSACTIONS] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@NotNull(message = "[EC_OP_TRANSACTIONS] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@NotNull(message = "[EC_OP_TRANSACTIONS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[EC_OP_TRANSACTIONS] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EC_OP_ENTRY_OID")
	private ECOperationEntry ecOperationEntry;

	/** full constructor */
	public ECOpTransaction(String branchCapacityOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, String opType, String opStat,
	        Date opDate, String recordStatus, tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry ecOperationEntry) {
		this.branchCapacityOid = branchCapacityOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.amount = amount;
		this.opType = opType;
		this.opStat = opStat;
		this.opDate = opDate;
		this.recordStatus = recordStatus;
		this.ecOperationEntry = ecOperationEntry;
	}

	/** default constructor */
	public ECOpTransaction() {
	}

	/** minimal constructor */
	public ECOpTransaction(String branchCapacityOid, String isinMicOid, String opType, String opStat, Date opDate,
	        tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry ecOperationEntry) {
		this.branchCapacityOid = branchCapacityOid;
		this.isinMicOid = isinMicOid;
		this.opType = opType;
		this.opStat = opStat;
		this.opDate = opDate;
		this.ecOperationEntry = ecOperationEntry;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBranchCapacityOid() {
		return this.branchCapacityOid;
	}

	public void setBranchCapacityOid(String branchCapacityOid) {
		this.branchCapacityOid = branchCapacityOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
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

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry getEcOperationEntry() {
		return this.ecOperationEntry;
	}

	public void setEcOperationEntry(tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry ecOperationEntry) {
		this.ecOperationEntry = ecOperationEntry;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECOpTransaction))
			return false;
		ECOpTransaction castOther = (ECOpTransaction) other;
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
