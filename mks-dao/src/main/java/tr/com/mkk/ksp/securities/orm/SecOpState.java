package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;

import javax.persistence.Column;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SEC_OP_STATES")
@Where(clause = "RECORD_STATUS='A'")
public class SecOpState implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_OP_STATES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "EXCHANGE_STATE")
	private String exchangeState;

	@Column(name = "OF_EXCHANGE_STATE")
	private String ofExchangeState;

	@Column(name = "LEGAL_STATE")
	private String legalState;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "STATE")
	private String state;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public SecOpState(String isinMicOid, String exchangeState, String ofExchangeState, String legalState, String opStat, String state,
	        String recordStatus) {
		this.isinMicOid = isinMicOid;
		this.exchangeState = exchangeState;
		this.ofExchangeState = ofExchangeState;
		this.legalState = legalState;
		this.opStat = opStat;
		this.state = state;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public SecOpState() {
	}

	/** minimal constructor */
	public SecOpState(String isinMicOid, String exchangeState, String legalState, String recordStatus) {
		this.isinMicOid = isinMicOid;
		this.exchangeState = exchangeState;
		this.legalState = legalState;
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getExchangeState() {
		return this.exchangeState;
	}

	public void setExchangeState(String exchangeState) {
		this.exchangeState = exchangeState;
	}

	public String getOfExchangeState() {
		return this.ofExchangeState;
	}

	public void setOfExchangeState(String ofExchangeState) {
		this.ofExchangeState = ofExchangeState;
	}

	public String getLegalState() {
		return this.legalState;
	}

	public void setLegalState(String legalState) {
		this.legalState = legalState;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getState() {
		return this.state;
	}

	public void setState(String state) {
		this.state = state;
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
		if (!(other instanceof SecOpState))
			return false;
		SecOpState castOther = (SecOpState) other;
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
