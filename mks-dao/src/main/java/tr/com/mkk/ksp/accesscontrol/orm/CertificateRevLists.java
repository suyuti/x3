package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "CERTIFICATE_REV_LISTS")
@Where(clause = "RECORD_STATUS='A'")
public class CertificateRevLists implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SERIAL_NO")
	private String serialNo;

	@Column(name = "REVOCATION_DATE")
	private Date revocationDate;

	@Column(name = "CERT_AUTHORITY")
	private String certAuthority;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getCertAuthority() {
		return certAuthority;
	}

	public void setCertAuthority(String certAuthority) {
		this.certAuthority = certAuthority;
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

	public Date getRevocationDate() {
		return revocationDate;
	}

	public void setRevocationDate(Date revocationDate) {
		this.revocationDate = revocationDate;
	}

	public String getSerialNo() {
		return serialNo;
	}

	public void setSerialNo(String serialNo) {
		this.serialNo = serialNo;
	}

	public CertificateRevLists(String objid, String serialNo, Date revocationDate, String certAuthority, String recordStatus) {
		this.objid = objid;
		this.serialNo = serialNo;
		this.revocationDate = revocationDate;
		this.certAuthority = certAuthority;
		this.recordStatus = recordStatus;
	}

	public CertificateRevLists() {

	}

}
