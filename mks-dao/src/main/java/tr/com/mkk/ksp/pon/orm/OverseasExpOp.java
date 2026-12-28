package tr.com.mkk.ksp.pon.orm;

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
@Table(name = "OVERSEAS_EXP_OPERATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class OverseasExpOp implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ORDER_NO")
	private String orderNo;

	@Column(name = "ISSUE_LIMIT_NO")
	private String issueLimitNo;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ISSUE_AMOUNT")
	private BigDecimal issueAmount;

	@Column(name = "ISSUE_DATE")
	private Date issueDate;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "CURR_DATE")
	private Date currDate;

	@Column(name = "REDEMPTION_DATE")
	private Date redemptionDate;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "REFERENCE")
	private String reference;

	@Column(name = "EXPLANATION")
	private String explanation;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "HA42_CHECK")
	private String check;

	@Column(name = "IP_REFNO ")
	private String refNo;

	@Column(name = "NOMINAL")
	private BigDecimal nominal;

	@Column(name = "ITFA_NOMINAL")
	private BigDecimal itfaNominal;

	/** full constructor */
	public OverseasExpOp(String orderNo, String issueLimitNo, String isin, BigDecimal issueAmount, Date issueDate, String opType, String explanation,
	        String msgIdOid, String recordStatus) {
		this.orderNo = orderNo;
		this.issueLimitNo = issueLimitNo;
		this.isinMicOid = isin;
		this.issueAmount = issueAmount;
		this.issueDate = issueDate;
		this.opType = opType;
		this.explanation = explanation;
		this.msgIdOid = msgIdOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public OverseasExpOp() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOrderNo() {
		return this.orderNo;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public String getIssueLimitNo() {
		return this.issueLimitNo;
	}

	public void setIssueLimitNo(String issueLimitNo) {
		this.issueLimitNo = issueLimitNo;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public BigDecimal getIssueAmount() {
		return this.issueAmount;
	}

	public void setIssueAmount(BigDecimal issueAmount) {
		this.issueAmount = issueAmount;
	}

	public BigDecimal getNominal() {
		return nominal;
	}

	public void setNominal(BigDecimal nominal) {
		this.nominal = nominal;
	}

	public BigDecimal getItfaNominal() {
		return itfaNominal;
	}

	public void setItfaNominal(BigDecimal itfaNominal) {
		this.itfaNominal = itfaNominal;
	}

	public Date getIssueDate() {
		return this.issueDate;
	}

	public void setIssueDate(Date issueDate) {

		this.issueDate = issueDate;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public Date getCurrDate() {
		return currDate;
	}

	public Date getRedemptionDate() {
		return redemptionDate;
	}

	public void setRedemptionDate(Date redemptionDate) {
		this.redemptionDate = redemptionDate;
	}

	public void setCurrDate(Date currDate) {
		this.currDate = currDate;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getExplanation() {
		return this.explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getCheck() {
		return check;
	}

	public void setCheck(String check) {
		this.check = check;
	}

	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof OverseasExpOp))
			return false;
		OverseasExpOp castOther = (OverseasExpOp) other;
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
