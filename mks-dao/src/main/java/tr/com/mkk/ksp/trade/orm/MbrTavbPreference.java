package tr.com.mkk.ksp.trade.orm;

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

/**
 * @author Hibernate CodeGenerator
 */

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "MBR_TAVB_PREFERENCES")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "MbrTavbPreferenceCache")
public class MbrTavbPreference implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MBR_TAVB_PREFERENCES] tablosundaki [II_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "II_MBR_ID_OID")
	@MksIndexedField
	@MksDisplayField(header = "II Merber ID Oid")
	private String iiMbrIdOid;

	@Column(name = "FLAG")
	@MksDisplayField(header = "Flag")
	private String flag;

	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserCodeOid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public MbrTavbPreference(String iiMbrIdOid, String flag, String mbrUserCodeOid, String msgIdOid, String recordStatus) {
		this.iiMbrIdOid = iiMbrIdOid;
		this.flag = flag;
		this.mbrUserCodeOid = mbrUserCodeOid;
		this.msgIdOid = msgIdOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public MbrTavbPreference() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIiMbrIdOid() {
		return this.iiMbrIdOid;
	}

	public void setIiMbrIdOid(String iiMbrIdOid) {
		this.iiMbrIdOid = iiMbrIdOid;
	}

	public String getFlag() {
		return this.flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getMbrUserCodeOid() {
		return this.mbrUserCodeOid;
	}

	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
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
		if (!(other instanceof MbrTavbPreference))
			return false;
		MbrTavbPreference castOther = (MbrTavbPreference) other;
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
