package tr.com.mkk.ksp.common.orm;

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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.cache.enums.CacheType;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "ERROR_CODES")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "ErrorCodeCache", cacheType = CacheType.MAP)
public class ErrorCode implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[ERROR_CODES] tablosundaki [ERROR_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "ERROR_CODE")
	@MksIndexedField
	@MksDisplayField(header = "Hata Kodu")
	private String errorCode;

	@NotNull(message = "[ERROR_CODES] tablosundaki [ERROR_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "ERROR_DESC")
	@MksDisplayField(header = "Hata Açıklama")
	private String errorDesc;

	@Column(name = "DYNAMIC_ERROR_DESC")
	private String dynamicErrorDesc;

	@Column(name = "SMS_ERROR_DESC")
	private String smsErrorDesc;

	@Column(name = "ERROR_STATE")
	private String errorState;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "INFORM_US")
	private Boolean informUs;

	@Column(name = "PREVENT_NOTIF")
	private Boolean preventNotif;

	public ErrorCode(String objid) {
		super();
		this.objid = objid;
	}

	/** full constructor */
	public ErrorCode(String errorCode, String errorDesc, String dynamicErrorDesc, String smsErrorDesc, String errorState) {
		this.errorCode = errorCode;
		this.errorDesc = errorDesc;
		this.dynamicErrorDesc = dynamicErrorDesc;
		this.smsErrorDesc = smsErrorDesc;
		this.errorState = errorState;
	}

	/** default constructor */
	public ErrorCode() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getErrorCode() {
		return this.errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorDesc() {
		return this.errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public String getDynamicErrorDesc() {
		return this.dynamicErrorDesc;
	}

	public void setDynamicErrorDesc(String dynamicErrorDesc) {
		this.dynamicErrorDesc = dynamicErrorDesc;
	}

	public String getErrorState() {
		return this.errorState;
	}

	public void setErrorState(String errorState) {
		this.errorState = errorState;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ErrorCode))
			return false;
		ErrorCode castOther = (ErrorCode) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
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
	 * @return Returns the smsErrorDesc.
	 */
	public String getSmsErrorDesc() {
		return smsErrorDesc;
	}

	/**
	 * @param smsErrorDesc The smsErrorDesc to set.
	 */
	public void setSmsErrorDesc(String smsErrorDesc) {
		this.smsErrorDesc = smsErrorDesc;
	}

	public Boolean getInformUs() {
		return informUs;
	}

	public void setInformUs(Boolean informUs) {
		this.informUs = informUs;
	}

	public String getInformUsStr() {
		return informUs != null ? (informUs ? "1" : "0") : "0";
	}

	public void setInformUsStr(String informUsStr) {
		informUs = informUsStr != null ? informUsStr.equals("1") : false;
	}

	public Boolean getPreventNotif() {
		return preventNotif;
	}

	public void setPreventNotif(Boolean preventNotif) {
		this.preventNotif = preventNotif;
	}

	public String getPreventNotifStr() {
		return preventNotif != null ? (preventNotif ? "1" : "0") : "0";
	}

	public void setPreventNotifStr(String preventNotifStr) {
		preventNotif = preventNotifStr != null ? preventNotifStr.equals("1") : false;
	}

}