package tr.com.mkk.ksp.redemption.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.ksp.securities.orm.SecType;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DIBS_PAYMENT_POLICY")
@Where(clause = "RECORD_STATUS='A'")
public class DibsPaymentPolicy implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2396287524976591137L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerOid;

	/** nullable persistent field */
	@Column(name = "FOR_MBR_ID_OID")
	private String mbrOid;

	/** nullable persistent field */
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgOid;

	/** nullable persistent field */
	@Column(name = "CONFIRM_MSG_ID_OID")
	private String confirmMsgOid;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@ManyToOne()
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SEC_TYPE_CODE_OID")
	private SecType secType;

	/** full constructor */
	public DibsPaymentPolicy(String issuerOid, String mbrOid, String entryMsgOid, String confirmMsgOid, String opStat, String recordStatus,
	        SecType secType) {
		this.issuerOid = issuerOid;
		this.mbrOid = mbrOid;
		this.entryMsgOid = entryMsgOid;
		this.confirmMsgOid = confirmMsgOid;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.secType = secType;
	}

	/** default constructor */
	public DibsPaymentPolicy() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIssuerOid() {
		return this.issuerOid;
	}

	public void setIssuerOid(String issuerOid) {
		this.issuerOid = issuerOid;
	}

	public String getMbrOid() {
		return this.mbrOid;
	}

	public void setMbrOid(String mbrOid) {
		this.mbrOid = mbrOid;
	}

	public String getEntryMsgOid() {
		return this.entryMsgOid;
	}

	public void setEntryMsgOid(String entryMsgOid) {
		this.entryMsgOid = entryMsgOid;
	}

	public String getConfirmMsgOid() {
		return this.confirmMsgOid;
	}

	public void setConfirmMsgOid(String confirmMsgOid) {
		this.confirmMsgOid = confirmMsgOid;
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

	public SecType getSecType() {
		return this.secType;
	}

	public void setSecType(SecType secType) {
		this.secType = secType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DibsPaymentPolicy))
			return false;
		DibsPaymentPolicy castOther = (DibsPaymentPolicy) other;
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
