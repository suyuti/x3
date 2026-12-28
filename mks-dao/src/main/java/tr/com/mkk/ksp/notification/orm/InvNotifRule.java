package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@MksCacheable(cacheName = "InvNotifRuleCache", cacheType = CacheType.MAP)
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INV_NOTIF_RULES")
@Where(clause = "RECORD_STATUS='A'")
public class InvNotifRule implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@MksIndexedField
	@MksDisplayField(header = "InstCodeOid")
	@NotNull(message = "[INV_NOTIF_RULES] tablosundaki [INST_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INST_CODE_OID")
	private String instCodeOid;

	@MksDisplayField(header = "NotifTemplateOid")
	@NotNull(message = "[INV_NOTIF_RULES] tablosundaki [NOTIF_TEMPLATE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_TEMPLATE_OID")
	private String notifTemplateOid;

	@MksDisplayField(header = "infoCollectServiceName")
	@Column(name = "INFO_COLLECT_SERVICE_NAME")
	private String infoCollectServiceName;

	@MksDisplayField(header = "businessServiceName")
	@Column(name = "BUSINESS_SERVICE_NAME")
	private String businessServiceName;

	@MksDisplayField(header = "instantFlag")
	@NotNull(message = "[INV_NOTIF_RULES] tablosundaki [INSTANT_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "INSTANT_FLAG")
	private String instantFlag;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Transient
	private String secClassesStr;

	@MksDisplayField(header = "ecasType")
	@Column(name = "ECAS_TYPE")
	private String ecasType;

	@MksDisplayField(header = "ecas2RcvFlag")
	@Column(name = "ECAS2_RCV_FLAG")
	private String ecas2RcvFlag;

	@MksDisplayField(header = "differentAccounts")
	@Column(name = "DIFF_ACCOUNTS")
	private String differentAccounts;

	@MksDisplayField(header = "PostponeTime")
	@Column(name = "POSTPONE_TIME")
	private Integer postponeTime;
	// Minutes

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getInstCodeOid() {
		return instCodeOid;
	}

	public void setInstCodeOid(String instCodeOid) {
		this.instCodeOid = instCodeOid;
	}

	public String getNotifTemplateOid() {
		return notifTemplateOid;
	}

	public void setNotifTemplateOid(String notifTemplateOid) {
		this.notifTemplateOid = notifTemplateOid;
	}

	public String getInfoCollectServiceName() {
		return infoCollectServiceName;
	}

	public void setInfoCollectServiceName(String infoCollectServiceName) {
		this.infoCollectServiceName = infoCollectServiceName;
	}

	public String getBusinessServiceName() {
		return businessServiceName;
	}

	public void setBusinessServiceName(String businessServiceName) {
		this.businessServiceName = businessServiceName;
	}

	public String getInstantFlag() {
		return instantFlag;
	}

	public void setInstantFlag(String instantFlag) {
		this.instantFlag = instantFlag;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSecClassesStr() {
		return secClassesStr;
	}

	public void setSecClassesStr(String secClassesStr) {
		this.secClassesStr = secClassesStr;
	}

	public String getEcasType() {
		return ecasType;
	}

	public void setEcasType(String ecasType) {
		this.ecasType = ecasType;
	}

	public String getEcas2RcvFlag() {
		return ecas2RcvFlag;
	}

	public void setEcas2RcvFlag(String ecas2RcvFlag) {
		this.ecas2RcvFlag = ecas2RcvFlag;
	}

	public String getDifferentAccounts() {
		return differentAccounts;
	}

	public void setDifferentAccounts(String differentAccounts) {
		this.differentAccounts = differentAccounts;
	}

	public Integer getPostponeTime() {
		return postponeTime;
	}

	public void setPostponeTime(Integer postponeTime) {
		this.postponeTime = postponeTime;
	}

	public Object clone() {
		try {
			return super.clone();
		}
		catch (CloneNotSupportedException e) {
			MkkLogger.log(MkkLevel.WARN," clone >> Method failed but ignored: "+e.getMessage());
		}

		return null;
	}
}