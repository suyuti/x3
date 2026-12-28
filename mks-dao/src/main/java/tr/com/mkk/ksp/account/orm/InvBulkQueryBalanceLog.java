package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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

import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INV_BULK_QUERY_BALANCE_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class InvBulkQueryBalanceLog implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccCodeOid;

	/** nullable persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@NotNull(message = "[INV_BULK_QUERY_BALANCE_LOGS] tablosundaki [BALANCE] kolonu zorunlu bir alandır.")
	@Column(name = "BALANCE")
	private BigDecimal balance;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CSD_ACC_ID_OID")
	private Account account;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "INV_BULK_QUERY_LOG_OID")
	private InvBulkQueryLog invBulkQueryLog;

	/** nullable persistent field */
	@ManyToOne()
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PL_RCV_MBR_ID_OID")
	private Member plRcvMember;

	/** nullable persistent field */
	@ManyToOne()
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PL_RCV_ACC_ID_OID")
	private Account plRcvAccount;

	/** full constructor */
	public InvBulkQueryBalanceLog(String recordStatus, String subAccCodeOid, String isinMicOid, String addDefCodeOid, BigDecimal balance,
	        tr.com.mkk.ksp.account.orm.Account account, tr.com.mkk.ksp.account.orm.InvBulkQueryLog invBulkQueryLog,
	        tr.com.mkk.ksp.member.orm.Member plRcvMember, tr.com.mkk.ksp.account.orm.Account plRcvAccount) {
		this.recordStatus = recordStatus;
		this.subAccCodeOid = subAccCodeOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.balance = balance;
		this.account = account;
		this.invBulkQueryLog = invBulkQueryLog;
		this.plRcvMember = plRcvMember;
		this.plRcvAccount = plRcvAccount;
	}

	/** default constructor */
	public InvBulkQueryBalanceLog() {
	}

	/** minimal constructor */
	public InvBulkQueryBalanceLog(tr.com.mkk.ksp.account.orm.Account account,
	        tr.com.mkk.ksp.account.orm.InvBulkQueryLog invBulkQueryLog) {
		this.account = account;
		this.invBulkQueryLog = invBulkQueryLog;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSubAccCodeOid() {
		return this.subAccCodeOid;
	}

	public void setSubAccCodeOid(String subAccCodeOid) {
		this.subAccCodeOid = subAccCodeOid;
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

	public BigDecimal getBalance() {
		return this.balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public tr.com.mkk.ksp.account.orm.Account getAccount() {
		return this.account;
	}

	public void setAccount(tr.com.mkk.ksp.account.orm.Account account) {
		this.account = account;
	}

	public tr.com.mkk.ksp.account.orm.InvBulkQueryLog getInvBulkQueryLog() {
		return this.invBulkQueryLog;
	}

	public void setInvBulkQueryLog(tr.com.mkk.ksp.account.orm.InvBulkQueryLog invBulkQueryLog) {
		this.invBulkQueryLog = invBulkQueryLog;
	}

	public tr.com.mkk.ksp.member.orm.Member getPlRcvMember() {
		return this.plRcvMember;
	}

	public void setPlRcvMember(tr.com.mkk.ksp.member.orm.Member plRcvMember) {
		this.plRcvMember = plRcvMember;
	}

	public tr.com.mkk.ksp.account.orm.Account getPlRcvAccount() {
		return this.plRcvAccount;
	}

	public void setPlRcvAccount(tr.com.mkk.ksp.account.orm.Account plRcvAccount) {
		this.plRcvAccount = plRcvAccount;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvBulkQueryBalanceLog))
			return false;
		InvBulkQueryBalanceLog castOther = (InvBulkQueryBalanceLog) other;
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
