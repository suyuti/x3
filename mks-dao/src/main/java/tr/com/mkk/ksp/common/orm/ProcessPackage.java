package tr.com.mkk.ksp.common.orm;

import java.io.Serializable;
import java.sql.Blob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "PROCESS_PACKAGES")
@Where(clause = "RECORD_STATUS='A'")
public class ProcessPackage implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_FUNCTION_OID")
	private String msgFuncOid;

	@Column(name = "SERVICE_NAME")
	private String serviceName;

	@Column(name = "QUEUE_NAME")
	private String queueName;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "PACKAGE_SIZE")
	private int packageSize;

	@Column(name = "REDELIVERY_COUNT")
	private int redeliveryCount;

	@Column(name = "PACKAGE_DATE")
	private Date packageDate;

	@Column(name = "DATA")
	private Blob data;

	@Column(name = "ERROR_CODE")
	private String errorCode;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public ProcessPackage() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ProcessPackage))
			return false;
		ProcessPackage castOther = (ProcessPackage) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public Blob getData() {
		return data;
	}

	public void setData(Blob data) {
		this.data = data;
	}

	public Date getPackageDate() {
		return packageDate;
	}

	public void setPackageDate(Date packageDate) {
		this.packageDate = packageDate;
	}

	public String getMsgFuncOid() {
		return msgFuncOid;
	}

	public void setMsgFuncOid(String msgFuncOid) {
		this.msgFuncOid = msgFuncOid;
	}

	public int getPackageSize() {
		return packageSize;
	}

	public void setPackageSize(int packageSize) {
		this.packageSize = packageSize;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getQueueName() {
		return queueName;
	}

	public void setQueueName(String queueName) {
		this.queueName = queueName;
	}

	public int getRedeliveryCount() {
		return redeliveryCount;
	}

	public void setRedeliveryCount(int redeliveryCount) {
		this.redeliveryCount = redeliveryCount;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

}
