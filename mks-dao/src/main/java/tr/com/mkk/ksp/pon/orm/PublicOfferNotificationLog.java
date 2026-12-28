package tr.com.mkk.ksp.pon.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "PUBOFF_NOTIFY_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class PublicOfferNotificationLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[PUBOFF_NOTIFY_LOGS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[PUBOFF_NOTIFY_LOGS] tablosundaki [ISSUER_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerMbrCodeOid;

	@Column(name = "OLD_VALUE")
	private String oldValue;

	@Column(name = "NEW_VALUE")
	private String newValue;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PON_FIELD_MAPPING_OID")
	private PonFieldMapping updatedField;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PON_OID")
	private PublicOfferNotification pon;

	/** full constructor */
	public PublicOfferNotificationLog(String msgIdOid, String issuerMbrCodeOid, String oldValue, String newValue, String recordStatus,
	        tr.com.mkk.ksp.pon.orm.PonFieldMapping updatedField, tr.com.mkk.ksp.pon.orm.PublicOfferNotification pon) {
		this.msgIdOid = msgIdOid;
		this.issuerMbrCodeOid = issuerMbrCodeOid;
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.recordStatus = recordStatus;
		this.updatedField = updatedField;
		this.pon = pon;
	}

	/** default constructor */
	public PublicOfferNotificationLog() {
	}

	/** minimal constructor */
	public PublicOfferNotificationLog(String msgIdOid, String issuerMbrCodeOid, String oldValue, String newValue,
	        tr.com.mkk.ksp.pon.orm.PonFieldMapping updatedField, tr.com.mkk.ksp.pon.orm.PublicOfferNotification pon) {
		this.msgIdOid = msgIdOid;
		this.issuerMbrCodeOid = issuerMbrCodeOid;
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.updatedField = updatedField;
		this.pon = pon;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getIssuerMbrCodeOid() {
		return this.issuerMbrCodeOid;
	}

	public void setIssuerMbrCodeOid(String issuerMbrCodeOid) {
		this.issuerMbrCodeOid = issuerMbrCodeOid;
	}

	public String getOldValue() {
		return this.oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getNewValue() {
		return this.newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.pon.orm.PonFieldMapping getUpdatedField() {
		return this.updatedField;
	}

	public void setUpdatedField(tr.com.mkk.ksp.pon.orm.PonFieldMapping updatedField) {
		this.updatedField = updatedField;
	}

	public tr.com.mkk.ksp.pon.orm.PublicOfferNotification getPon() {
		return this.pon;
	}

	public void setPon(tr.com.mkk.ksp.pon.orm.PublicOfferNotification pon) {
		this.pon = pon;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PublicOfferNotificationLog))
			return false;
		PublicOfferNotificationLog castOther = (PublicOfferNotificationLog) other;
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
