package tr.com.mkk.ksp.securities.orm;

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
@Table(name = "FON_DESC_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class FonDescEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "RDMP_PAY_DATE")
	private Date rdmpPayDate;

	@Column(name = "RDMP_PAY_RATE")
	private BigDecimal rdmpPayRate;

	@Column(name = "RDMP_RATE")
	private BigDecimal rdmpRate;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_OID")
	private Isin isin;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "FON_DESC_OID")
	private FonDesc fonDesc;

	/** full constructor */
	public FonDescEntry(Date rdmpPayDate, BigDecimal rdmpPayRate, BigDecimal rdmpRate, String opType, String opStat, String entryMsgIdOid,
	        String approveMsgIdOid, String cancelMsgIdOid, String recordStatus, tr.com.mkk.ksp.securities.orm.Isin isin,
	        tr.com.mkk.ksp.securities.orm.FonDesc fonDesc) {
		this.rdmpPayDate = rdmpPayDate;
		this.rdmpPayRate = rdmpPayRate;
		this.rdmpRate = rdmpRate;
		this.opType = opType;
		this.opStat = opStat;
		this.entryMsgIdOid = entryMsgIdOid;
		this.approveMsgIdOid = approveMsgIdOid;
		this.cancelMsgIdOid = cancelMsgIdOid;
		this.recordStatus = recordStatus;
		this.isin = isin;
		this.fonDesc = fonDesc;
	}

	/** default constructor */
	public FonDescEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getRdmpPayDate() {
		return this.rdmpPayDate;
	}

	public void setRdmpPayDate(Date rdmpPayDate) {
		this.rdmpPayDate = rdmpPayDate;
	}

	public BigDecimal getRdmpPayRate() {
		return this.rdmpPayRate;
	}

	public void setRdmpPayRate(BigDecimal rdmpPayRate) {
		this.rdmpPayRate = rdmpPayRate;
	}

	public BigDecimal getRdmpRate() {
		return this.rdmpRate;
	}

	public void setRdmpRate(BigDecimal rdmpRate) {
		this.rdmpRate = rdmpRate;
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

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getApproveMsgIdOid() {
		return this.approveMsgIdOid;
	}

	public void setApproveMsgIdOid(String approveMsgIdOid) {
		this.approveMsgIdOid = approveMsgIdOid;
	}

	public String getCancelMsgIdOid() {
		return this.cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.securities.orm.Isin getIsin() {
		return this.isin;
	}

	public void setIsin(tr.com.mkk.ksp.securities.orm.Isin isin) {
		this.isin = isin;
	}

	public tr.com.mkk.ksp.securities.orm.FonDesc getFonDesc() {
		return this.fonDesc;
	}

	public void setFonDesc(tr.com.mkk.ksp.securities.orm.FonDesc fonDesc) {
		this.fonDesc = fonDesc;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof FonDescEntry))
			return false;
		FonDescEntry castOther = (FonDescEntry) other;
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
