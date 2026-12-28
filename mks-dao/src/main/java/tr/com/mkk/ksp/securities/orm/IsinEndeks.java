package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
@Table(name = "ISIN_ENDEKS")
@Where(clause = "RECORD_STATUS='A'")
public class IsinEndeks implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[ISIN_ENDEKS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[ISIN_ENDEKS] tablosundaki [MIC_ENDEKS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MIC_ENDEKS_OID")
	private String endeksOid;

	@NotNull(message = "[ISIN_ENDEKS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[ISIN_ENDEKS] tablosundaki [IMKB_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "IMKB_DATE")
	private Date imkbDate;

	@NotNull(message = "[ISIN_ENDEKS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	@Column(name = "TOTAL_NUMBER_OF_SHARES")
	private BigDecimal totalNumberOfShares;

	@Column(name = "FREE_FLOAT_RATIO")
	private BigDecimal freeFloatRation;

	@Column(name = "WEIGHTING_FACTOR")
	private BigDecimal weightingFactor;

	@Column(name = "WEIGHT")
	private BigDecimal weight;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IsinEndeks(String isinMicOid, String endeksOid, String opStat, String msgIdOid, String cancelMsgIdOid, Date imkbDate) {
		this.isinMicOid = isinMicOid;
		this.endeksOid = endeksOid;
		this.opStat = opStat;
		this.imkbDate = imkbDate;
		this.msgIdOid = msgIdOid;
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	/** default constructor */
	public IsinEndeks() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IsinEndeks))
			return false;
		IsinEndeks castOther = (IsinEndeks) other;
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
	 * @return Returns the endeksOid.
	 */
	public String getEndeksOid() {
		return endeksOid;
	}

	/**
	 * @param endeksOid The endeksOid to set.
	 */
	public void setEndeksOid(String endeksOid) {
		this.endeksOid = endeksOid;
	}

	/**
	 * @return Returns the isinMicOid.
	 */
	public String getIsinMicOid() {
		return isinMicOid;
	}

	/**
	 * @param isinMicOid The isinMicOid to set.
	 */
	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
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

	public String getCancelMsgIdOid() {
		return cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	public Date getImkbDate() {
		return imkbDate;
	}

	public void setImkbDate(Date imkbDate) {
		this.imkbDate = imkbDate;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public BigDecimal getTotalNumberOfShares() {
		return totalNumberOfShares;
	}

	public void setTotalNumberOfShares(BigDecimal totalNumberOfShares) {
		this.totalNumberOfShares = totalNumberOfShares;
	}

	public BigDecimal getFreeFloatRation() {
		return freeFloatRation;
	}

	public void setFreeFloatRation(BigDecimal freeFloatRation) {
		this.freeFloatRation = freeFloatRation;
	}

	public BigDecimal getWeightingFactor() {
		return weightingFactor;
	}

	public void setWeightingFactor(BigDecimal weightingFactor) {
		this.weightingFactor = weightingFactor;
	}

	public BigDecimal getWeight() {
		return weight;
	}

	public void setWeight(BigDecimal weight) {
		this.weight = weight;
	}
}