package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Clob;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MERNIS_QUERY_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class MernisInquiryLog implements Serializable {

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
	@NotNull(message = "[MERNIS_QUERY_LOGS] tablosundaki [MERNIS] kolonu zorunlu bir alandır.")
	@Column(name = "MERNIS")
	private BigDecimal mernis;

	/** nullable persistent field */
	@Column(name = "MBR_ID")
	private String mbrId;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "ENVIRONMENT")
	private String medium;

	/** nullable persistent field */
	@Column(name = "OP_DATE")
	private Date opDate;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "COMMISSION_PERIOD")
	private String commissionPeriod;

	@Column(name = "ERROR_REASON")
	private String errorReason;

	@Column(name = "ORDER_COUNT")
	private Integer orderCount;

	@Column(name = "QUERY_RESPONSE")
	private Clob queryResponse;

	@Column(name = "QUERY_TYPE")
	private String queryType;

	/** full constructor */
	public MernisInquiryLog(BigDecimal mernis, String mbrId, String msgIdOid, String opStat, String medium, Date opDate, String recordStatus,
	        String commissionPeriod) {
		this.mernis = mernis;
		this.mbrId = mbrId;
		this.msgIdOid = msgIdOid;
		this.opStat = opStat;
		this.medium = medium;
		this.opDate = opDate;
		this.recordStatus = recordStatus;
		this.commissionPeriod = commissionPeriod;
	}

	/** default constructor */
	public MernisInquiryLog() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getMernis() {
		return this.mernis;
	}

	public void setMernis(BigDecimal mernis) {
		this.mernis = mernis;
	}

	public String getMbrId() {
		return this.mbrId;
	}

	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMedium() {
		return this.medium;
	}

	public void setMedium(String medium) {
		this.medium = medium;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getErrorReason() {
		return errorReason;
	}

	public void setErrorReason(String errorReason) {
		this.errorReason = errorReason;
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
		if (!(other instanceof MernisInquiryLog))
			return false;
		MernisInquiryLog castOther = (MernisInquiryLog) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getCommissionPeriod() {
		return commissionPeriod;
	}

	public void setCommissionPeriod(String commissionPeriod) {
		this.commissionPeriod = commissionPeriod;
	}

	public Integer getOrderCount() {
		return orderCount;
	}

	public void setOrderCount(Integer orderCount) {
		this.orderCount = orderCount;
	}

	public Clob getQueryResponse() {
		return queryResponse;
	}

	public void setQueryResponse(Clob queryResponse) {
		this.queryResponse = queryResponse;
	}

	public String getQueryType() {
		return queryType;
	}

	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}

}
