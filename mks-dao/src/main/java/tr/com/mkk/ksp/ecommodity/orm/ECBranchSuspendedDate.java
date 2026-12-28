package tr.com.mkk.ksp.ecommodity.orm;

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
@Table(name = "EC_BRANCH_SUSPENDED_DATES")
@Where(clause = "RECORD_STATUS='A'")
public class ECBranchSuspendedDate implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_BRANCH_SUSPENDED_DATES] tablosundaki [START_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "START_DATE")
	private Date starDate;

	@Column(name = "END_DATE")
	private Date endDate;

	@Column(name = "EC_BRANCH_OID")
	private String ecBranchOid;
	
	@Column(name = "OP_STAT")
	private String opStat;
	
	@Column(name = "RECORD_STATUS")
	private String recordStatus;
	
	@Column(name = "AP_FLAG")
	private String apFlag;
	
	@Column(name = "OLD_SUSPENDED_DATE_OID")
	private String oldSuspendedDateOid;
	
	@Column(name = "EC_BRANCH_SUSPENDED_DATES_ID")
	@NotNull
	private BigDecimal ecBranchSuspendedDateId;
	
	
	/** default constructor  */
	public ECBranchSuspendedDate() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getStarDate() {
		return starDate;
	}

	public void setStarDate(Date starDate) {
		this.starDate = starDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getEcBranchOid() {
		return ecBranchOid;
	}

	public void setEcBranchOid(String ecBranchOid) {
		this.ecBranchOid = ecBranchOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}
	
	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	public String getApFlag() {
		return apFlag;
	}

	public void setApFlag(String apFlag) {
		this.apFlag = apFlag;
	}

	public String getOldSuspendedDateOid() {
		return oldSuspendedDateOid;
	}

	public void setOldSuspendedDateOid(String oldSuspendedDateOid) {
		this.oldSuspendedDateOid = oldSuspendedDateOid;
	}

	public BigDecimal getEcBranchSuspendedDateId() {
		return ecBranchSuspendedDateId;
	}

	public void setEcBranchSuspendedDateId(BigDecimal ecBranchSuspendedDateId) {
		this.ecBranchSuspendedDateId = ecBranchSuspendedDateId;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECBranchSuspendedDate))
			return false;

		ECBranchSuspendedDate castOther = (ECBranchSuspendedDate) other;

		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

}
