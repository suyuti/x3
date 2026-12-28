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
@Table(name = "DVP_CLRD_CONTRACTS")
@Where(clause = "RECORD_STATUS='A'")
public class DVPClearingDefinedContracts implements Serializable {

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
	@NotNull(message = "[DVP_CLRD_CONTRACTS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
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

	/** nullable persistent field */
	@Column(name = "CLRD_MBR_ID_OID")
	private String clrdMbrIdOid;

	/** nullable persistent field */
	@Column(name = "CLRD_AMOUNT")
	private BigDecimal clrdAmount;

	@Column(name = "INV_SETT_BALANCE")
	private BigDecimal invSettBalance;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	//

	/** full constructor */
	public DVPClearingDefinedContracts(String msgIdOid, BigDecimal msgSeqNo, String valorDate, String dvpContractNoOid, String clrdMbrIdOid,
	        BigDecimal clrdAmount, String recordStatus) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.valorDate = valorDate;
		this.dvpContractNoOid = dvpContractNoOid;
		this.clrdMbrIdOid = clrdMbrIdOid;
		this.clrdAmount = clrdAmount;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DVPClearingDefinedContracts() {
	}

	/** minimal constructor */
	public DVPClearingDefinedContracts(String msgIdOid, BigDecimal msgSeqNo) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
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

	public String getClrdMbrIdOid() {
		return this.clrdMbrIdOid;
	}

	public void setClrdMbrIdOid(String clrdMbrIdOid) {
		this.clrdMbrIdOid = clrdMbrIdOid;
	}

	public BigDecimal getClrdAmount() {
		return this.clrdAmount;
	}

	public void setClrdAmount(BigDecimal clrdAmount) {
		this.clrdAmount = clrdAmount;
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
		if (!(other instanceof DVPClearingDefinedContracts))
			return false;
		DVPClearingDefinedContracts castOther = (DVPClearingDefinedContracts) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public BigDecimal getInvSettBalance() {
		return invSettBalance;
	}

	public void setInvSettBalance(BigDecimal invSettBalance) {
		this.invSettBalance = invSettBalance;
	}
}
