package tr.com.mkk.ksp.management.orm;

import java.io.Serializable;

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
@Table(name = "CTRL_USER_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class ControlUserInfo implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[CTRL_USER_INFOS] tablosundaki [USER_INFO] kolonu zorunlu bir alandır.")
	@Column(name = "USER_INFO")
	private String userInfo;

	/** nullable persistent field */
	@NotNull(message = "[CTRL_USER_INFOS] tablosundaki [SMS_NO] kolonu zorunlu bir alandır.")
	@Column(name = "SMS_NO")
	private String smsNo;

	/** nullable persistent field */
	@NotNull(message = "[CTRL_USER_INFOS] tablosundaki [ENABLED] kolonu zorunlu bir alandır.")
	@Column(name = "ENABLED")
	private String enabled;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public ControlUserInfo(String userInfo, String smsNo, String enabled, String recordStatus) {
		this.userInfo = userInfo;
		this.smsNo = smsNo;
		this.enabled = enabled;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ControlUserInfo() {
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @return Returns the enabled.
	 */
	public String getEnabled() {
		return enabled;
	}

	/**
	 * @param enabled The enabled to set.
	 */
	public void setEnabled(String enabled) {
		this.enabled = enabled;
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
	 * @return Returns the smsNo.
	 */
	public String getSmsNo() {
		return smsNo;
	}

	/**
	 * @param smsNo The smsNo to set.
	 */
	public void setSmsNo(String smsNo) {
		this.smsNo = smsNo;
	}

	/**
	 * @return Returns the userInfo.
	 */
	public String getUserInfo() {
		return userInfo;
	}

	/**
	 * @param userInfo The userInfo to set.
	 */
	public void setUserInfo(String userInfo) {
		this.userInfo = userInfo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ControlUserInfo))
			return false;
		ControlUserInfo castOther = (ControlUserInfo) other;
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
