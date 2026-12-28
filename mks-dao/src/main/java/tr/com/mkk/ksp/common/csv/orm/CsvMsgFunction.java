package tr.com.mkk.ksp.common.csv.orm;

import java.io.Serializable;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CSV_MSG_FUNCTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class CsvMsgFunction implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[CSV_MSG_FUNCTIONS] tablosundaki [TITLE] kolonu zorunlu bir alandır.")
	@Column(name = "TITLE")
	private String title;

	@NotNull(message = "[CSV_MSG_FUNCTIONS] tablosundaki [MSG_FUNCTION_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	@Column(name = "SERVICE_NAME")
	private String mksService;

	@Column(name = "ZIP_FLAG")
	private String zipFlag;

	@Column(name = "VALIDATOR_CLASS_NAME")
	private String validatorClassName;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "QUEUE_NAME")
	private String queueName;

	@Column(name = "STATUS")
	private String status;

	@Column(name = "IS_ONLINE")
	private String online;

	@Column(name = "XSL_STYLE")
	private Clob xslStyle;

	/** full constructor */
	public CsvMsgFunction(String title, String msgFunctionOid, String mksService, String zipFlag, String validatorClassName, String recordStatus,
	        String queueName, String status) {
		this.title = title;
		this.msgFunctionOid = msgFunctionOid;
		this.mksService = mksService;
		this.zipFlag = zipFlag;
		this.validatorClassName = validatorClassName;
		this.recordStatus = recordStatus;
		this.queueName = queueName;
		this.status = status;
	}

	/** default constructor */
	public CsvMsgFunction() {
	}

	/** minimal constructor */
	public CsvMsgFunction(String title) {
		this.title = title;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getMsgFunctionOid() {
		return this.msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getZipFlag() {
		return this.zipFlag;
	}

	public void setZipFlag(String zipFlag) {
		this.zipFlag = zipFlag;
	}

	public String getValidatorClassName() {
		return this.validatorClassName;
	}

	public void setValidatorClassName(String validatorClassName) {
		this.validatorClassName = validatorClassName;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getQueueName() {
		return this.queueName;
	}

	public void setQueueName(String queueName) {
		this.queueName = queueName;
	}

	public void setMksService(String mksService) {
		this.mksService = mksService;
	}

	public String getMksService() {
		return mksService;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getOnline() {
		return online;
	}

	public void setOnline(String online) {
		this.online = online;
	}

	public Clob getXslStyle() {
		return xslStyle;
	}

	public void setXslStyle(Clob xslStyle) {
		this.xslStyle = xslStyle;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CsvMsgFunction))
			return false;
		CsvMsgFunction castOther = (CsvMsgFunction) other;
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
