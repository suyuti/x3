package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.CascadeType;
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

import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ACCOUNT_IDENTITIES")
@Where(clause = "RECORD_STATUS='A'")
public class AccountIdentity implements Serializable {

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
	@Column(name = "PARTNER_PCT")
	private BigDecimal partnerPct;

	/** nullable persistent field */
	@Column(name = "MATCH_DATE")
	private Date matchDate;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CSD_ACC_ID_OID")
	private Account account;

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member member;

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REGISTRY_NO_OID")
	private Investor investor;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** default constructor */
	public AccountIdentity() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getPartnerPct() {
		return this.partnerPct;
	}

	public void setPartnerPct(BigDecimal partnerPct) {
		this.partnerPct = partnerPct;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.account.orm.Account getAccount() {
		return this.account;
	}

	public void setAccount(tr.com.mkk.ksp.account.orm.Account account) {
		this.account = account;
	}

	public tr.com.mkk.ksp.account.orm.Investor getInvestor() {
		return this.investor;
	}

	public void setInvestor(tr.com.mkk.ksp.account.orm.Investor investor) {
		this.investor = investor;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof AccountIdentity))
			return false;
		AccountIdentity castOther = (AccountIdentity) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public Date getMatchDate() {
		return matchDate;
	}

	public void setMatchDate(Date matchDate) {
		this.matchDate = matchDate;
	}

	public tr.com.mkk.ksp.member.orm.Member getMember() {
		return member;
	}

	public void setMember(tr.com.mkk.ksp.member.orm.Member member) {
		this.member = member;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}
}
