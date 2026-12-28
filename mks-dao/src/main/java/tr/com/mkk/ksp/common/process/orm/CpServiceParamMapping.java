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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CP_SERVICE_PARAM_MAPPINGS")
@Where(clause = "RECORD_STATUS='A'")
public class CpServiceParamMapping implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SERVICE_PARAM_NAME")
	private String serviceParamName;

	@Column(name = "IS_VALIDATION_SERVICE")
	private Boolean isValidationService;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "STEP_ACTION_DEF_OID")
	private CpStepActionDefinition stepActionDefinition;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PROCESS_PARAM_OID")
	private CpProcessParameter processParameter;

	public CpServiceParamMapping() {
	}

	public CpServiceParamMapping(String objid) {
		this.objid = objid;
	}

	public CpServiceParamMapping(CpStepActionDefinition stepActionDefinition, CpProcessParameter processParameter, String serviceParamName, Boolean isValidationService) {
		super();
		this.stepActionDefinition = stepActionDefinition;
		this.processParameter = processParameter;
		this.serviceParamName = serviceParamName;
		this.isValidationService = isValidationService;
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

	public CpProcessParameter getProcessParameter() {
		return processParameter;
	}

	public void setProcessParameter(CpProcessParameter processParameter) {
		this.processParameter = processParameter;
	}

	public String getServiceParamName() {
		return serviceParamName;
	}

	public void setServiceParamName(String serviceParamName) {
		this.serviceParamName = serviceParamName;
	}

	public Boolean getIsValidationService() {
		return isValidationService;
	}

	public void setIsValidationService(Boolean isValidationService) {
		this.isValidationService = isValidationService;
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
		if (!(other instanceof CpServiceParamMapping))
			return false;

		CpServiceParamMapping castOther = (CpServiceParamMapping) other;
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