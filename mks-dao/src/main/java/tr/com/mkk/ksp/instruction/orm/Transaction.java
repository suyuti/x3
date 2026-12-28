package tr.com.mkk.ksp.instruction.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "TRANSACTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class Transaction implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[TRANSACTIONS] tablosundaki [TRANSACTION_ID] kolonu zorunlu bir alandır.")
	@Column(name = "TRANSACTION_ID")
	private BigDecimal transactionId;

	/** persistent field */
	@NotNull(message = "[TRANSACTIONS] tablosundaki [TRANSACTION_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "TRANSACTION_DATE")
	@Convert(converter = DateStringConverter.class)
	private String transactionDate;

	/** nullable persistent field */
	@Column(name = "TRANSACTION_TIME")
	private String transactionTime;

	/** nullable persistent field */
	@Column(name = "PROCESS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String processDate;

	/** nullable persistent field */
	@Column(name = "VL_TIME")
	private String vlTime;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@NotNull(message = "[TRANSACTIONS] tablosundaki [INST_AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "INST_AMOUNT")
	private BigDecimal instAmount;

	/** nullable persistent field */
	@Column(name = "TRANSACTION_STAT")
	private String transactionStat;

	/** nullable persistent field */
	@Column(name = "TO_CSD_ACC_ID_OID")
	private String accountByToCsdAccOid;

	/** nullable persistent field */
	@Column(name = "FROM_CSD_ACC_ID_OID")
	private String accountByCdsAccIdOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/**
	 * @return Returns the addDefCodeOid.
	 */
	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	/**
	 * @return Returns the instAmount.
	 */
	public BigDecimal getInstAmount() {
		return instAmount;
	}

	/**
	 * @param instAmount The instAmount to set.
	 */
	public void setInstAmount(BigDecimal instAmount) {
		this.instAmount = instAmount;
	}

	/**
	 * @param addDefCodeOid The addDefCodeOid to set.
	 */
	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	/**
	 * @return Returns the instCodeOid.
	 */
	public String getInstCodeOid() {
		return instCodeOid;
	}

	/**
	 * @param instCodeOid The instCodeOid to set.
	 */
	public void setInstCodeOid(String instCodeOid) {
		this.instCodeOid = instCodeOid;
	}

	/**
	 * @return Returns the isinsMicOid.
	 */
	public String getIsinsMicOid() {
		return isinsMicOid;
	}

	/**
	 * @param isinsMicOid The isinsMicOid to set.
	 */
	public void setIsinsMicOid(String isinsMicOid) {
		this.isinsMicOid = isinsMicOid;
	}

	/**
	 * @return Returns the memberByFromMbrIdOid.
	 */
	public String getMemberByFromMbrIdOid() {
		return memberByFromMbrIdOid;
	}

	/**
	 * @param memberByFromMbrIdOid The memberByFromMbrIdOid to set.
	 */
	public void setMemberByFromMbrIdOid(String memberByFromMbrIdOid) {
		this.memberByFromMbrIdOid = memberByFromMbrIdOid;
	}

	/**
	 * @return Returns the memberByToMbrIdOid.
	 */
	public String getMemberByToMbrIdOid() {
		return memberByToMbrIdOid;
	}

	/**
	 * @param memberByToMbrIdOid The memberByToMbrIdOid to set.
	 */
	public void setMemberByToMbrIdOid(String memberByToMbrIdOid) {
		this.memberByToMbrIdOid = memberByToMbrIdOid;
	}

	/**
	 * @return Returns the msgIdOid.
	 */
	public String getMsgIdOid() {
		return msgIdOid;
	}

	/**
	 * @param msgIdOid The msgIdOid to set.
	 */
	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	/**
	 * @return Returns the msgSeqNo.
	 */
	public BigDecimal getMsgSeqNo() {
		return msgSeqNo;
	}

	/**
	 * @param msgSeqNo The msgSeqNo to set.
	 */
	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	/**
	 * @return Returns the subAccountByFromSubAccCodeOid.
	 */
	public String getSubAccountByFromSubAccCodeOid() {
		return subAccountByFromSubAccCodeOid;
	}

	/**
	 * @param subAccountByFromSubAccCodeOid The subAccountByFromSubAccCodeOid to set.
	 */
	public void setSubAccountByFromSubAccCodeOid(
	        String subAccountByFromSubAccCodeOid) {
		this.subAccountByFromSubAccCodeOid = subAccountByFromSubAccCodeOid;
	}

	/**
	 * @return Returns the subAccountByToSubAccCodeOid.
	 */
	public String getSubAccountByToSubAccCodeOid() {
		return subAccountByToSubAccCodeOid;
	}

	/**
	 * @param subAccountByToSubAccCodeOid The subAccountByToSubAccCodeOid to set.
	 */
	public void setSubAccountByToSubAccCodeOid(
	        String subAccountByToSubAccCodeOid) {
		this.subAccountByToSubAccCodeOid = subAccountByToSubAccCodeOid;
	}

	@NotNull(message = "[TRANSACTIONS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[TRANSACTIONS] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@Column(name = "FROM_MBR_ID_OID")
	private String memberByFromMbrIdOid;

	@Column(name = "TO_MBR_ID_OID")
	private String memberByToMbrIdOid;

	@NotNull(message = "[TRANSACTIONS] tablosundaki [FROM_SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "FROM_SUB_ACC_CODE_OID")
	private String subAccountByFromSubAccCodeOid;

	@NotNull(message = "[TRANSACTIONS] tablosundaki [TO_SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "TO_SUB_ACC_CODE_OID")
	private String subAccountByToSubAccCodeOid;

	@Column(name = "INST_CODE_OID")
	private String instCodeOid;

	@NotNull(message = "[TRANSACTIONS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinsMicOid;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "INST_OID")
	private Instruction instruction;

	/** full constructor */
	public Transaction(BigDecimal transactionId, String transactionDate, String transactionTime, String processDate, String vlTime, BigDecimal amount,
	        String transactionStat, String accountByToCsdAccOid, String accountByCdsAccIdOid, String recordStatus,
	        tr.com.mkk.ksp.instruction.orm.Instruction instruction) {
		this.transactionId = transactionId;
		this.transactionDate = transactionDate;
		this.transactionTime = transactionTime;
		this.processDate = processDate;
		this.vlTime = vlTime;
		this.amount = amount;
		this.transactionStat = transactionStat;
		this.accountByToCsdAccOid = accountByToCsdAccOid;
		this.accountByCdsAccIdOid = accountByCdsAccIdOid;
		this.recordStatus = recordStatus;
		this.instruction = instruction;
	}

	/** default constructor */
	public Transaction() {
	}

	/** minimal constructor */
	public Transaction(BigDecimal transactionId, String transactionDate, tr.com.mkk.ksp.instruction.orm.Instruction instruction) {
		this.transactionId = transactionId;
		this.transactionDate = transactionDate;
		this.instruction = instruction;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getTransactionId() {
		return this.transactionId;
	}

	public void setTransactionId(BigDecimal transactionId) {
		this.transactionId = transactionId;
	}

	public String getTransactionDate() {
		return this.transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getTransactionTime() {
		return this.transactionTime;
	}

	public void setTransactionTime(String transactionTime) {
		this.transactionTime = transactionTime;
	}

	public String getProcessDate() {
		return this.processDate;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public String getVlTime() {
		return this.vlTime;
	}

	public void setVlTime(String vlTime) {
		this.vlTime = vlTime;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getTransactionStat() {
		return this.transactionStat;
	}

	public void setTransactionStat(String transactionStat) {
		this.transactionStat = transactionStat;
	}

	public String getAccountByToCsdAccOid() {
		return this.accountByToCsdAccOid;
	}

	public void setAccountByToCsdAccOid(String accountByToCsdAccOid) {
		this.accountByToCsdAccOid = accountByToCsdAccOid;
	}

	public String getAccountByCdsAccIdOid() {
		return this.accountByCdsAccIdOid;
	}

	public void setAccountByCdsAccIdOid(String accountByCdsAccIdOid) {
		this.accountByCdsAccIdOid = accountByCdsAccIdOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.instruction.orm.Instruction getInstruction() {
		return this.instruction;
	}

	public void setInstruction(tr.com.mkk.ksp.instruction.orm.Instruction instruction) {
		this.instruction = instruction;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Transaction))
			return false;
		Transaction castOther = (Transaction) other;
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
