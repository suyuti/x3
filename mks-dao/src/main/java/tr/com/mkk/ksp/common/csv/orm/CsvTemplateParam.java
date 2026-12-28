package tr.com.mkk.ksp.common.csv.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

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
@Table(name = "CSV_TEMPLATE_PARAMS")
@Where(clause = "RECORD_STATUS='A'")
public class CsvTemplateParam implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[CSV_TEMPLATE_PARAMS] tablosundaki [PARAM_NO] kolonu zorunlu bir alandır.")
	@Column(name = "PARAM_NO")
	private BigDecimal paramNo;

	@NotNull(message = "[CSV_TEMPLATE_PARAMS] tablosundaki [PARAM_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "PARAM_DESC")
	private String paramDesc;

	@NotNull(message = "[CSV_TEMPLATE_PARAMS] tablosundaki [REGEXP] kolonu zorunlu bir alandır.")
	@Column(name = "REGEXP")
	private String regexp;

	@Column(name = "TYPE")
	private String type;

	@Column(name = "CLASS_NAME")
	private String className;

	@Column(name = "METHOD_NAME")
	private String methodName;

	@Column(name = "BREAK_ON_ERROR")
	private String breakOnError;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CSV_TEMPLATE_OID")
	private CSVTemplate csvTemplate;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ERROR_CODE_OID")
	private ErrorCode errorCode;

	/** full constructor */
	public CsvTemplateParam(BigDecimal paramNo, String paramDesc, String regexp, String type, String className, String methodName,
	        String breakOnError, String recordStatus, tr.com.mkk.ksp.common.csv.orm.CSVTemplate csvTemplate,
	        tr.com.mkk.ksp.common.orm.ErrorCode errorCode) {
		this.paramNo = paramNo;
		this.paramDesc = paramDesc;
		this.regexp = regexp;
		this.type = type;
		this.className = className;
		this.methodName = methodName;
		this.breakOnError = breakOnError;
		this.recordStatus = recordStatus;
		this.csvTemplate = csvTemplate;
		this.errorCode = errorCode;
	}

	/** default constructor */
	public CsvTemplateParam() {
	}

	/** minimal constructor */
	public CsvTemplateParam(String paramDesc, String regexp, String type, tr.com.mkk.ksp.common.csv.orm.CSVTemplate csvTemplate,
	        tr.com.mkk.ksp.common.orm.ErrorCode errorCode) {
		this.paramDesc = paramDesc;
		this.regexp = regexp;
		this.type = type;
		this.csvTemplate = csvTemplate;
		this.errorCode = errorCode;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getParamNo() {
		return this.paramNo;
	}

	public void setParamNo(BigDecimal paramNo) {
		this.paramNo = paramNo;
	}

	public String getParamDesc() {
		return this.paramDesc;
	}

	public void setParamDesc(String paramDesc) {
		this.paramDesc = paramDesc;
	}

	public String getRegexp() {
		return this.regexp;
	}

	public void setRegexp(String regexp) {
		this.regexp = regexp;
	}

	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getClassName() {
		return this.className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public String getMethodName() {
		return this.methodName;
	}

	public void setMethodName(String methodName) {
		this.methodName = methodName;
	}

	public String getBreakOnError() {
		return this.breakOnError;
	}

	public void setBreakOnError(String breakOnError) {
		this.breakOnError = breakOnError;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.common.csv.orm.CSVTemplate getCsvTemplate() {
		return this.csvTemplate;
	}

	public void setCsvTemplate(tr.com.mkk.ksp.common.csv.orm.CSVTemplate csvTemplate) {
		this.csvTemplate = csvTemplate;
	}

	public tr.com.mkk.ksp.common.orm.ErrorCode getErrorCode() {
		return this.errorCode;
	}

	public void setErrorCode(tr.com.mkk.ksp.common.orm.ErrorCode errorCode) {
		this.errorCode = errorCode;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CsvTemplateParam))
			return false;
		CsvTemplateParam castOther = (CsvTemplateParam) other;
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
