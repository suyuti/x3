package tr.com.mkk.ksp.dvp.orm;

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
@Table(name = "DVP_CHAINED_CONTRACTS")
@Where(clause = "RECORD_STATUS='A'")
public class DVPChainedContract implements Serializable {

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
	@NotNull(message = "[DVP_CHAINED_CONTRACTS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** persistent field */
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	/** nullable persistent field */
	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	/** nullable persistent field */
	@Column(name = "DVP_CONTRACTNO_OID")
	private String dvpContractNoOid;

	/** persistent field */
	@Column(name = "CHAIN_NO")
	private String chainNo;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "CH_DEBIT_AMT")
	private BigDecimal chDebitAmount;

	/** nullable persistent field */
	@Column(name = "DEF_MBR_ID_OID")
	private String defMbrIdOid;

	/** nullable persistent field */
	@Column(name = "DEF_ACC_NO_OID")
	private String defAccNoOid;

	/** nullable persistent field */
	@Column(name = "NET_AMOUNT")
	private BigDecimal netAmount;

	/** full constructor */
	public DVPChainedContract(String msgIdOid, BigDecimal msgSeqNo, String valorDate, String dvpContractNoOid, String chainNo, String opStat,
	        String recordStatus, BigDecimal chDebitAmount, String defMbrIdOid, String defAccNoOid) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.valorDate = valorDate;
		this.dvpContractNoOid = dvpContractNoOid;
		this.chainNo = chainNo;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.chDebitAmount = chDebitAmount;
		this.defMbrIdOid = defMbrIdOid;
		this.defAccNoOid = defAccNoOid;
	}

	/** default constructor */
	public DVPChainedContract() {
	}

	/** minimal constructor */
	public DVPChainedContract(String msgIdOid, BigDecimal msgSeqNo, String chainNo) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.chainNo = chainNo;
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

	public BigDecimal getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(String valorDate) {
		this.valorDate = valorDate;
	}

	public String getDvpContractNoOid() {
		return this.dvpContractNoOid;
	}

	public void setDvpContractNoOid(String dvpContractNoOid) {
		this.dvpContractNoOid = dvpContractNoOid;
	}

	public String getChainNo() {
		return this.chainNo;
	}

	public void setChainNo(String chainNo) {
		this.chainNo = chainNo;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public BigDecimal getChDebitAmount() {
		return this.chDebitAmount;
	}

	public void setChDebitAmount(BigDecimal chDebitAmount) {
		this.chDebitAmount = chDebitAmount;
	}

	public String getDefMbrIdOid() {
		return this.defMbrIdOid;
	}

	public void setDefMbrIdOid(String defMbrIdOid) {
		this.defMbrIdOid = defMbrIdOid;
	}

	public String getDefAccNoOid() {
		return this.defAccNoOid;
	}

	public void setDefAccNoOid(String defAccNoOid) {
		this.defAccNoOid = defAccNoOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DVPChainedContract))
			return false;
		DVPChainedContract castOther = (DVPChainedContract) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public BigDecimal getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(BigDecimal netAmount) {
		this.netAmount = netAmount;
	}

}
