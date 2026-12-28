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
@Table(name = "OCSP_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class OcspLogs implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "CERT_ID_OID")
	private String certIdOid;

	/** nullable persistent field */
	@Column(name = "OCSP_RESPONSE")
	private String ocspResponse;

	/** nullable persistent field */
	@Column(name = "OCSP_QUERY_RESPONSE_TIME")
	private Date queryResponseTime;

	/** nullable persistent field */
	@Column(name = "OCSP_QUERY_SEND_TIME")
	private Date querySendTime;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getCertIdOid() {
		return certIdOid;
	}

	public void setCertIdOid(String certIdOid) {
		this.certIdOid = certIdOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOcspResponse() {
		return ocspResponse;
	}

	public void setOcspResponse(String ocspResponse) {
		this.ocspResponse = ocspResponse;
	}

	public Date getQueryResponseTime() {
		return queryResponseTime;
	}

	public void setQueryResponseTime(Date queryResponseTime) {
		this.queryResponseTime = queryResponseTime;
	}

	public Date getQuerySendTime() {
		return querySendTime;
	}

	public void setQuerySendTime(Date querySendTime) {
		this.querySendTime = querySendTime;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public OcspLogs() {
	}

	public OcspLogs(String objid, String certIdOid, String ocspResponse, Date queryResponseTime, Date querySendTime, String recordStatus) {
		this.objid = objid;
		this.certIdOid = certIdOid;
		this.ocspResponse = ocspResponse;
		this.queryResponseTime = queryResponseTime;
		this.querySendTime = querySendTime;
		this.recordStatus = recordStatus;
	}

}
