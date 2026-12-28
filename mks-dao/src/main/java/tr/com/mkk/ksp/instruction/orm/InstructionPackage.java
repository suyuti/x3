package tr.com.mkk.ksp.instruction.orm;

import java.io.Serializable;
import java.sql.Clob;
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
@Table(name = "INSTRUCTION_PACKAGES")
@Where(clause = "RECORD_STATUS='A'")
public class InstructionPackage implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "PACKAGE_DATE")
	private Date packageDate;
	
	@Column(name = "PACKAGE_SIZE")
	private int packageSize;
	
	@Column(name = "PACKAGE_DESC")
	private String packageDesc;
	
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;
	
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccCodeOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;
	
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "SERVICE_NAME")
	private String serviceName;

	@Column(name = "QUEUE_NAME")
	private String queueName;
	
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;
	
	@Column(name = "ERROR_TRACE")
	private Clob errorTrace;
	
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getPackageDate() {
		return packageDate;
	}

	public void setPackageDate(Date packageDate) {
		this.packageDate = packageDate;
	}

	public int getPackageSize() {
		return packageSize;
	}

	public void setPackageSize(int packageSize) {
		this.packageSize = packageSize;
	}
	
	public String getPackageDesc() {
		return packageDesc;
	}

	public void setPackageDesc(String packageDesc) {
		this.packageDesc = packageDesc;
	}

	public String getCsdAccIdOid() {
		return csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getSubAccCodeOid() {
		return subAccCodeOid;
	}

	public void setSubAccCodeOid(String subAccCodeOid) {
		this.subAccCodeOid = subAccCodeOid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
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

	public String getErrorCodeOid() {
		return errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public Clob getErrorTrace() {
		return errorTrace;
	}

	public void setErrorTrace(Clob errorTrace) {
		this.errorTrace = errorTrace;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecordStatus() {
		return recordStatus;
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
		if (!(other instanceof InstructionPackage))
			return false;
		
		InstructionPackage castOther = (InstructionPackage) other;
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