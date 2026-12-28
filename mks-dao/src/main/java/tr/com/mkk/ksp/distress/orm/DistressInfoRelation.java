package tr.com.mkk.ksp.distress.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DIST_INFO_RELS")
@Where(clause = "RECORD_STATUS='A'")
public class DistressInfoRelation implements Serializable, Cloneable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DIST_INFO_OID")
	private DistressInformation distInfo;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INFO_RELS] tablosundaki [REFERENCE_NO] kolonu zorunlu bir alandır.")
	@Column(name = "REFERENCE_NO")
	private BigDecimal referenceNo;

	/** nullable persistent field */
	@Column(name = "RELATED_REF_NO")
	private BigDecimal relatedRefNo;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INFO_RELS] tablosundaki [BALANCE_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "BALANCE_STAT")
	private String balanceStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public DistressInfoRelation(String objid, DistressInformation distInfo, BigDecimal referenceNo, BigDecimal relatedRefNo, String recStat,
	        String recordStatus) {
		super();
		this.objid = objid;
		this.distInfo = distInfo;
		this.referenceNo = referenceNo;
		this.relatedRefNo = relatedRefNo;
		this.balanceStat = recStat;
		this.recordStatus = recordStatus;
	}

	public DistressInfoRelation() {
	}

	public DistressInformation getDistInfo() {
		return distInfo;
	}

	public void setDistInfo(DistressInformation distInfo) {
		this.distInfo = distInfo;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getBalanceStat() {
		return balanceStat;
	}

	public void setBalanceStat(String recStat) {
		this.balanceStat = recStat;
	}

	public BigDecimal getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(BigDecimal referenceNo) {
		this.referenceNo = referenceNo;
	}

	public BigDecimal getRelatedRefNo() {
		return relatedRefNo;
	}

	public void setRelatedRefNo(BigDecimal relatedRefNo) {
		this.relatedRefNo = relatedRefNo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DistressInfoRelation))
			return false;
		DistressInfoRelation castOther = (DistressInfoRelation) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public Object clone() {
		try {
			return super.clone();
		}
		catch (CloneNotSupportedException e) {
			MkkLogger.log(MkkLevel.WARN," clone >> Method failed but ignored: "+e.getMessage());
		}
		return null;
	}

}
