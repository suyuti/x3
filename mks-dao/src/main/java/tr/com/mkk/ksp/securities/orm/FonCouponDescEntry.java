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
@Table(name = "FON_COUPON_DESC_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class FonCouponDescEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INTR_PAY_DATE")
	private Date intrPayDate;

	@Column(name = "INTR_RATE")
	private BigDecimal intrRate;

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
	@JoinColumn(name = "FON_CPN_D_OID")
	private FonCouponDesc fonCouponDesc;

	/** full constructor */
	public FonCouponDescEntry(Date intrPayDate, BigDecimal intrRate, BigDecimal rdmpRate, String opType, String opStat, String entryMsgIdOid,
	        String approveMsgIdOid, String cancelMsgIdOid, String recordStatus, tr.com.mkk.ksp.securities.orm.Isin isin,
	        tr.com.mkk.ksp.securities.orm.FonCouponDesc fonCouponDesc) {
		this.intrPayDate = intrPayDate;
		this.intrRate = intrRate;
		this.rdmpRate = rdmpRate;
		this.opType = opType;
		this.opStat = opStat;
		this.entryMsgIdOid = entryMsgIdOid;
		this.approveMsgIdOid = approveMsgIdOid;
		this.cancelMsgIdOid = cancelMsgIdOid;
		this.recordStatus = recordStatus;
		this.isin = isin;
		this.fonCouponDesc = fonCouponDesc;
	}

	/** default constructor */
	public FonCouponDescEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getIntrPayDate() {
		return this.intrPayDate;
	}

	public void setIntrPayDate(Date intrPayDate) {
		this.intrPayDate = intrPayDate;
	}

	public BigDecimal getIntrRate() {
		return this.intrRate;
	}

	public void setIntrRate(BigDecimal intrRate) {
		this.intrRate = intrRate;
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

	public tr.com.mkk.ksp.securities.orm.FonCouponDesc getFonCouponDesc() {
		return this.fonCouponDesc;
	}

	public void setFonCouponDesc(tr.com.mkk.ksp.securities.orm.FonCouponDesc fonCouponDesc) {
		this.fonCouponDesc = fonCouponDesc;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof FonCouponDescEntry))
			return false;
		FonCouponDescEntry castOther = (FonCouponDescEntry) other;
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
