package tr.com.mkk.ksp.sdd.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "II_SEC_DEFAULTS")
@Where(clause = "RECORD_STATUS='A'")
public class IiSecDefault implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[II_SEC_DEFAULTS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@Column(name = "INST_DATE")
	@Convert(converter = DateStringConverter.class)
	private String instDate;

	/** nullable persistent field */
	@Column(name = "INST_ID_OID")
	private String instId;

	/** nullable persistent field */
	@NotNull(message = "[II_SEC_DEFAULTS] tablosundaki [SEC_DEFAULT_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_DEFAULT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String secDefaultDate;

	/** nullable persistent field */
	@Column(name = "SETTLEMENT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String settlementDate;

	/** nullable persistent field */
	@Column(name = "SEC_DEFAULT_STAT")
	private String secDefaultStat;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "FIRST_AMOUNT")
	private BigDecimal firstAmount;

	/** persistent field */
	@NotNull(message = "[II_SEC_DEFAULTS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String member;

	/** persistent field */
	@Column(name = "CDS_ACC_ID_OID")
	private String account;

	/** persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinsMic;

	/** nullable persistent field */
	@NotNull(message = "[II_SEC_DEFAULTS] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private long msgSeqNo;

	/** nullable persistent field */
	@NotNull(message = "[II_SEC_DEFAULTS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "SEC_DEFAULT_TYPE")
	private String secType;

	/** full constructor */
	public IiSecDefault(String addDefCodeOid, String instDate, String instId, String secDefaultDate, String settlementDate, String secDefaultStat,
	        BigDecimal amount, BigDecimal firstAmount, String member, String account, String isinsMic, long msgSeqNo, String msgIdOid,
	        String recordStatus) {
		this.addDefCodeOid = addDefCodeOid;
		this.instDate = instDate;
		this.instId = instId;
		this.secDefaultDate = secDefaultDate;
		this.settlementDate = settlementDate;
		this.secDefaultStat = secDefaultStat;
		this.amount = amount;
		this.firstAmount = firstAmount;
		this.member = member;
		this.account = account;
		this.isinsMic = isinsMic;
		this.msgSeqNo = msgSeqNo;
		this.msgIdOid = msgIdOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public IiSecDefault() {
	}

	/** minimal constructor */
	public IiSecDefault(String addDefCodeOid, String member, String account, String isinsMic) {
		this.addDefCodeOid = addDefCodeOid;
		this.member = member;
		this.account = account;
		this.isinsMic = isinsMic;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getInstDate() {
		return this.instDate;
	}

	public void setInstDate(String instDate) {
		this.instDate = instDate;
	}

	public String getInstId() {
		return this.instId;
	}

	public void setInstId(String instId) {
		this.instId = instId;
	}

	public String getSecDefaultDate() {
		return this.secDefaultDate;
	}

	public void setSecDefaultDate(String secDefaultDate) {
		this.secDefaultDate = secDefaultDate;
	}

	public String getSettlementDate() {
		return this.settlementDate;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getSecDefaultStat() {
		return this.secDefaultStat;
	}

	public void setSecDefaultStat(String secDefaultStat) {
		this.secDefaultStat = secDefaultStat;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getFirstAmount() {
		return this.firstAmount;
	}

	public void setFirstAmount(BigDecimal firstAmount) {
		this.firstAmount = firstAmount;
	}

	public String getMember() {
		return this.member;
	}

	public void setMember(String member) {
		this.member = member;
	}

	public String getAccount() {
		return this.account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getIsinsMic() {
		return this.isinsMic;
	}

	public void setIsinsMic(String isinsMic) {
		this.isinsMic = isinsMic;
	}

	public long getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(long msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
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

	public void setSecType(String secType) {
		this.secType = secType;
	}

	public String getSecType() {
		return this.secType;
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
		if (!(other instanceof IiSecDefault))
			return false;
		IiSecDefault castOther = (IiSecDefault) other;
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
