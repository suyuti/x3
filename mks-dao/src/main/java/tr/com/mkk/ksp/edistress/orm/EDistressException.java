package tr.com.mkk.ksp.edistress.orm;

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

import tr.com.mkk.dao.interfaces.EDistressExceptionInf;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EHACIZ_ENT.BANKA_EXCEPTION")
@Where(clause = "RECORD_STATUS='A'")
public class EDistressException implements Serializable, EDistressExceptionInf {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "OID")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[BANKA_EXCEPTION] tablosundaki [BANKA_OUT_OID] kolonu zorunlu bir alandır.")
	@Column(name = "BANKA_OUT_OID")
	private String EDistressResponsePacketOid;

	/** nullable persistent field */
	@NotNull(message = "[BANKA_EXCEPTION] tablosundaki [PAKET_ID] kolonu zorunlu bir alandır.")
	@Column(name = "PAKET_ID")
	private String packageId;

	/** nullable persistent field */
	@Column(name = "HATA")
	private String error;

	/** nullable persistent field */
	@Column(name = "DURUM_KODU")
	private int state;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@NotNull(message = "[BANKA_EXCEPTION] tablosundaki [OKUNDU] kolonu zorunlu bir alandır.")
	@Column(name = "OKUNDU")
	private int readFlag;

	/** nullable persistent field */
	@NotNull(message = "[BANKA_EXCEPTION] tablosundaki [EKLENME_ZAMANI] kolonu zorunlu bir alandır.")
	@Column(name = "EKLENME_ZAMANI")
	private String additionTime;

	/** full constructor */
	public EDistressException(String EDistressResponsePacketOid, String packageId, String error, int state, String recordStatus, int readFlag,
	        String additionTime) {
		this.EDistressResponsePacketOid = EDistressResponsePacketOid;
		this.packageId = packageId;
		this.error = error;
		this.state = state;
		this.recordStatus = recordStatus;
		this.readFlag = readFlag;
		this.additionTime = additionTime;
	}

	/** default constructor */
	public EDistressException() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getEDistressResponsePacketOid() {
		return this.EDistressResponsePacketOid;
	}

	public void setEDistressResponsePacketOid(String EDistressResponsePacketOid) {
		this.EDistressResponsePacketOid = EDistressResponsePacketOid;
	}

	public String getPackageId() {
		return this.packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public String getError() {
		return this.error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public int getState() {
		return this.state;
	}

	public void setState(int state) {
		this.state = state;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public int getReadFlag() {
		return this.readFlag;
	}

	public void setReadFlag(int readFlag) {
		this.readFlag = readFlag;
	}

	public String getAdditionTime() {
		return this.additionTime;
	}

	public void setAdditionTime(String additionTime) {
		this.additionTime = additionTime;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EDistressException))
			return false;
		EDistressException castOther = (EDistressException) other;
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
