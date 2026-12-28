package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "LOGIN_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class LoginLog implements Serializable {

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
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "MBR_USER_CODE")
	private String mbrUserCodeOid;

	/** nullable persistent field */
	@NotNull(message = "[LOGIN_LOGS] tablosundaki [LOG_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "LOG_DATE")
	private Date logDate;

	/** nullable persistent field */
	@NotNull(message = "[LOGIN_LOGS] tablosundaki [LOGIN_STATUS] kolonu zorunlu bir alandır.")
	@Column(name = "LOGIN_STATUS")
	private String loginStatus;

	/** nullable persistent field */
	@Column(name = "FAILED_LOGIN_TRIAL")
	private int failedLoginTrial;

	/** nullable persistent field */
	@Column(name = "CERT_ID_OID")
	private String certIdOid;

	/** nullable persistent field */
	@Column(name = "LOGIN_SOURCE")
	private String loginSource;

	@Column(name = "ERROR_DESC")
	private String errorDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "CLIENT_IP")
	private String clientIP;

	/** nullable persistent field */
	@Column(name = "CLIENT_JAVA_VERSION")
	private String clientJavaVersion;

	/** nullable persistent field */
	@Column(name = "CLIENT_RESOLUTION")
	private String clientResolution;

	/** nullable persistent field */
	@Column(name = "CLIENT_LANGUAGE")
	private String clientLanguage;

	/** nullable persistent field */
	@Column(name = "CLIENT_ENCODING")
	private String clientEncoding;

	/** nullable persistent field */
	@Column(name = "CLIENT_OS_NAME")
	private String clientOperationSystemName;

	/** nullable persistent field */
	@Column(name = "CLIENT_TIMEZONE")
	private String clientTimezone;

	/** nullable persistent field */
	@Column(name = "CLIENT_ARCHITECTURE")
	private String clientArchitecture;

	/** nullable persistent field */
	@Column(name = "CLIENT_SMARTCARD_DRIVER")
	private String clientSmartCardDriver;

	/** nullable persistent field */
	@Column(name = "SESSION_ID")
	private String sessionId;

	/** full constructor */
	public LoginLog(String mbrIdOid, String mbrUserCodeOid, Date logDate, String loginStatus, int failedLoginTrial, String certIdOid,
	        String recordStatus) {
		this.mbrIdOid = mbrIdOid;
		this.mbrUserCodeOid = mbrUserCodeOid;
		this.logDate = logDate;
		this.loginStatus = loginStatus;
		this.failedLoginTrial = failedLoginTrial;
		this.certIdOid = certIdOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public LoginLog() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getMbrUserCodeOid() {
		return this.mbrUserCodeOid;
	}

	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	public Date getLogDate() {
		return this.logDate;
	}

	public void setLogDate(Date logDate) {
		this.logDate = logDate;
	}

	public String getLoginStatus() {
		return this.loginStatus;
	}

	public void setLoginStatus(String loginStatus) {
		this.loginStatus = loginStatus;
	}

	public int getFailedLoginTrial() {
		return this.failedLoginTrial;
	}

	public void setFailedLoginTrial(int failedLoginTrial) {
		this.failedLoginTrial = failedLoginTrial;
	}

	public String getCertIdOid() {
		return this.certIdOid;
	}

	public void setCertIdOid(String certIdOid) {
		this.certIdOid = certIdOid;
	}

	public String getLoginSource() {
		return loginSource;
	}

	public void setLoginSource(String loginSource) {
		this.loginSource = loginSource;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getClientIP() {
		return clientIP;
	}

	public void setClientIP(String clientIP) {
		this.clientIP = clientIP;
	}

	public String getClientJavaVersion() {
		return clientJavaVersion;
	}

	public void setClientJavaVersion(String clientJavaVersion) {
		this.clientJavaVersion = clientJavaVersion;
	}

	public String getClientResolution() {
		return clientResolution;
	}

	public void setClientResolution(String clientResolution) {
		this.clientResolution = clientResolution;
	}

	public String getClientLanguage() {
		return clientLanguage;
	}

	public void setClientLanguage(String clientLanguage) {
		this.clientLanguage = clientLanguage;
	}

	public String getClientEncoding() {
		return clientEncoding;
	}

	public void setClientEncoding(String clientEncoding) {
		this.clientEncoding = clientEncoding;
	}

	public String getClientOperationSystemName() {
		return clientOperationSystemName;
	}

	public void setClientOperationSystemName(String clientOperationSystemName) {
		this.clientOperationSystemName = clientOperationSystemName;
	}

	public String getClientTimezone() {
		return clientTimezone;
	}

	public void setClientTimezone(String clientTimezone) {
		this.clientTimezone = clientTimezone;
	}

	public String getClientArchitecture() {
		return clientArchitecture;
	}

	public void setClientArchitecture(String clientArchitecture) {
		this.clientArchitecture = clientArchitecture;
	}

	public String getClientSmartCardDriver() {
		return clientSmartCardDriver;
	}

	public void setClientSmartCardDriver(String clientSmartCardDriver) {
		this.clientSmartCardDriver = clientSmartCardDriver;
	}

	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof LoginLog))
			return false;
		LoginLog castOther = (LoginLog) other;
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
