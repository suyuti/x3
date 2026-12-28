package tr.com.mkk.ksp.member.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_ENT_FEE_NOTIFS")
@Where(clause = "RECORD_STATUS='A'")
public class MbrEntFeeNotif implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MBR_ENT_FEE_NOTIFS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[MBR_ENT_FEE_NOTIFS] tablosundaki [MEMBERSHIP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "MEMBERSHIP_TYPE")
	private String membershipType;

	@Column(name = "PAID_CAPITAL")
	private BigDecimal paidCapital;

	@Column(name = "MEMBERSHIP_FEE")
	private BigDecimal membershipFee;

	@Column(name = "MBR_ISSUE_CLASS")
	private String mbrIssueClass;

	/** full constructor */
	public MbrEntFeeNotif(String mbrIdOid, String membershipType, BigDecimal paidCapital, BigDecimal membershipFee, String mbrIssueClass) {
		this.mbrIdOid = mbrIdOid;
		this.membershipType = membershipType;
		this.paidCapital = paidCapital;
		this.membershipFee = membershipFee;
		this.mbrIssueClass = mbrIssueClass;
	}

	/** default constructor */
	public MbrEntFeeNotif() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getMembershipType() {
		return membershipType;
	}

	public void setMembershipType(String membershipType) {
		this.membershipType = membershipType;
	}

	public BigDecimal getPaidCapital() {
		return paidCapital;
	}

	public void setPaidCapital(BigDecimal paidCapital) {
		this.paidCapital = paidCapital;
	}

	public BigDecimal getMembershipFee() {
		return membershipFee;
	}

	public void setMembershipFee(BigDecimal membershipFee) {
		this.membershipFee = membershipFee;
	}

	public String getMbrIssueClass() {
		return mbrIssueClass;
	}

	public void setMbrIssueClass(String mbrIssueClass) {
		this.mbrIssueClass = mbrIssueClass;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrEntFeeNotif))
			return false;
		MbrEntFeeNotif castOther = (MbrEntFeeNotif) other;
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
