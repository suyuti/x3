package tr.com.mkk.ksp.account.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DORMANT_ACCOUNTS")
@Where(clause = "RECORD_STATUS='A'")
public class DormantAccount implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** persistent field */
	@NotNull(message = "[DORMANT_ACCOUNTS] tablosundaki [SENDER] kolonu zorunlu bir alandır.")
	@Column(name = "SENDER")
	private String sender;

	/** persistent field */
	@NotNull(message = "[DORMANT_ACCOUNTS] tablosundaki [FILE_NO] kolonu zorunlu bir alandır.")
	@Column(name = "FILE_NO")
	private String fileNo;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** persistent field */
	@NotNull(message = "[DORMANT_ACCOUNTS] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	/** persistent field */
	@NotNull(message = "[DORMANT_ACCOUNTS] tablosundaki [ACC_BANNED_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_BANNED_STAT")
	private String accBannedStat;

	/** persistent field */
	@NotNull(message = "[DORMANT_ACCOUNTS] tablosundaki [CONTROL_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "CONTROL_FLAG")
	private Integer controlFlag;

	/** nullable persistent field */
	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	/** nullable persistent field */
	@NotNull(message = "[DORMANT_ACCOUNTS] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	/** nullable persistent field */
	@NotNull(message = "[DORMANT_ACCOUNTS] tablosundaki [OP_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TIME")
	private String opTime;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CSD_ACC_ID_OID")
	private Account account;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REGISTRY_NO_OID")
	private Investor investor;

	/** full constructor */
	public DormantAccount(String msgIdOid, String sender, String fileNo, BigDecimal amount, String opType, String accBannedStat, Integer controlFlag,
	        String cancelMsgIdOid, Date opDate, String opTime, String recordStatus, tr.com.mkk.ksp.account.orm.Account account,
	        tr.com.mkk.ksp.account.orm.Investor investor) {
		this.msgIdOid = msgIdOid;
		this.sender = sender;
		this.fileNo = fileNo;
		this.amount = amount;
		this.opType = opType;
		this.accBannedStat = accBannedStat;
		this.controlFlag = controlFlag;
		this.cancelMsgIdOid = cancelMsgIdOid;
		this.opDate = opDate;
		this.opTime = opTime;
		this.recordStatus = recordStatus;
		this.account = account;
		this.investor = investor;
	}

	/** default constructor */
	public DormantAccount() {
	}

	/** minimal constructor */
	public DormantAccount(String sender, String fileNo, String opType, String accBannedStat, Integer controlFlag,
	        tr.com.mkk.ksp.account.orm.Account account, tr.com.mkk.ksp.account.orm.Investor investor) {
		this.sender = sender;
		this.fileNo = fileNo;
		this.opType = opType;
		this.accBannedStat = accBannedStat;
		this.controlFlag = controlFlag;
		this.account = account;
		this.investor = investor;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getSender() {
		return this.sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public String getFileNo() {
		return this.fileNo;
	}

	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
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

	public String getAccBannedStat() {
		return this.accBannedStat;
	}

	public void setAccBannedStat(String accBannedStat) {
		this.accBannedStat = accBannedStat;
	}

	public Integer getControlFlag() {
		return this.controlFlag;
	}

	public void setControlFlag(Integer controlFlag) {
		this.controlFlag = controlFlag;
	}

	public String getCancelMsgIdOid() {
		return this.cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getOpTime() {
		return this.opTime;
	}

	public void setOpTime(String opTime) {
		this.opTime = opTime;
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
		if (!(other instanceof DormantAccount))
			return false;
		DormantAccount castOther = (DormantAccount) other;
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
