/*
 * Created on 28.Mar.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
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
@Table(name = "SEC_NOM_BEARER_STATE")
@Where(clause = "RECORD_STATUS='A'")
public class SecNomBearerState implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_NOM_BEARER_STATE] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[SEC_NOM_BEARER_STATE] tablosundaki [NOM_BEARER] kolonu zorunlu bir alandır.")
	@Column(name = "NOM_BEARER")
	private String nomBearer;

	@Column(name = "MIX_DATE")
	private Date mixDate;

	@Column(name = "TRANSFORM_REF_NO")
	private BigDecimal transformRefNo;

	@Column(name = "SEC_NOMBEARER_OID")
	private String secNomBearerOid;

	@NotNull(message = "[SEC_NOM_BEARER_STATE] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "DATE_UPDATED")
	private Date dateUpdated;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public SecNomBearerState() {
	}

	/**
	 * @return Returns the dateUpdated.
	 */
	public Date getDateUpdated() {
		return dateUpdated;
	}

	/**
	 * @param dateUpdated The dateUpdated to set.
	 */
	public void setDateUpdated(Date dateUpdated) {
		this.dateUpdated = dateUpdated;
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
	 * @return Returns the mixDate.
	 */
	public Date getMixDate() {
		return mixDate;
	}

	/**
	 * @param mixDate The mixDate to set.
	 */
	public void setMixDate(Date mixDate) {
		this.mixDate = mixDate;
	}

	/**
	 * @return Returns the nomBearer.
	 */
	public String getNomBearer() {
		return nomBearer;
	}

	/**
	 * @param nomBearer The nomBearer to set.
	 */
	public void setNomBearer(String nomBearer) {
		this.nomBearer = nomBearer;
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
	 * @return Returns the opStat.
	 */
	public String getOpStat() {
		return opStat;
	}

	/**
	 * @param opStat The opStat to set.
	 */
	public void setOpStat(String opStat) {
		this.opStat = opStat;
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
	 * @return Returns the refNo.
	 */
	public BigDecimal getTransformRefNo() {
		return transformRefNo;
	}

	/**
	 * @param refNo The refNo to set.
	 */
	public void setTransformRefNo(BigDecimal transformRefNo) {
		this.transformRefNo = transformRefNo;
	}

	/**
	 * @return Returns the secNomBearerOid.
	 */
	public String getSecNomBearerOid() {
		return secNomBearerOid;
	}

	/**
	 * @param secNomBearerOid The secNomBearerOid to set.
	 */
	public void setSecNomBearerOid(String secNomBearerOid) {
		this.secNomBearerOid = secNomBearerOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecNomBearerState))
			return false;
		SecNomBearerState castOther = (SecNomBearerState) other;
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
