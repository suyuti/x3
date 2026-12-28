package tr.com.mkk.ksp.accesscontrol.orm;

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

/**
 * 
 * @author memek
 *
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INVESTOR_PASSWORD_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class InvestorPasswordInfo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	@Column(name = "PASSWORD")
	private String password;

	@NotNull(message = "[INVESTOR_PASSWORD_INFOS] tablosundaki [PASSWORD_STATUS] kolonu zorunlu bir alandır.")
	@Column(name = "PASSWORD_STATUS")
	private String passwordStatus;

	@Column(name = "PASSWORD_LAST_CHANGE_DATE")
	private Date passwordLastChangeDate;

	@Column(name = "PASSWORD_BLOCKAGE_DATE")
	private Date passwordBlockageDate;

	@Column(name = "FAILED_LOGIN_TRIAL")
	private int failedLoginTrial;

	@Column(name = "GREETING_MESSAGE")
	private String greetingMessage;

	@Column(name = "EYATIRIMCI_USER")
	private boolean eyatirimciUser;
	
	@Column(name = "IVR_USER")
	private boolean ivrUser;
	
	@Column(name = "KFS_USER")
	private boolean kfsUser;
	
	@NotNull(message = "[INVESTOR_PASSWORD_INFOS] tablosundaki [CREATOR_CHANNEL] kolonu zorunlu bir alandır.")
	@Column(name = "CREATOR_CHANNEL")
	private String creatorChannel;
	
	@Column(name = "MERNIS")
	private BigDecimal mernis;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRegistryNoOid() {
		return registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPasswordStatus() {
		return passwordStatus;
	}

	public void setPasswordStatus(String passwordStatus) {
		this.passwordStatus = passwordStatus;
	}

	public Date getPasswordLastChangeDate() {
		return passwordLastChangeDate;
	}

	public void setPasswordLastChangeDate(Date passwordLastChangeDate) {
		this.passwordLastChangeDate = passwordLastChangeDate;
	}

	public Date getPasswordBlockageDate() {
		return passwordBlockageDate;
	}

	public void setPasswordBlockageDate(Date passwordBlockageDate) {
		this.passwordBlockageDate = passwordBlockageDate;
	}

	public int getFailedLoginTrial() {
		return failedLoginTrial;
	}

	public void setFailedLoginTrial(int failedLoginTrial) {
		this.failedLoginTrial = failedLoginTrial;
	}

	public String getGreetingMessage() {
		return greetingMessage;
	}

	public void setGreetingMessage(String greetingMessage) {
		this.greetingMessage = greetingMessage;
	}

	public boolean isEyatirimciUser() {
		return eyatirimciUser;
	}

	public void setEyatirimciUser(boolean eyatirimciUser) {
		this.eyatirimciUser = eyatirimciUser;
	}

	public String getCreatorChannel() {
		return creatorChannel;
	}

	public void setCreatorChannel(String creatorChannel) {
		this.creatorChannel = creatorChannel;
	}

	public boolean isIvrUser() {
		return ivrUser;
	}

	public void setIvrUser(boolean ivrUser) {
		this.ivrUser = ivrUser;
	}

	public boolean isKfsUser() {
		return kfsUser;
	}

	public void setKfsUser(boolean kfsUser) {
		this.kfsUser = kfsUser;
	}
	
	public BigDecimal getMernis() {
		return mernis;
	}

	public void setMernis(BigDecimal mernis) {
		this.mernis = mernis;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvestorPasswordInfo))
			return false;

		InvestorPasswordInfo castOther = (InvestorPasswordInfo) other;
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