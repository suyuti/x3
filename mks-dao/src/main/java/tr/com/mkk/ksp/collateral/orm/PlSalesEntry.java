package tr.com.mkk.ksp.collateral.orm;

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
@Table(name = "PL_SALES_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class PlSalesEntry implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[PL_SALES_ENTRIES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** persistent field */
	@NotNull(message = "[PL_SALES_ENTRIES] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private long msgSeqNo;

	/** nullable persistent field */
	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	/** persistent field */
	@NotNull(message = "[PL_SALES_ENTRIES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** persistent field */
	@NotNull(message = "[PL_SALES_ENTRIES] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@Column(name = "PL_SDR_MBR_ID_OID")
	private String plSdrMbrIdOid;

	/** nullable persistent field */
	@Column(name = "SDR_SUBACC_NO_OID")
	private String sdrSubaccNoOid;

	/** nullable persistent field */
	@Column(name = "RCV_SUBACC_NO_OID")
	private String rcvSubaccNoOid;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "PL_LIST_OID")
	private String plListOid;

	/** nullable persistent field */
	@Column(name = "PL_CONTRACTNO")
	private String plContractno;

	/** nullable persistent field */
	@NotNull(message = "[PL_SALES_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "RETRANSFER_FLAG")
	private String retransferFlag;

	/** persistent field */
	@Column(name = "SDR_MBR_ID_OID")
	private String member;

	/** persistent field */
	@Column(name = "RCV_ACC_ID_OID")
	private String accountByRcvAccIdOid;

	/** persistent field */
	@Column(name = "SDR_ACC_ID_OID")
	private String accountBySdrAccIdOid;

	/** persistent field */
	@Column(name = "PL_RCV_ACC_ID_OID")
	private String plRcvAccIdOid;

	/** full constructor */
	public PlSalesEntry(String msgIdOid, long msgSeqNo, String valorDate, String isinMicOid, String addDefCodeOid, String plSdrMbrIdOid,
	        String sdrSubaccNoOid, String rcvSubaccNoOid, BigDecimal amount, String plListOid, String plContractno, String opStat,
	        String errorCodeOid, String recordStatus, String retransferFlag, String member, String accountByRcvAccIdOid, String accountBySdrAccIdOid,
	        String plRcvAccIdOid) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.valorDate = valorDate;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.plSdrMbrIdOid = plSdrMbrIdOid;
		this.sdrSubaccNoOid = sdrSubaccNoOid;
		this.rcvSubaccNoOid = rcvSubaccNoOid;
		this.amount = amount;
		this.plListOid = plListOid;
		this.plContractno = plContractno;
		this.opStat = opStat;
		this.errorCodeOid = errorCodeOid;
		this.recordStatus = recordStatus;
		this.retransferFlag = retransferFlag;
		this.member = member;
		this.accountByRcvAccIdOid = accountByRcvAccIdOid;
		this.accountBySdrAccIdOid = accountBySdrAccIdOid;
		this.plRcvAccIdOid = plRcvAccIdOid;
	}

	/** default constructor */
	public PlSalesEntry() {
	}

	/** minimal constructor */
	public PlSalesEntry(String msgIdOid, long msgSeqNo, String isinMicOid, String addDefCodeOid, String member, String accountByRcvAccIdOid,
	        String accountBySdrAccIdOid, String plRcvAccIdOid) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.member = member;
		this.accountByRcvAccIdOid = accountByRcvAccIdOid;
		this.accountBySdrAccIdOid = accountBySdrAccIdOid;
		this.plRcvAccIdOid = plRcvAccIdOid;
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

	public long getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(long msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(String valorDate) {
		this.valorDate = valorDate;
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

	public String getPlSdrMbrIdOid() {
		return this.plSdrMbrIdOid;
	}

	public void setPlSdrMbrIdOid(String plSdrMbrIdOid) {
		this.plSdrMbrIdOid = plSdrMbrIdOid;
	}

	public String getSdrSubaccNoOid() {
		return this.sdrSubaccNoOid;
	}

	public void setSdrSubaccNoOid(String sdrSubaccNoOid) {
		this.sdrSubaccNoOid = sdrSubaccNoOid;
	}

	public String getRcvSubaccNoOid() {
		return this.rcvSubaccNoOid;
	}

	public void setRcvSubaccNoOid(String rcvSubaccNoOid) {
		this.rcvSubaccNoOid = rcvSubaccNoOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getPlListOid() {
		return this.plListOid;
	}

	public void setPlListOid(String plListOid) {
		this.plListOid = plListOid;
	}

	public String getPlContractno() {
		return this.plContractno;
	}

	public void setPlContractno(String plContractno) {
		this.plContractno = plContractno;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getErrorCodeOid() {
		return this.errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRetransferFlag() {
		return this.retransferFlag;
	}

	public void setRetransferFlag(String retransferFlag) {
		this.retransferFlag = retransferFlag;
	}

	public String getMember() {
		return this.member;
	}

	public void setMember(String member) {
		this.member = member;
	}

	public String getAccountByRcvAccIdOid() {
		return this.accountByRcvAccIdOid;
	}

	public void setAccountByRcvAccIdOid(String accountByRcvAccIdOid) {
		this.accountByRcvAccIdOid = accountByRcvAccIdOid;
	}

	public String getAccountBySdrAccIdOid() {
		return this.accountBySdrAccIdOid;
	}

	public void setAccountBySdrAccIdOid(String accountBySdrAccIdOid) {
		this.accountBySdrAccIdOid = accountBySdrAccIdOid;
	}

	public String getPlRcvAccIdOid() {
		return plRcvAccIdOid;
	}

	public void setPlRcvAccIdOid(String plRcvAccIdOid) {
		this.plRcvAccIdOid = plRcvAccIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PlSalesEntry))
			return false;
		PlSalesEntry castOther = (PlSalesEntry) other;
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
