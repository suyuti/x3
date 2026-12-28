package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.util.Date;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_USER_CERTIFICATES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrUserCertificate implements Serializable {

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
	@Column(name = "VALID_FROM")
	private Date validFrom;

	@Column(name = "CERTIFICATE_STATUS")
	private String certificateStatus;

	/** nullable persistent field */
	@Column(name = "VALID_TO")
	private Date validTo;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_USERCODE_OID")
	private MbrUser mbrUser;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CERT_ID_OID")
	private MKKCertificate certificate;

	/** full constructor */
	public MbrUserCertificate(Date validFrom, Date validTo, String recordStatus, tr.com.mkk.ksp.accesscontrol.orm.MbrUser mbrUser,
	        tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate certificate) {
		this.validFrom = validFrom;
		this.validTo = validTo;
		this.recordStatus = recordStatus;
		this.mbrUser = mbrUser;
		this.certificate = certificate;
	}

	/** default constructor */
	public MbrUserCertificate() {
	}

	/** minimal constructor */
	public MbrUserCertificate(tr.com.mkk.ksp.accesscontrol.orm.MbrUser mbrUser,
	        tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate certificate) {
		this.mbrUser = mbrUser;
		this.certificate = certificate;
	}

	/**
	 * @return Returns the certificate.
	 */
	public tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate getCertificate() {
		return certificate;
	}

	/**
	 * @param certificate The certificate to set.
	 */
	public void setCertificate(
	        tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate certificate) {
		this.certificate = certificate;
	}

	/**
	 * @return Returns the mbrUser.
	 */
	public tr.com.mkk.ksp.accesscontrol.orm.MbrUser getMbrUser() {
		return mbrUser;
	}

	/**
	 * @param mbrUser The mbrUser to set.
	 */
	public void setMbrUser(
	        tr.com.mkk.ksp.accesscontrol.orm.MbrUser mbrUser) {
		this.mbrUser = mbrUser;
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

	/**
	 * @return Returns the validFrom.
	 */
	public Date getValidFrom() {
		return validFrom;
	}

	/**
	 * @param validFrom The validFrom to set.
	 */
	public void setValidFrom(Date validFrom) {
		this.validFrom = validFrom;
	}

	/**
	 * @return Returns the validTo.
	 */
	public Date getValidTo() {
		return validTo;
	}

	/**
	 * @param validTo The validTo to set.
	 */
	public void setValidTo(Date validTo) {
		this.validTo = validTo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrUserCertificate))
			return false;
		MbrUserCertificate castOther = (MbrUserCertificate) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getCertificateStatus() {
		return certificateStatus;
	}

	public void setCertificateStatus(String certificateStatus) {
		this.certificateStatus = certificateStatus;
	}

}
