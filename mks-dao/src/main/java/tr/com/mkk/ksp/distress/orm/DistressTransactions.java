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
@Table(name = "DIST_TRANSACTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class DistressTransactions implements Serializable {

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
	@NotNull(message = "[DIST_TRANSACTIONS] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	/** nullable persistent field */
	@NotNull(message = "[DIST_TRANSACTIONS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_TRANSACTIONS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@NotNull(message = "[DIST_TRANSACTIONS] tablosundaki [EXEC_AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "EXEC_AMOUNT")
	private BigDecimal execAmount;

	/** nullable persistent field */
	@NotNull(message = "[DIST_TRANSACTIONS] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "TRL_AMOUNT")
	private BigDecimal trlAmount;

	/** nullable persistent field */
	@Column(name = "RELATED_REF_OID")
	private String relatedRefOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_TRANSACTIONS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String secAddDefOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_TRANSACTIONS] tablosundaki [DIST_LIST_OID] kolonu zorunlu bir alandır.")
	@Column(name = "DIST_LIST_OID")
	private String distListOid;

	/** nullable persistent field */
	@Column(name = "TRANS_REASON")
	private String transReason;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "EXCH_PRICE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String exchPriceDate;

	/** nullable persistent field */
	@Column(name = "INST_OID")
	private String instOid;

	/** nullable persistent field */
	@Column(name = "TRANSACTION_DATE")
	private Date transDate;

	@Column(name = "IS_SEC_TRANS")
	private String isSecTrans;

	/** full constructor */
	public DistressTransactions(String opType, String isinMicOid, String transReason, String opStat, BigDecimal execAmount, BigDecimal amount,
	        String relatedRefOid, String secAddDefOid, String distListOid, Date transDate, String recordStatus, String instOid) {
		this.opType = opType;
		this.isinMicOid = isinMicOid;
		this.opStat = opStat;
		this.execAmount = execAmount;
		this.amount = amount;
		this.relatedRefOid = relatedRefOid;
		this.secAddDefOid = secAddDefOid;
		this.distListOid = distListOid;
		this.transDate = transDate;
		this.recordStatus = recordStatus;
		this.transReason = transReason;
		this.instOid = instOid;
	}

	/** default constructor */
	public DistressTransactions() {
	}

	/**
	 * @return Returns the instOid.
	 */
	public String getInstOid() {
		return instOid;
	}

	/**
	 * @param instOid The instOid to set.
	 */
	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public BigDecimal getExecAmount() {
		return this.execAmount;
	}

	public void setExecAmount(BigDecimal execAmount) {
		this.execAmount = execAmount;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getTrlAmount() {
		return trlAmount;
	}

	public void setTrlAmount(BigDecimal trlAmount) {
		this.trlAmount = trlAmount;
	}

	public String getExchPriceDate() {
		return exchPriceDate;
	}

	public void setExchPriceDate(String exchPriceDate) {
		this.exchPriceDate = exchPriceDate;
	}

	public String getRelatedRefOid() {
		return this.relatedRefOid;
	}

	public void setRelatedRefOid(String relatedRefOid) {
		this.relatedRefOid = relatedRefOid;
	}

	public String getSecAddDefOid() {
		return this.secAddDefOid;
	}

	public void setSecAddDefOid(String secAddDefOid) {
		this.secAddDefOid = secAddDefOid;
	}

	public String getDistListOid() {
		return this.distListOid;
	}

	public void setDistListOid(String distListOid) {
		this.distListOid = distListOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getIsSecTrans() {
		return this.isSecTrans;
	}

	public void setIsSecTrans(String isSecTrans) {
		this.isSecTrans = isSecTrans;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DistressTransactions))
			return false;
		DistressTransactions castOther = (DistressTransactions) other;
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
	 * @return
	 */
	public String getTransReason() {
		return transReason;
	}

	/**
	 * @param string
	 */
	public void setTransReason(String string) {
		transReason = string;
	}

	/**
	 * @return Returns the transDate.
	 */
	public Date getTransDate() {
		return transDate;
	}

	/**
	 * @param transDate The transDate to set.
	 */
	public void setTransDate(Date transDate) {
		this.transDate = transDate;
	}
}
