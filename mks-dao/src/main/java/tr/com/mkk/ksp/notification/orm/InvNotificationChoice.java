package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "INV_NOTIFICATION_CHOICES")
@Where(clause = "RECORD_STATUS='A'")
public class InvNotificationChoice implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[INV_NOTIFICATION_CHOICES] tablosundaki [REGISTRY_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	/** nullable persistent field */
	@Column(name = "ECAS_TYPE")
	private String ecasType;

	/** nullable persistent field */
	@Column(name = "LANGUAGE")
	private String language;

	/** persistent field */
	@Column(name = "PERIOD")
	private String period;

	/** nullable persistent field */
	@Column(name = "CHANNEL")
	private String channel;

	/** persistent field */
	@Column(name = "FROM_TO_FLAG ")
	private String fromToFlag;

	/** nullable persistent field */
	@Column(name = "LIMIT")
	private BigDecimal limit;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "CORP_ACL_OID")
	private String corpAclOid;

	/** full constructor */
	public InvNotificationChoice(String registryNoOid, String language, String channel, String period,
	        String fromToFlag, BigDecimal limit, String ecasType) {
		this.registryNoOid = registryNoOid;
		this.language = language;
		this.channel = channel;
		this.period = period;
		this.fromToFlag = fromToFlag;
		this.limit = limit;
		this.ecasType = ecasType;
	}

	/** default constructor */
	public InvNotificationChoice() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRegistryNoOid() {
		return this.registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public String getLanguage() {
		return this.language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getChannel() {
		return this.channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getPeriod() {
		return this.period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public BigDecimal getLimit() {
		return this.limit;
	}

	public void setLimit(BigDecimal limit) {
		this.limit = limit;
	}

	public String getFromToFlag() {
		return this.fromToFlag;
	}

	public void setFromToFlag(String fromToFlag) {
		this.fromToFlag = fromToFlag;
	}

	public String getEcasType() {
		return this.ecasType;
	}

	public void setEcasType(String ecasType) {
		this.ecasType = ecasType;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getCancelMsgIdOid() {
		return this.cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	public String getCorpAclOid() {
		return corpAclOid;
	}

	public void setCorpAclOid(String corpAclOid) {
		this.corpAclOid = corpAclOid;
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
		if (!(other instanceof InvNotificationChoice))
			return false;
		InvNotificationChoice castOther = (InvNotificationChoice) other;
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
