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
@Table(name = "SEC_TYPE_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class SecTypeEntries implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_TYPE_ENTRIES] tablosundaki [SEC_TYPE_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_TYPE_CODE")
	private String secTypeCode;

	@NotNull(message = "[SEC_TYPE_ENTRIES] tablosundaki [SEC_TYPE_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_TYPE_DESC")
	private String secTypeDesc;

	@Column(name = "COMM_SEC_TYPE_DESC")
	private String commSecTypeDesc;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APP_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "MFUND_TYPE")
	private String mfundType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "PRICE_FACTOR")
	private BigDecimal priceFactor;

	@Column(name = "SEC_CLASS_CODE_OID")
	private String secClassCodeOid;

	/** full constructor */
	public SecTypeEntries(String secTypeCode, String secTypeDesc, String opStat, String opType, String appMsgIdOid, String entryMsgIdOid,
	        String mfundType, BigDecimal priceFactor) {
		this.secTypeCode = secTypeCode;
		this.secTypeDesc = secTypeDesc;
		this.opStat = opStat;
		this.opType = opType;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.mfundType = mfundType;
		this.priceFactor = priceFactor;
	}

	/** default constructor */
	public SecTypeEntries() {
	}

	/**
	 * @return Returns the secClassCodeOid.
	 */
	public String getSecClassCodeOid() {
		return secClassCodeOid;
	}

	/**
	 * @param secClassCodeOid The secClassCodeOid to set.
	 */
	public void setSecClassCodeOid(String secClassCodeOid) {
		this.secClassCodeOid = secClassCodeOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecTypeEntries))
			return false;
		SecTypeEntries castOther = (SecTypeEntries) other;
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
	public String getSecTypeCode() {
		return secTypeCode;
	}

	/**
	 * @return
	 */
	public String getSecTypeDesc() {
		return secTypeDesc;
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
	public void setSecTypeCode(String string) {
		secTypeCode = string;
	}

	/**
	 * @param string
	 */
	public void setSecTypeDesc(String string) {
		secTypeDesc = string;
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

	public String getCommSecTypeDesc() {
		return commSecTypeDesc;
	}

	public void setCommSecTypeDesc(String commSecTypeDesc) {
		this.commSecTypeDesc = commSecTypeDesc;
	}

	public String getMfundType() {
		return mfundType;
	}

	public void setMfundType(String mfundType) {
		this.mfundType = mfundType;
	}

	public BigDecimal getPriceFactor() {
		return priceFactor;
	}

	public void setPriceFactor(BigDecimal priceFactor) {
		this.priceFactor = priceFactor;
	}

}
