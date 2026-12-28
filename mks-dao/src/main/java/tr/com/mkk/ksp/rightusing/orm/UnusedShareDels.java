package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "UNUSED_SHARE_DELS")
@Where(clause = "RECORD_STATUS='A'")
public class UnusedShareDels implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "UNUSED_DEL_REFNO")
	private String refNo;

	@Column(name = "CURR_AMOUNT")
	private BigDecimal currAmount;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "LMT_INCREASE_CANC_FLAG")
	private Boolean limitIncreaseCancelFlag;
	
	@Column(name = "SUB_LIMIT_SPAN_REF_NO")
	private String subLimitSpanRefNo;

	/** full constructor */
	public UnusedShareDels(String mbrIdOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, String opStat, String refNo,
	        String recordStatus) {
		this.mbrIdOid = mbrIdOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.amount = amount;
		this.opStat = opStat;
		this.refNo = refNo;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public UnusedShareDels() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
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

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRefNo() {
		return this.refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public BigDecimal getCurrAmount() {
		return currAmount;
	}

	public void setCurrAmount(BigDecimal currAmount) {
		this.currAmount = currAmount;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Boolean getLimitIncreaseCancelFlag() {
		return limitIncreaseCancelFlag == null ? Boolean.FALSE : limitIncreaseCancelFlag;
	}

	public void setLimitIncreaseCancelFlag(Boolean limitIncreaseCancelFlag) {
		this.limitIncreaseCancelFlag = limitIncreaseCancelFlag;
	}
	
	/**
	 * @return the lmtIssueSubLimitSpanRefNo
	 */
	public String getSubLimitSpanRefNo() {
		return subLimitSpanRefNo;
	}

	/**
	 * @param lmtIssueSubLimitSpanRefNo the lmtIssueSubLimitSpanRefNo to set
	 */
	public void setSubLimitSpanRefNo(String subLimitSpanRefNo) {
		this.subLimitSpanRefNo = subLimitSpanRefNo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof UnusedShareDels))
			return false;
		UnusedShareDels castOther = (UnusedShareDels) other;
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
