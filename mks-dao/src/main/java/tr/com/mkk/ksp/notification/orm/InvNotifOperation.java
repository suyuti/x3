package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;
import java.util.Date;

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
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INV_NOTIF_OPERATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class InvNotifOperation implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INV_NOTIF_OPERATIONS] tablosundaki [INV_NOTIF_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "INV_NOTIF_STAT")
	private String invNotifStat;

	@Column(name = "INV_NOTIF_ERROR_DESC")
	private String invNotifErrorDesc;

	@Column(name = "INV_NOTIF_REASON")
	private String invNotifReason;

	@Column(name = "PACKAGE_ID")
	private String packageId;

	@NotNull(message = "[INV_NOTIF_OPERATIONS] tablosundaki [INV_NOTIFICATION_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INV_NOTIFICATION_OID")
	private String invNotificationOid;

	@Column(name = "CHANNEL")
	private String channel;

	@Column(name = "ECAS_TYPE")
	private String ecasType;

	@Column(name = "BUSINESS_TEMPLATE_FLAG")
	private String businessTemplate;

	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	@Column(name = "CORP_ACL_OID")
	private String corpAclOid;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "INV_NOTIFICATION_CHOICE_OID")
	private InvNotificationChoice invNotificationChoice;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[INV_NOTIF_OPERATIONS] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	/** default constructor */
	public InvNotifOperation() {
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvNotifOperation))
			return false;
		InvNotifOperation castOther = (InvNotifOperation) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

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

	public String getInvNotifStat() {
		return invNotifStat;
	}

	public void setInvNotifStat(String invNotifStat) {
		this.invNotifStat = invNotifStat;
	}

	public String getInvNotifErrorDesc() {
		return invNotifErrorDesc;
	}

	public void setInvNotifErrorDesc(String invNotifErrorDesc) {
		this.invNotifErrorDesc = invNotifErrorDesc;
	}

	public String getInvNotifReason() {
		return invNotifReason;
	}

	public void setInvNotifReason(String invNotifReason) {
		this.invNotifReason = invNotifReason;
	}

	public String getInvNotificationOid() {
		return invNotificationOid;
	}

	public void setInvNotificationOid(String invNotificationOid) {
		this.invNotificationOid = invNotificationOid;
	}

	public tr.com.mkk.ksp.notification.orm.InvNotificationChoice getInvNotificationChoice() {
		return invNotificationChoice;
	}

	public void setInvNotificationChoice(tr.com.mkk.ksp.notification.orm.InvNotificationChoice invNotificationChoice) {
		this.invNotificationChoice = invNotificationChoice;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getChannel() {
		return channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getEcasType() {
		return ecasType;
	}

	public void setEcasType(String ecasType) {
		this.ecasType = ecasType;
	}

	public String getBusinessTemplate() {
		return businessTemplate;
	}

	public void setBusinessTemplate(String businessTemplate) {
		this.businessTemplate = businessTemplate;
	}

	public String getCorpAclOid() {
		return corpAclOid;
	}

	public void setCorpAclOid(String corpAclOid) {
		this.corpAclOid = corpAclOid;
	}

}