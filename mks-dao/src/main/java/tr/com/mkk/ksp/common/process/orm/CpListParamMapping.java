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
@Table(name = "CP_LIST_PARAM_MAPPINGS")
@Where(clause = "RECORD_STATUS='A'")
public class CpListParamMapping implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INPUT_OUTPUT")
	private String inputOutput;

	@Column(name = "PARAM_KEY")
	private String paramKey;

	@Column(name = "PARAM_DATA_TYPE")
	private String paramDataType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "STEP_DEF_OID")
	private CpStepDefinition stepDefinition;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "TABLE_COLUMN_OID")
	private DynamicTableColumn dynamicTableColumn;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REMOTE_SERVICE_OID")
	private DynamicRemoteService dynamicRemoteService;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PANEL_COMP_OID")
	private DynamicComponent dynamicComponent;

	public CpListParamMapping() {
	}

	public CpListParamMapping(String objid) {
		this.objid = objid;
	}

	public CpListParamMapping(CpStepDefinition stepDefinition, DynamicTableColumn dynamicTableColumn, DynamicRemoteService dynamicRemoteService, DynamicComponent dynamicComponent, String inputOutput,
	        String paramKey, String paramDataType) {
		super();
		this.stepDefinition = stepDefinition;
		this.dynamicTableColumn = dynamicTableColumn;
		this.dynamicRemoteService = dynamicRemoteService;
		this.dynamicComponent = dynamicComponent;
		this.inputOutput = inputOutput;
		this.paramKey = paramKey;
		this.paramDataType = paramDataType;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public CpStepDefinition getStepDefinition() {
		return stepDefinition;
	}

	public void setStepDefinition(CpStepDefinition stepDefinition) {
		this.stepDefinition = stepDefinition;
	}

	public DynamicTableColumn getDynamicTableColumn() {
		return dynamicTableColumn;
	}

	public void setDynamicTableColumn(DynamicTableColumn dynamicTableColumn) {
		this.dynamicTableColumn = dynamicTableColumn;
	}

	public DynamicRemoteService getDynamicRemoteService() {
		return dynamicRemoteService;
	}

	public void setDynamicRemoteService(DynamicRemoteService dynamicRemoteService) {
		this.dynamicRemoteService = dynamicRemoteService;
	}

	public DynamicComponent getDynamicComponent() {
		return dynamicComponent;
	}

	public void setDynamicComponent(DynamicComponent dynamicComponent) {
		this.dynamicComponent = dynamicComponent;
	}

	public String getInputOutput() {
		return inputOutput;
	}

	public void setInputOutput(String inputOutput) {
		this.inputOutput = inputOutput;
	}

	public String getParamKey() {
		return paramKey;
	}

	public void setParamKey(String paramKey) {
		this.paramKey = paramKey;
	}

	public String getParamDataType() {
		return paramDataType;
	}

	public void setParamDataType(String paramDataType) {
		this.paramDataType = paramDataType;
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
		if (!(other instanceof CpListParamMapping))
			return false;

		CpListParamMapping castOther = (CpListParamMapping) other;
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