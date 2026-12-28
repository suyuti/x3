package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksDisplayField;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "CA_CERTIFICATES")
@Where(clause = "RECORD_STATUS='A'")
public class CACertificate implements Serializable {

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
	@MksDisplayField(header = "Sertifika Sahibi")
	@NotNull(message = "[CA_CERTIFICATES] tablosundaki [CERT_OWNER] kolonu zorunlu bir alandır.")
	@Column(name = "CERT_OWNER")
	private String certOwner;

	@MksDisplayField(header = "Referans No")
	@Column(name = "CERT_REF_NO")
	private String refNo;

	@MksDisplayField(header = "Seri No")
	@Column(name = "SERIAL_NO")
	private String serialNo;

	@Column(name = "CA_CERT_OID")
	private String caCertOid;

	/** nullable persistent field */
	@NotNull(message = "[CA_CERTIFICATES] tablosundaki [CERT] kolonu zorunlu bir alandır.")
	@Column(name = "CERT")
	private String cert;

	/** nullable persistent field */
	@Column(name = "CERT_ISSUER")
	private String certIssuer;

	/** nullable persistent field */
	@NotNull(message = "[CA_CERTIFICATES] tablosundaki [VALID_FROM] kolonu zorunlu bir alandır.")
	@Column(name = "VALID_FROM")
	private Date validFrom;

	/** nullable persistent field */
	@NotNull(message = "[CA_CERTIFICATES] tablosundaki [VALID_TO] kolonu zorunlu bir alandır.")
	@Column(name = "VALID_TO")
	private Date validTo;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public CACertificate() {
	}

	public CACertificate(String objid, String refNo, String certOwner, String cert, String certIssuer, Date validFrom, Date validTo,
	        String recordStatus) {
		this.objid = objid;
		this.refNo = refNo;
		this.certOwner = certOwner;
		this.cert = cert;
		this.certIssuer = certIssuer;
		this.validFrom = validFrom;
		this.validTo = validTo;
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the cert.
	 */
	public String getCert() {
		return cert;
	}

	/**
	 * @param cert The cert to set.
	 */
	public void setCert(String cert) {
		this.cert = cert;
	}

	/**
	 * @return Returns the certOwner.
	 */
	public String getCertOwner() {
		return certOwner;
	}

	/**
	 * @param certOwner The certOwner to set.
	 */
	public void setCertOwner(String certOwner) {
		this.certOwner = certOwner;
	}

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

	public String getCertIssuer() {
		return certIssuer;
	}

	public void setCertIssuer(String certIssuer) {
		this.certIssuer = certIssuer;
	}

	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getSerialNo() {
		return serialNo;
	}

	public void setSerialNo(String serialNo) {
		this.serialNo = serialNo;
	}

	public String getCaCertOid() {
		return caCertOid;
	}

	public void setCaCertOid(String caCertOid) {
		this.caCertOid = caCertOid;
	}

}
