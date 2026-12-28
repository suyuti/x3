package tr.com.mkk.ksp.common.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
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
@Table(name = "GENERAL_PARAMS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "GeneralParamCache", cacheType = CacheType.MAP)
public class GeneralParam implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[GENERAL_PARAMS] tablosundaki [KEY_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "KEY_CODE")
	@MksIndexedField
	@MksDisplayField(header = "Parametre Kodu")
	private String keyCode;

	@Column(name = "KEY_VALUE")
	@MksDisplayField(header = "Parametre Değeri")
	private String keyValue;

	@Column(name = "KEY_DESC")
	@MksDisplayField(header = "Parametre Açıklama")
	private String keyDesc;

	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "ENCRYPTED")
	private String encrypted;

	@Column(name = "PARAM_TYPE")
	private String paramType;

	@Column(name = "UPDATE_REASON")
	private String updateReason;
	/** default constructor */
	public GeneralParam() {
	}

	public GeneralParam(GeneralParamEntry entryRecord) {
		this.keyCode        = entryRecord.getKeyCode();
		this.keyValue       = entryRecord.getKeyValue();
		this.keyDesc        = entryRecord.getKeyDesc();
		this.encrypted      = entryRecord.getEncrypted();
		this.paramType      = entryRecord.getParamType();
		this.mbrUserCodeOid = entryRecord.getMbrUserCodeOid();
		this.updateReason   = entryRecord.getUpdateReason();
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the keyDesc.
	 */
	public String getKeyDesc() {
		return keyDesc;
	}

	/**
	 * @param keyDesc The keyDesc to set.
	 */
	public void setKeyDesc(String keyDesc) {
		this.keyDesc = keyDesc;
	}

	/**
	 * @return Returns the mbrUserCodeOid.
	 */
	public String getMbrUserCodeOid() {
		return mbrUserCodeOid;
	}

	/**
	 * @param mbrUserCodeOid The mbrUserCodeOid to set.
	 */
	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).append("keyCode", getKeyCode()).append("keyValue", getKeyValue()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof GeneralParam))
			return false;
		GeneralParam castOther = (GeneralParam) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

	public String getKeyCode() {
		return keyCode;
	}

	public void setKeyCode(String keyCode) {
		this.keyCode = keyCode;
	}

	public String getKeyValue() {
		return keyValue;
	}

	public void setKeyValue(String keyValue) {
		this.keyValue = keyValue;
	}

	public String getEncrypted() {
		return encrypted;
	}
	
	public boolean isEncrypted() {
		return StringUtils.equals(encrypted, "Y");
	}

	public void setEncrypted(String encrypted) {
		this.encrypted = encrypted;
	}

	public String getParamType() {
		return paramType;
	}

	public void setParamType(String paramType) {
		this.paramType = paramType;
	}

	public String getUpdateReason() {
		return updateReason;
	}

	public void setUpdateReason(String updateReason) {
		this.updateReason = updateReason;
	}
}