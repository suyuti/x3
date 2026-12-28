package tr.com.mkk.ksp.instruction.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ELUS_ISIN_BALANCE_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class ElusIsinBalanceEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "CSD_ACC_ID_OID")
	private String accountOid;

	/** nullable persistent field */
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "SUB_ACC_OID")
	private String subAccOid;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "INST_AMOUNT")
	private BigDecimal instAmount;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "OP_DATE")
	private Date opDate;

	/** nullable persistent field */
	@Column(name = "BAL_DATE")
	private Date balDate;

	/** nullable persistent field */
	@Column(name = "INST_OID")
	private String instOid;

	/** nullable persistent field */
	@Column(name = "ELUS_LOG_OID")
	private String elusLogOid;

	/** nullable persistent field */
	@Column(name = "OP_TYPE")
	private String opType;

	/** nullable persistent field */
	@Column(name = "CANCEL_INST_OID")
	private String cancelInstOid;

	/** nullable persistent field */
	@Column(name = "REALIZE_INST_OID")
	private String realizeInstOid;
	
	/** nullable persistent field */
	@Column(name = "RELATED_ENTRY_OID")
	private String relatedEntryOid;
	
	/** nullable persistent field */
	@Column(name = "CREATION_DATE")
	private Date creationDate;

	/** default constructor */
	public ElusIsinBalanceEntry() {
	}

	public String getAccountOid() {
		return this.accountOid;
	}

	public void setAccountOid(String accountOid) {
		this.accountOid = accountOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getSubAccOid() {
		return this.subAccOid;
	}

	public void setSubAccOid(String subAccOid) {
		this.subAccOid = subAccOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getInstAmount() {
		return this.instAmount;
	}

	public void setInstAmount(BigDecimal instAmount) {
		this.instAmount = instAmount;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public Date getBalDate() {
		return balDate;
	}

	public void setBalDate(Date balDate) {
		this.balDate = balDate;
	}

	public String getInstOid() {
		return this.instOid;
	}

	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getElusLogOid() {
		return this.elusLogOid;
	}

	public void setElusLogOid(String elusLogOid) {
		this.elusLogOid = elusLogOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCancelInstOid() {
		return cancelInstOid;
	}

	public void setCancelInstOid(String cancelInstOid) {
		this.cancelInstOid = cancelInstOid;
	}

	public String getRealizeInstOid() {
		return realizeInstOid;
	}

	public void setRealizeInstOid(String realizeInstOid) {
		this.realizeInstOid = realizeInstOid;
	}

	public String getRelatedEntryOid() {
		return relatedEntryOid;
	}

	public void setRelatedEntryOid(String relatedEntryOid) {
		this.relatedEntryOid = relatedEntryOid;
	}
	
	public Date getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ElusIsinBalanceEntry))
			return false;
		ElusIsinBalanceEntry castOther = (ElusIsinBalanceEntry) other;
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