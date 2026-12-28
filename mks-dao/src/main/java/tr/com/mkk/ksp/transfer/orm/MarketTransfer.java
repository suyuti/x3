package tr.com.mkk.ksp.transfer.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "MARKET_TRANSFER")
@Where(clause = "RECORD_STATUS='A'")
public class MarketTransfer implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "ACC_OID")
	private String accOid;

	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "VALOR_DATE")
	private Date valorDate;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public MarketTransfer(String mbrIdOid, String accOid, String isinOid, BigDecimal amount, String opType, String opStat, Date valorDate,
	        String msgIdOid, String recordStatus) {
		this.mbrIdOid = mbrIdOid;
		this.accOid = accOid;
		this.isinOid = isinOid;
		this.amount = amount;
		this.opType = opType;
		this.opStat = opStat;
		this.valorDate = valorDate;
		this.msgIdOid = msgIdOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public MarketTransfer() {
	}

	/** minimal constructor */
	public MarketTransfer(String mbrIdOid, String accOid, String isinOid, String opType, String opStat, String msgIdOid) {
		this.mbrIdOid = mbrIdOid;
		this.accOid = accOid;
		this.isinOid = isinOid;
		this.opType = opType;
		this.opStat = opStat;
		this.msgIdOid = msgIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getAccOid() {
		return this.accOid;
	}

	public void setAccOid(String accOid) {
		this.accOid = accOid;
	}

	public String getIsinOid() {
		return this.isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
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

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Date getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(Date valorDate) {
		this.valorDate = valorDate;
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

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MarketTransfer))
			return false;
		MarketTransfer castOther = (MarketTransfer) other;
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
