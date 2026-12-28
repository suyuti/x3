package tr.com.mkk.ksp.common.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.cache.enums.CacheType;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "FTP_PARAMS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "FTPParam", cacheType = CacheType.MAP)
public class FTPParam implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "DIRECTORY")
	@MksDisplayField(header = "Klasör")
	private String directory;

	@Column(name = "URL")
	@MksDisplayField(header = "URL")
	private String url;

	@Column(name = "USERNAME")
	@MksDisplayField(header = "Kullanıcı")
	private String username;

	@Column(name = "PASSWORD")
	private String password;

	@Column(name = "FTP_PARAMS")
	@MksIndexedField
	@MksDisplayField(header = "FTP Parametresi")
	private String ftpParam;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "ENCRYPTED")
	private String encrypted;

	@Column(name = "RETRY_COUNT")
	private int reTryCount;

	@Column(name = "CONN_TIMEOUT")
	private int connTimeout;

	/** full constructor */
	public FTPParam(String directory, String url, String username, String password, String ftpParam, String recordStatus, String encrypted) {
		this.directory = directory;
		this.url = url;
		this.username = username;
		this.password = password;
		this.ftpParam = ftpParam;
		this.recordStatus = recordStatus;
		this.encrypted = encrypted;
	}

	/** default constructor */
	public FTPParam() {
	}

	/** minimal constructor */
	public FTPParam(String url, String password, String username) {
		this.url = url;
		this.password = password;
		this.username = username;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getFtpParam() {
		return ftpParam;
	}

	public void setFtpParam(String ftpParam) {
		this.ftpParam = ftpParam;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getDirectory() {
		return directory;
	}

	public void setDirectory(String directory) {
		this.directory = directory;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEncrypted() {
		return encrypted;
	}

	public void setEncrypted(String encrypted) {
		this.encrypted = encrypted;
	}

	public int getReTryCount() {
		return reTryCount;
	}

	public void setReTryCount(int reTryCount) {
		this.reTryCount = reTryCount;
	}

	public int getConnTimeout() {
		return connTimeout;
	}

	public void setConnTimeout(int connTimeout) {
		this.connTimeout = connTimeout;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof FTPParam))
			return false;
		FTPParam castOther = (FTPParam) other;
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