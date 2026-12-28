package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;
import java.sql.Clob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;
import tr.com.mkk.dao.util.HibernateUtil;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INV_NOTIFICATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class InvNotification implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "OPERATION")
	private String operation;

	/** nullable persistent field */
	@Column(name = "TRANSACTION_OID")
	private String transOid;

	/** nullable persistent field */
	@NotNull(message = "[INV_NOTIFICATIONS] tablosundaki [NOTIF_CREATE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "NOTIF_CREATE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String notifCreationDate;

	/** nullable persistent field */
	@Column(name = "INST_CODE_OID")
	private String instCodeOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "INST_OID")
	private String instOid;

	/** nullable persistent field */
	@Column(name = "SERVICE_PARAM")
	private Clob serviceParam;

	@Column(name = "ERROR_CODE")
	private String errorCode;

	@Column(name = "PREPARE_START_DATE")
	private Date prepareStartDate;

	@Column(name = "PACKAGE_ID")
	private String packageId;

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	@Column(name = "NOTIF_ERROR_DESC")
	private String errorDesc;

	/** full constructor */
	public InvNotification(String transOid, String recordStatus,  String operation) {
		this.transOid = transOid;
		this.recordStatus = recordStatus;
		this.operation = operation;
	}

	/** default constructor */
	public InvNotification() {
	}

	public String getOperation() {
		return operation;
	}

	public void setOperation(String operation) {
		this.operation = operation;
	}

	public String getInstOid() {
		return instOid;
	}

	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public String getInstCodeOid() {
		return instCodeOid;
	}

	public void setInstCodeOid(String instCodeOid) {
		this.instCodeOid = instCodeOid;
	}

	public Clob getServiceParam() {
		return serviceParam;
	}

	public void setServiceParam(Clob serviceParam) {
		this.serviceParam = serviceParam;
	}

	public void setServiceParam(String serviceParam) throws Exception {
		if (StringUtils.isNotBlank(serviceParam))
			this.serviceParam = HibernateUtil.stringToClob(serviceParam);
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getTransOid() {
		return this.transOid;
	}

	public void setTransOid(String transOid) {
		this.transOid = transOid;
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
		if (!(other instanceof InvNotification))
			return false;
		InvNotification castOther = (InvNotification) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getNotifCreationDate() {
		return notifCreationDate;
	}

	public void setNotifCreationDate(String notifCreationDate) {
		this.notifCreationDate = notifCreationDate;
	}

	public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public Date getPrepareStartDate() {
		return prepareStartDate;
	}

	public void setPrepareStartDate(Date prepareStartDate) {
		this.prepareStartDate = prepareStartDate;
	}
}