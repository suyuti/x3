package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;
import java.sql.Blob;
import java.sql.Clob;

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

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "NotificationTemplateCache", storageCacheClass = "tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate", cacheType = CacheType.MAP)
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "NOTIF_TEMPLATES")
@Where(clause = "RECORD_STATUS='A'")
public class NotificationTemplate implements Serializable {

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
	@MksDisplayField(header = "Şablon Kodu")
	@MksIndexedField
	@NotNull(message = "[NOTIF_TEMPLATES] tablosundaki [TEMPLATE_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "TEMPLATE_CODE")
	private String templateCode;

	/** persistent field */
	@MksDisplayField(header = "Şablon Açıklaması")
	@Column(name = "TEMPLATE_DESC")
	private String templateDesc;

	/** persistent field */
	@MksIndexedField
	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	/** persistent field */
	@Column(name = "TEMPLATE")
	private Clob template;

	@Column(name = "ATTACHMENT_TEMPLATE")
	private Blob attachTemplate;

	@Column(name = "ATTACHMENT_TYPE")
	private String attachType;

	@Column(name = "ATTACHMENT_FILE_NAME")
	private String attachFileName;

	@Column(name = "RENDERER_TYPE")
	private String rendererType;

	@MksIndexedField
	@Column(name = "SWIFT_MESSAGE_TYPE")
	private String swiftMessageType;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@Column(name = "LANGUAGE")
	private String language;

	/** persistent field */
	@Column(name = "ECAS_TYPE")
	private String ecasType;
	
	@Column(name = "CATEGORY")
	private String category;

	/** full constructor */
	public NotificationTemplate(String templateCode, String templateDesc, String msgFunctionOid, Clob template, String language, String ecasType, String category) {
		this.templateCode = templateCode;
		this.templateDesc = templateDesc;
		this.msgFunctionOid = msgFunctionOid;
		this.template = template;
		this.language = language;
		this.ecasType = ecasType;
		this.category = category;
	}

	/** default constructor */
	public NotificationTemplate() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getTemplateCode() {
		return this.templateCode;
	}

	public void setTemplateCode(String templateCode) {
		this.templateCode = templateCode;
	}

	public String getTemplateDesc() {
		return this.templateDesc;
	}

	public void setTemplateDesc(String templateDesc) {
		this.templateDesc = templateDesc;
	}

	public String getMsgFunctionOid() {
		return this.msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public Clob getTemplate() {
		return this.template;
	}

	public void setTemplate(Clob template) {
		this.template = template;
	}

	public Blob getAttachTemplate() {
		return attachTemplate;
	}

	public void setAttachTemplate(Blob attachTemplate) {
		this.attachTemplate = attachTemplate;
	}

	public String getAttachType() {
		return attachType;
	}

	public void setAttachType(String attachType) {
		this.attachType = attachType;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getAttachFileName() {
		return attachFileName;
	}

	public void setAttachFileName(String attachFileName) {
		this.attachFileName = attachFileName;
	}

	public String getRendererType() {
		return rendererType;
	}

	public void setRendererType(String rendererType) {
		this.rendererType = rendererType;
	}

	public String getSwiftMessageType() {
		return swiftMessageType;
	}

	public void setSwiftMessageType(String swiftMessageType) {
		this.swiftMessageType = swiftMessageType;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getEcasType() {
		return ecasType;
	}

	public void setEcasType(String ecasType) {
		this.ecasType = ecasType;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof NotificationTemplate))
			return false;
		NotificationTemplate castOther = (NotificationTemplate) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

	/**
	 * @return the category
	 */
	public String getCategory() {
		return category;
	}

	/**
	 * @param category the category to set
	 */
	public void setCategory(String category) {
		this.category = category;
	}
}