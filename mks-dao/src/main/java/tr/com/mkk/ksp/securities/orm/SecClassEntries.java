package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "SEC_CLASS_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class SecClassEntries implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "COMM_LIMIT")
	private BigDecimal commLimit;

	@NotNull(message = "[SEC_CLASS_ENTRIES] tablosundaki [SEC_CLASS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_CLASS_CODE")
	private String secClassCode;

	@NotNull(message = "[SEC_CLASS_ENTRIES] tablosundaki [SEC_CLASS_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_CLASS_DESC")
	private String secClassDesc;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APP_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;
	//

	/** full constructor */
	public SecClassEntries(String secClassCode, String secClassDesc, String OpType, String OpStat, String appMsgIdOid, String entryMsgIdOid) {
		this.secClassCode = secClassCode;
		this.secClassDesc = secClassDesc;
		this.opType = OpType;
		this.opStat = OpStat;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;

	}

	/** default constructor */
	public SecClassEntries() {
	}

	/**
	 * @return Returns the commLimit.
	 */
	public BigDecimal getCommLimit() {
		return commLimit;
	}

	/**
	 * @param string The commLimit to set.
	 */
	public void setCommLimit(BigDecimal commLimit) {
		this.commLimit = commLimit;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecClassEntries))
			return false;
		SecClassEntries castOther = (SecClassEntries) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @return
	 */
	public String getSecClassCode() {
		return secClassCode;
	}

	/**
	 * @return
	 */
	public String getSecClassDesc() {
		return secClassDesc;
	}

	/**
	 * @param string
	 */
	public void setObjid(String string) {
		objid = string;
	}

	/**
	 * @param string
	 */
	public void setSecClassCode(String string) {
		secClassCode = string;
	}

	/**
	 * @param string
	 */
	public void setSecClassDesc(String string) {
		secClassDesc = string;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return
	 */
	public String getOpStat() {
		return opStat;
	}

	/**
	 * @return
	 */
	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	/**
	 * @return
	 */
	public String getOpType() {
		return opType;
	}

	/**
	 * @return
	 */
	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	/**
	 * @return
	 */
	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public String getEntryMsgIdOid() {
		return entryMsgIdOid;
	}

	/**
	 * @return
	 */
	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

}
