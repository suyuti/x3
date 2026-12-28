package tr.com.mkk.ksp.unknownshare.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EXCH_BAN_INV_TRADE_TRANSFORMS")
@Where(clause = "RECORD_STATUS='A'")
public class InvTradeTransform implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EXCH_BAN_INV_TRADE_TRANSFORMS] tablosundaki [TOTAL_TRANS_AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "TOTAL_TRANS_AMOUNT")
	private BigDecimal totalTransAmount;

	@NotNull(message = "[EXCH_BAN_INV_TRADE_TRANSFORMS] tablosundaki [SETTLEMENT_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "SETTLEMENT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String settlementDate;

	@Column(name = "OP_STAT")
	private String opStat;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member member;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CSD_ACC_ID_OID")
	private Account account;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_MIC_OID")
	private IsinsMic isinMic;
	
	@Column(name = "ENTRY_MSG_OID")
	private String entryMsgOid;

	@Column(name = "ACCEPT_CANCEL_MSG_OID")
	private String acceptCancelMsgOid;
	
	@Column(name = "APPROVE_CANCEL_MSG_OID")
	private String approveCancelMsgOid;
	
	@Column(name = "FIRST_APPROVE_REFUSE_MSG_OID")
	private String firstApproveRefuseMsgOid;
	
	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getTotalTransAmount() {
		return totalTransAmount;
	}

	public void setTotalTransAmount(BigDecimal totalTransAmount) {
		this.totalTransAmount = totalTransAmount;
	}

	public String getSettlementDate() {
		return settlementDate;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Member getMember() {
		return member;
	}

	public void setMember(Member member) {
		this.member = member;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public IsinsMic getIsinMic() {
		return isinMic;
	}

	public void setIsinMic(IsinsMic isinMic) {
		this.isinMic = isinMic;
	}
	
	public String getEntryMsgOid() {
		return entryMsgOid;
	}

	public void setEntryMsgOid(String entryMsgOid) {
		this.entryMsgOid = entryMsgOid;
	}

	public String getAcceptCancelMsgOid() {
		return acceptCancelMsgOid;
	}

	public void setAcceptCancelMsgOid(String acceptCancelMsgOid) {
		this.acceptCancelMsgOid = acceptCancelMsgOid;
	}

	public String getApproveCancelMsgOid() {
		return approveCancelMsgOid;
	}

	public void setApproveCancelMsgOid(String approveCancelMsgOid) {
		this.approveCancelMsgOid = approveCancelMsgOid;
	}

	public String getFirstApproveRefuseMsgOid() {
		return firstApproveRefuseMsgOid;
	}

	public void setFirstApproveRefuseMsgOid(String firstApproveRefuseMsgOid) {
		this.firstApproveRefuseMsgOid = firstApproveRefuseMsgOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvTradeTransform))
			return false;
		InvTradeTransform castOther = (InvTradeTransform) other;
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