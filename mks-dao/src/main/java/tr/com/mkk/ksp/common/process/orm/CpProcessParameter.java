package tr.com.mkk.ksp.common.process.orm;

import java.io.Serializable;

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

import tr.com.mkk.ksp.common.orm.ErrorCode;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CP_PROCESS_PARAMETERS")
@Where(clause = "RECORD_STATUS='A'")
public class CpProcessParameter implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "PARAM_KEY")
	private String paramKey;

	@Column(name = "REGEX")
	private String regex;

	@Column(name = "IS_MANDATORY")
	private Boolean isMandatory;

	@Column(name = "IS_CHECK_EXISTENCE")
	private Boolean isCheckExistence;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PROCESS_DEF_OID")
	private CpProcessDefinition processDefinition;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REGEX_ERROR_CODE_OID")
	private ErrorCode regexErrorCode;

	public CpProcessParameter() {
	}

	public CpProcessParameter(String objid) {
		this.objid = objid;
	}

	public CpProcessParameter(CpProcessDefinition processDefinition, String paramKey, String regex, ErrorCode regexErrorCode, Boolean isMandatory, Boolean isCheckExistence) {
		super();
		this.processDefinition = processDefinition;
		this.paramKey = paramKey;
		this.regex = regex;
		this.regexErrorCode = regexErrorCode;
		this.isMandatory = isMandatory;
		this.isCheckExistence = isCheckExistence;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public CpProcessDefinition getProcessDefinition() {
		return processDefinition;
	}

	public void setProcessDefinition(CpProcessDefinition processDefinition) {
		this.processDefinition = processDefinition;
	}

	public String getParamKey() {
		return paramKey;
	}

	public void setParamKey(String paramKey) {
		this.paramKey = paramKey;
	}

	public String getRegex() {
		return regex;
	}

	public void setRegex(String regex) {
		this.regex = regex;
	}

	public ErrorCode getRegexErrorCode() {
		return regexErrorCode;
	}

	public void setRegexErrorCode(ErrorCode regexErrorCode) {
		this.regexErrorCode = regexErrorCode;
	}

	public Boolean getIsMandatory() {
		return isMandatory == null ? Boolean.FALSE : isMandatory;
	}

	public void setIsMandatory(Boolean isMandatory) {
		this.isMandatory = isMandatory;
	}

	public Boolean getIsCheckExistence() {
		return isCheckExistence == null ? Boolean.FALSE : isCheckExistence;
	}

	public void setIsCheckExistence(Boolean isCheckExistence) {
		this.isCheckExistence = isCheckExistence;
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
		if (!(other instanceof CpProcessParameter))
			return false;

		CpProcessParameter castOther = (CpProcessParameter) other;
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
