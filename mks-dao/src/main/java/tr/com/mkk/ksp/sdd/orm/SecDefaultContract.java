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
@Table(name = "SEC_DEFAULT_CONTRACTS")
@Where(clause = "RECORD_STATUS='A'")
public class SecDefaultContract implements Serializable {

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
	@Column(name = "INST_DATE")
	@Convert(converter = DateStringConverter.class)
	private String instDate;

	/** persistent field */
	@Column(name = "SETTLEMENT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String settlementDate;

	/** nullable persistent field */
	@Column(name = "INST_OID")
	private String instOid;

	/** nullable persistent field */
	@Column(name = "CONTRACT_NO")
	private String contractNo;

	/** nullable persistent field */
	@Column(name = "CONTRACT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String contractDate;

	/** nullable persistent field */
	@Column(name = "SEC_DEFAULT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String secDefaultDate;

	/** nullable persistent field */
	@Column(name = "DC_FLAG")
	private String dcFlag;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "FIRST_AMOUNT")
	private BigDecimal firstAmount;

	/** nullable persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	/** nullable persistent field */
	@NotNull(message = "[SEC_DEFAULT_CONTRACTS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String secAdditionalDef;

	/** nullable persistent field */
	@NotNull(message = "[SEC_DEFAULT_CONTRACTS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String member;

	/** nullable persistent field */
	@NotNull(message = "[SEC_DEFAULT_CONTRACTS] tablosundaki [CDS_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CDS_ACC_ID_OID")
	private String account;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SEC_DEFAULT_TYPE")
	private String secType;

	/** full constructor */
	public SecDefaultContract(String instDate, String settlementDate, String instOid, String contractNo, String contractDate, String secDefaultDate,
	        String dcFlag, BigDecimal amount, BigDecimal firstAmount, String isinMicOid, String msgIdOid, BigDecimal msgSeqNo,
	        String secAdditionalDef, String member, String account, String recordStatus) {
		this.instDate = instDate;
		this.settlementDate = settlementDate;
		this.instOid = instOid;
		this.contractNo = contractNo;
		this.contractDate = contractDate;
		this.secDefaultDate = secDefaultDate;
		this.dcFlag = dcFlag;
		this.amount = amount;
		this.firstAmount = firstAmount;
		this.isinMicOid = isinMicOid;
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.secAdditionalDef = secAdditionalDef;
		this.member = member;
		this.account = account;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public SecDefaultContract() {
	}

	/** minimal constructor */
	public SecDefaultContract(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getInstDate() {
		return this.instDate;
	}

	public void setInstDate(String instDate) {
		this.instDate = instDate;
	}

	public String getSettlementDate() {
		return this.settlementDate;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getInstOid() {
		return this.instOid;
	}

	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public String getContractNo() {
		return this.contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getContractDate() {
		return this.contractDate;
	}

	public void setContractDate(String contractDate) {
		this.contractDate = contractDate;
	}

	public String getSecDefaultDate() {
		return this.secDefaultDate;
	}

	public void setSecDefaultDate(String secDefaultDate) {
		this.secDefaultDate = secDefaultDate;
	}

	public String getDcFlag() {
		return this.dcFlag;
	}

	public void setDcFlag(String dcFlag) {
		this.dcFlag = dcFlag;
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

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getSecAdditionalDef() {
		return this.secAdditionalDef;
	}

	public void setSecAdditionalDef(String secAdditionalDef) {
		this.secAdditionalDef = secAdditionalDef;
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

	public void setSecType(String secType) {
		this.secType = secType;
	}

	public String getSecType() {
		return this.secType;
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
		if (!(other instanceof SecDefaultContract))
			return false;
		SecDefaultContract castOther = (SecDefaultContract) other;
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
