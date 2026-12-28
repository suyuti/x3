package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "MessageChannelCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MESSAGE_CHANNELS")
@Where(clause = "RECORD_STATUS='A'")
public class MessageChannel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3241624619081118116L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@MksIndexedField
	@Column(name = "CHANNEL_ID")
	private int id;

	/** nullable persistent field */
	@MksIndexedField
	@MksDisplayField(header = "Kanal Adı")
	@Column(name = "CHANNEL_NAME")
	private String name;

	/** nullable persistent field */
	@Column(name = "ALLOWED")
	private int isAllowed;

	/** nullable persistent field */
	@Column(name = "SYNCHRONOUS")
	private int isSynchronous;

	/** nullable persistent field */
	@Column(name = "VERIFICATION_ENABLED")
	private int isVerificationEnabled;

	/** nullable persistent field */
	@Column(name = "SIGNATURE_ALGORITHM")
	private String signatureAlgorithm;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public MessageChannel(int id, String name, int isAllowed, int isVerificationEnabled, String signatureAlgorithm, String recordStatus) {
		this.id = id;
		this.name = name;
		this.isAllowed = isAllowed;
		this.isVerificationEnabled = isVerificationEnabled;
		this.signatureAlgorithm = signatureAlgorithm;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public MessageChannel() {
	}

	/** minimal constructor */
	public MessageChannel(int id) {
		this.id = id;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getIsAllowed() {
		return this.isAllowed;
	}

	public void setIsAllowed(int isAllowed) {
		this.isAllowed = isAllowed;
	}

	public int getIsVerificationEnabled() {
		return this.isVerificationEnabled;
	}

	public void setIsVerificationEnabled(int isVerificationEnabled) {
		this.isVerificationEnabled = isVerificationEnabled;
	}

	public String getSignatureAlgorithm() {
		return this.signatureAlgorithm;
	}

	public void setSignatureAlgorithm(String signatureAlgorithm) {
		this.signatureAlgorithm = signatureAlgorithm;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public boolean isAllowed() {
		return this.getIsAllowed() == 1 ? true : false;
	}

	public boolean isVerificationEnabled() {
		return this.getIsVerificationEnabled() == 1 ? true : false;
	}

	public int getIsSynchronous() {
		return isSynchronous;
	}

	public boolean isSynchronous() {
		return this.getIsSynchronous() == 1 ? true : false;
	}

	public void setIsSynchronous(int isSynchronous) {
		this.isSynchronous = isSynchronous;
	}

	/**
	 * checks the required parameters
	 * 
	 * @return <code>false</code> if configuration file does not contain required parameters <br>
	 *         else returns <code>true</code>
	 */
	public boolean isApplicable() {
		return !(StringUtils.isEmpty(String.valueOf(id))
		        || StringUtils.isEmpty(signatureAlgorithm));
	}

	public String toString() {
		return "id 			: " + String.valueOf(id) + "\n" +
		        "name 			: " + name + "\n" +
		        "allowed			: " + String.valueOf(isAllowed) + "\n" +
		        "verificationEnabled	: " + String.valueOf(isVerificationEnabled) + "\n" +
		        "signatureAlgorithm	: " + signatureAlgorithm + "\n" +
		        "synchronous	: " + String.valueOf(isSynchronous()) + "\n";
	}

	public boolean equals(Object other) {
		if (!(other instanceof MessageChannel))
			return false;
		MessageChannel castOther = (MessageChannel) other;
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