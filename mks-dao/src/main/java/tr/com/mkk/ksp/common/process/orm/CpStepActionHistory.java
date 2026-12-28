package tr.com.mkk.ksp.common.process.orm;

import java.io.Serializable;
import java.sql.Clob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.common.orm.Message;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CP_STEP_ACTION_HISTORY")
@Where(clause = "RECORD_STATUS='A'")
public class CpStepActionHistory implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SERVICE_INPUT_SP")
	private Clob serviceInputSp;

	@Column(name = "SERVICE_OUTPUT_SP")
	private Clob serviceOutputSp;

	@Column(name = "COMPLETION_TIME")
	private Date completionTime;

	@Column(name = "IS_ASYNC")
	private Boolean isAsync;

	@Column(name = "NOTE")
	private String note;

	@Column(name = "SERVICE_NAME")
	private String serviceName;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "STEP_ACTION_DEF_OID")
	private CpStepActionDefinition stepActionDefinition;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PROCESS_ENTRY_OID")
	private CpProcessEntry processEntry;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_USERCODE_OID")
	private MbrUser mbrUser;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ERROR_CODE_OID")
	private ErrorCode errorCode;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_ID_OID")
	private Message message;

	public CpStepActionHistory() {
	}

	public CpStepActionHistory(String objid) {
		this.objid = objid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public CpStepActionDefinition getStepActionDefinition() {
		return stepActionDefinition;
	}

	public void setStepActionDefinition(CpStepActionDefinition stepActionDefinition) {
		this.stepActionDefinition = stepActionDefinition;
	}

	public CpProcessEntry getProcessEntry() {
		return processEntry;
	}

	public void setProcessEntry(CpProcessEntry processEntry) {
		this.processEntry = processEntry;
	}

	public Clob getServiceInputSp() {
		return serviceInputSp;
	}

	public void setServiceInputSp(Clob serviceInputSp) {
		this.serviceInputSp = serviceInputSp;
	}

	public Clob getServiceOutputSp() {
		return serviceOutputSp;
	}

	public void setServiceOutputSp(Clob serviceOutputSp) {
		this.serviceOutputSp = serviceOutputSp;
	}

	public Date getCompletionTime() {
		return completionTime;
	}

	public void setCompletionTime(Date completionTime) {
		this.completionTime = completionTime;
	}

	public Boolean getIsAsync() {
		return isAsync;
	}

	public void setIsAsync(Boolean isAsync) {
		this.isAsync = isAsync;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public Message getMessage() {
		return message;
	}

	public void setMessage(Message message) {
		this.message = message;
	}

	public MbrUser getMbrUser() {
		return mbrUser;
	}

	public void setMbrUser(MbrUser mbrUser) {
		this.mbrUser = mbrUser;
	}

	public ErrorCode getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(ErrorCode errorCode) {
		this.errorCode = errorCode;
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
		if (!(other instanceof CpStepActionHistory))
			return false;

		CpStepActionHistory castOther = (CpStepActionHistory) other;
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